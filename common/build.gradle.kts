tasks.register("koverHtmlReportAllModules") {
    dependsOn(subprojects.map { "${it.path}:koverHtmlReport" })
}

tasks.register("koverXmlReportAllModules") {
    dependsOn(subprojects.map { "${it.path}:koverXmlReport" })
}
