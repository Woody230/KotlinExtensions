buildscript {
    dependencies {
        classpath(libs.moko.resources.generator)
        classpath(libs.kotlin.dsl.plugin)
        classpath(libs.woody230.gradle.internal.android.desugar.plugin)
    }
}

tasks.register("koverHtmlReportAllModules") {
    dependsOn(subprojects.map { "${it.path}:koverHtmlReport" })
}

tasks.register("koverXmlReportAllModules") {
    dependsOn(subprojects.map { "${it.path}:koverXmlReport" })
}