plugins {
    alias(libs.plugins.kover)
}

buildscript {
    dependencies {
        classpath(libs.ktx.serialization.plugin)
    }
}