val includedBuildNames = listOf("common", "serialization", "misc", "compose")

tasks.register("koverHtmlReportAll") {
    group = "verification"
    description = "Generates aggregated HTML coverage reports for all included builds."
    dependsOn(includedBuildNames.map { gradle.includedBuild(it).task(":koverHtmlReport") })
}

tasks.register("koverXmlReportAll") {
    group = "verification"
    description = "Generates aggregated XML coverage reports for all included builds."
    dependsOn(includedBuildNames.map { gradle.includedBuild(it).task(":koverXmlReport") })
}
