import com.bselzer.gradle.multiplatform.configure.sourceset.multiplatformDependencies

plugins {
    id(libs.plugins.woody230.ktx.convention.serialization.get().pluginId)
}

multiplatformPublishExtension {
    description.set("kotlinx.serialization core extensions")
}

dependencies {
    // Pull in test coverage from downstream serialization modules while keeping only core classes in reports.
    add("kover", projects.json)
    add("kover", projects.yaml)
}

kover {
    reports {
        filters {
            includes {
                projects.add(project.path)
            }
        }
    }
}

multiplatformDependencies {
    commonMain {
        api(libs.ktx.serialization.core)
        implementation(libs.woody230.ktx.logging)
    }
    commonTest {
        implementation(libs.ktx.serialization.json)
    }
}