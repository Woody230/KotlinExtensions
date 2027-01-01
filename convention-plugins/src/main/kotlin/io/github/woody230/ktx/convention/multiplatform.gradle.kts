package io.github.woody230.ktx.convention

import com.bselzer.gradle.internal.android.kotlin.multiplatform.library.plugin.multiplatformAndroidLibraryExtension
import com.bselzer.gradle.internal.maven.publish.plugin.Licensing
import com.bselzer.gradle.internal.multiplatform.publish.plugin.multiplatformPublishExtension
import com.bselzer.gradle.multiplatform.configure.sourceset.multiplatformDependencies
import libs
import org.gradle.api.Project
import org.gradle.api.artifacts.ProjectDependency

plugins {
    alias(libs.plugins.woody230.gradle.internal.multiplatform.android.library)
    alias(libs.plugins.woody230.gradle.internal.multiplatform)
    alias(libs.plugins.woody230.gradle.internal.multiplatform.jvm.target)
    alias(libs.plugins.woody230.gradle.internal.multiplatform.test)
    alias(libs.plugins.woody230.gradle.internal.multiplatform.publish)
    alias(libs.plugins.kover)
}

multiplatformAndroidLibraryExtension {
    namespace.category.set("ktx")
}

multiplatformPublishExtension {
    coordinates.category.set("ktx")
    version.set(libs.versions.woody230.ktx)
    repository.set("https://github.com/Woody230/KotlinExtensions")
    licensing.set(Licensing.APACHE_2_0)
}

multiplatformDependencies {
    commonMain {
        api(libs.kotlin.stdlib)
    }
}

kover {
    reports {
        filters {
            includes {
                // Keep only this project's classes in reports while retaining coverage from dependent projects.
                projects.add(project.path)
            }
            excludes {
                androidGeneratedClasses()
                classes(
                    "*.R",
                    "*.R$*",
                    "*.BuildConfig",
                    "*\$DefaultImpls",
                    "com.bselzer.ktx.resource.KtxResources*"
                )
                packages(
                    "com.google.accompanist",
                    "dev.chrisbanes.snapper",
                    "androidx.constraintlayout",
                    "com.bselzer.ktx.constraintlayout"
                )
            }
        }
    }
}

project.configureCrossProjectCoverage()

/**
 * Adds dependent in-build projects as Kover dependencies so their tests contribute
 * coverage to this project's reports without including their classes in the report.
 */
fun Project.configureCrossProjectCoverage() {
    val root = rootProject
    val marker = "io.github.woody230.ktx.koverCrossProjectCoverage"
    val extraProperties = root.extensions.extraProperties
    if (extraProperties.properties.containsKey(marker)) return
    extraProperties.set(marker, true)

    gradle.projectsEvaluated {
        val projects = root.allprojects.filter { candidate ->
            candidate != root && candidate.plugins.hasPlugin("org.jetbrains.kotlinx.kover")
        }
        val paths = projects.map { it.path }.toSet()
        val dependents = paths.associateWith { mutableSetOf<String>() }

        projects.forEach { consumer ->
            consumer.configurations.forEach { configuration ->
                configuration.dependencies
                    .filterIsInstance<ProjectDependency>()
                    .map { it.path }
                    .filter { dependencyPath -> dependencyPath != consumer.path && dependencyPath in paths }
                    .forEach { dependencyPath ->
                        dependents.getValue(dependencyPath) += consumer.path
                    }
            }
        }

        projects.forEach { producer ->
            val affected = mutableSetOf<String>()
            val queue = ArrayDeque(dependents.getValue(producer.path))
            while (queue.isNotEmpty()) {
                val consumer = queue.removeFirst()
                if (affected.add(consumer)) {
                    queue.addAll(dependents[consumer].orEmpty())
                }
            }

            affected.forEach { consumerPath ->
                producer.dependencies.add(
                    "kover",
                    producer.dependencies.project(consumerPath)
                )
            }
        }
    }
}