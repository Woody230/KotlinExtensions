val includedBuildNames = listOf("common", "serialization", "misc", "compose")

tasks.register("koverHtmlReportAll") {
    group = "verification"
    description = "Generates HTML coverage reports for all modules in all included builds."
    dependsOn(includedBuildNames.map { gradle.includedBuild(it).task(":koverHtmlReportAllModules") })
}

tasks.register("koverXmlReportAll") {
    group = "verification"
    description = "Generates XML coverage reports for all modules in all included builds."
    dependsOn(includedBuildNames.map { gradle.includedBuild(it).task(":koverXmlReportAllModules") })
}
