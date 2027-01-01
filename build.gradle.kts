val includedBuildModuleTasks = gradle.includedBuilds.associate { included ->
    val settings = included.projectDir.resolve("settings.gradle.kts").readText()
    val modules = Regex("""include\("([^"]+)"\)""").findAll(settings).map { it.groupValues[1] }.toList()
    included.name to modules
}
val includedBuildDirectories = gradle.includedBuilds.associate { it.name to it.projectDir }

val minimumGlobalLineCoverage = 95.0
val minimumGlobalBranchCoverage = 65.0

// Stable, self-contained utility and serialization modules checked individually for line coverage.
val minimumModuleLineCoverage = listOf(
    "common:logging",
    "misc:aboutlibraries",
    "misc:comparator",
    "misc:coroutine",
    "misc:datetime",
    "misc:datetime-serialization",
    "misc:function",
    "misc:geometry",
    "misc:geometry-serialization",
    "misc:intl",
    "misc:intl-serialization",
    "misc:ktor-client",
    "misc:ktor-client-connectivity",
    "misc:settings",
    "misc:value-enumeration",
    "misc:value-identifier",
    "serialization:core",
    "serialization:json",
    "serialization:yaml",
    "serialization:yaml-json-conversion"
).associateWith { 95.0 }

tasks.register("koverHtmlReportIncludedBuilds") {
    group = "composite"
    description = "Generates HTML coverage reports for all modules in the included builds."
    dependsOn(
        includedBuildModuleTasks.flatMap { (build, modules) ->
            modules.map { module -> gradle.includedBuild(build).task(":$module:koverHtmlReport") }
        }
    )
}

tasks.register("koverXmlReportIncludedBuilds") {
    group = "composite"
    description = "Generates XML coverage reports for all modules in the included builds."
    dependsOn(
        includedBuildModuleTasks.flatMap { (build, modules) ->
            modules.map { module -> gradle.includedBuild(build).task(":$module:koverXmlReport") }
        }
    )
}

tasks.register("koverVerifyIncludedBuilds") {
    group = "verification"
    description = "Verifies global and selected per-module coverage thresholds from Kover XML reports."
    dependsOn("koverXmlReportIncludedBuilds")
    outputs.upToDateWhen { false }

    doLast {
        fun readCounters(file: File): Map<String, Pair<Long, Long>> {
            val document = javax.xml.parsers.DocumentBuilderFactory.newInstance()
                .newDocumentBuilder()
                .parse(file)
            val result = mutableMapOf<String, Pair<Long, Long>>()
            val children = document.documentElement.childNodes
            for (index in 0 until children.length) {
                val node = children.item(index)
                if (node is org.w3c.dom.Element && node.tagName == "counter") {
                    result[node.getAttribute("type")] = node.getAttribute("covered").toLong() to node.getAttribute("missed").toLong()
                }
            }
            return result
        }

        fun percentage(covered: Long, missed: Long): Double {
            val total = covered + missed
            return if (total == 0L) 100.0 else covered * 100.0 / total
        }

        fun format(value: Double): String = String.format(java.util.Locale.ROOT, "%.1f", value)

        var totalLineCovered = 0L
        var totalLineMissed = 0L
        var totalBranchCovered = 0L
        var totalBranchMissed = 0L
        val failures = mutableListOf<String>()
        val checkedModules = mutableSetOf<String>()

        includedBuildModuleTasks.forEach { (build, modules) ->
            val buildDirectory = includedBuildDirectories.getValue(build)
            modules.forEach { module ->
                val moduleId = "$build:$module"
                val reportFile = buildDirectory.resolve("$module/build/reports/kover/report.xml")
                if (!reportFile.exists()) {
                    failures += "$moduleId: missing Kover XML report at ${reportFile.path}"
                    return@forEach
                }

                val counters = readCounters(reportFile)
                val line = counters["LINE"]
                val branch = counters["BRANCH"]
                if (line == null || branch == null) {
                    failures += "$moduleId: Kover XML report is missing LINE or BRANCH counters"
                    return@forEach
                }

                totalLineCovered += line.first
                totalLineMissed += line.second
                totalBranchCovered += branch.first
                totalBranchMissed += branch.second

                val linePercentage = percentage(line.first, line.second)
                minimumModuleLineCoverage[moduleId]?.let { minimum ->
                    checkedModules += moduleId
                    if (linePercentage < minimum) {
                        failures += "$moduleId line coverage ${format(linePercentage)}% is below ${format(minimum)}%"
                    }
                }
            }
        }

        val globalLinePercentage = percentage(totalLineCovered, totalLineMissed)
        val globalBranchPercentage = percentage(totalBranchCovered, totalBranchMissed)
        if (globalLinePercentage < minimumGlobalLineCoverage) {
            failures += "Global line coverage ${format(globalLinePercentage)}% is below ${format(minimumGlobalLineCoverage)}%"
        }
        if (globalBranchPercentage < minimumGlobalBranchCoverage) {
            failures += "Global branch coverage ${format(globalBranchPercentage)}% is below ${format(minimumGlobalBranchCoverage)}%"
        }

        val missingModules = minimumModuleLineCoverage.keys - checkedModules
        if (missingModules.isNotEmpty()) {
            failures += "Configured per-module coverage checks were not evaluated: ${missingModules.sorted().joinToString()}"
        }

        if (failures.isNotEmpty()) {
            throw GradleException(
                "Coverage verification failed:\n" + failures.joinToString("\n") { " - $it" }
            )
        }

        logger.lifecycle(
            "Coverage verification passed: global lines ${format(globalLinePercentage)}%, " +
                "branches ${format(globalBranchPercentage)}%, and ${checkedModules.size} per-module line floors."
        )
    }
}
