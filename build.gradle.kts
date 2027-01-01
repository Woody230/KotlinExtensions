val includedBuildModuleTasks = gradle.includedBuilds.associate { included ->
    val settings = included.projectDir.resolve("settings.gradle.kts").readText()
    val modules = Regex("""include\("([^"]+)"\)""").findAll(settings).map { it.groupValues[1] }.toList()
    included.name to modules
}

tasks.register("koverHtmlReportIncludedBuilds") {
    group = "verification"
    description = "Generates HTML coverage reports for all modules in the included builds."
    dependsOn(
        includedBuildModuleTasks.flatMap { (build, modules) ->
            modules.map { module -> gradle.includedBuild(build).task(":$module:koverHtmlReport") }
        }
    )
}

tasks.register("koverXmlReportIncludedBuilds") {
    group = "verification"
    description = "Generates XML coverage reports for all modules in the included builds."
    dependsOn(
        includedBuildModuleTasks.flatMap { (build, modules) ->
            modules.map { module -> gradle.includedBuild(build).task(":$module:koverXmlReport") }
        }
    )
}
