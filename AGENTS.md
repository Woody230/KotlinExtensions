# AGENTS.md

Guidance for working in this repository.

## Project overview

Kotlin Multiplatform extensions and implementations for the Kotlin stdlib and third-party libraries, targeting **Android and JVM** (Compose Multiplatform for UI). Artifacts are published to Maven Central under `io.github.woody230.ktx:<module>:<version>` (Apache 2.0). `README.md` is the module catalog; `compose-layout.md` documents the Compose content/presentation/projection (Interactor/Presenter/Projector) model.

## Repository layout

This is a **Gradle composite build**. The root `settings.gradle.kts` includes five builds; root `build.gradle.kts` is empty.

| Directory | Included build | Modules |
| --- | --- | --- |
| `convention-plugins/` | `convention-plugins` | Precompiled script plugins in `src/main/kotlin/io/github/woody230/ktx/convention/` (`multiplatform`, `compose`, `serialization`) |
| `common/` | `common` | `logging` |
| `serialization/` | `serialization` | `core`, `json`, `xml`, `yaml`, `yaml-json-conversion` |
| `misc/` | `misc` | `aboutlibraries`, `comparator`, `coroutine`, `datetime`, `datetime-serialization`, `function`, `geometry`, `geometry-serialization`, `intent`, `intl`, `intl-serialization`, `ktor-client`, `ktor-client-connectivity`, `resource`, `settings`, `value-enumeration`, `value-identifier` |
| `compose/` | `compose` | `aboutlibraries`, `accompanist`, `constraint-layout`, `resource`, `serialization`, `settings`, `ui`, `ui-geometry`, `ui-graphics`, `ui-intl`, `ui-layout`, `ui-layout-common`, `ui-layout-custom`, `ui-text`, `ui-unit` |

Each module lives at `<build>/<module>/` with `build.gradle.kts` and standard Kotlin Multiplatform source sets (`src/commonMain`, `src/commonTest`, `src/jvmMain`, `src/jvmTest`, `src/androidMain`, `src/androidHostTest`; not every module has every source set, and most have no tests). Kotlin package names under `src/` use `com.bselzer.ktx.*`, with a few exceptions in adapted third-party modules (see below). Gradle coordinates and plugin IDs use `io.github.woody230.ktx` / `io.github.woody230.gradle.internal`; Maven group is `io.github.woody230.ktx`, and Android namespaces use `com.bselzer.ktx.*`.

Artifact IDs and Android namespaces are derived by the conventions from the included build and module name (hyphens become dots in namespaces):

- Base modules (e.g. `misc/datetime`, `common/logging`): artifact `<module>`, namespace `com.bselzer.ktx.<module>`.
- Compose modules (`compose/<module>`): artifact `compose-<module>`, namespace `com.bselzer.ktx.compose.<module>`.
- Serialization modules (`serialization/<module>`): artifact `serialization-<module>`, namespace `com.bselzer.ktx.serialization.<module>`.

Root `settings.gradle.kts` also calls `substituteModulesUsingProjects(...)` to replace published `io.github.woody230.ktx:*` dependencies with the corresponding local projects. When adding a cross-build dependency that is declared by published coordinate, add the mapping there.

## Build and test commands

Always use the Gradle wrapper (`./gradlew` / `gradlew.bat`, Gradle 9.6.0) **from the repository root**. Do not use `-p <included-build>`: `convention-plugins` is only included by the root build, so included builds cannot resolve the convention plugin IDs on their own.

Composite tasks provided by `io.github.woody230.gradle.internal.bundled` at the root:

```powershell
./gradlew testIncludedBuilds          # all tests across all included builds
./gradlew buildIncludedBuilds         # assemble + test all included builds
./gradlew assembleIncludedBuilds
./gradlew cleanIncludedBuilds
./gradlew publishIncludedBuildsToMavenLocal
./gradlew publishIncludedBuildsToMavenCentral   # signing enabled; avoid unless asked
```

Target a single module by prefixing its task path with the included build name (e.g. `:serialization:json:jvmTest`, `:compose:ui-layout:allTests`, `:misc:value-identifier:jvmTest`, `:convention-plugins:testRecursively`):

```powershell
./gradlew :serialization:json:jvmTest
./gradlew :compose:ui-layout:allTests
```

Coverage is configured with Kover through the multiplatform convention plugin. Reports are informational only (no verification thresholds). Generate them with:

```powershell
./gradlew koverHtmlReportIncludedBuilds   # HTML reports for all modules in all included builds
./gradlew koverXmlReportIncludedBuilds    # XML reports for all modules in all included builds
./gradlew :misc:function:koverHtmlReport  # single module
```

Reports are written under `<module>/build/reports/kover/`. Filters exclude generated Android/R classes, generated moko `KtxResources`, and copied third-party packages (`com.google.accompanist`, `dev.chrisbanes.snapper`, `androidx.constraintlayout`, `com.bselzer.ktx.constraintlayout`).

`--offline` is useful when dependencies are cached; `--console=plain` avoids ANSI noise. Android builds require an Android SDK (`local.properties` with `sdk.dir`, gitignored). Root `gradle.properties` sets `-Xmx6g`, parallel execution, build caching, and `android.useAndroidX`; Gradle properties are not inherited by included builds, so each included build repeats `android.useAndroidX=true` and `kotlin.code.style=official` in its own `gradle.properties` (keep these in sync).

Most tests are in `commonTest`; platform-specific tests live in `jvmTest` or `androidHostTest`. `commonTest`/`jvmTest` tests use `kotlin.test` (plus JUnit on a few JVM tests). `androidHostTest` tests (e.g. `misc/intent`, `misc/ktor-client-connectivity`) use JUnit4 + Robolectric/AndroidX Test (`AndroidJUnit4`), and `compose/constraint-layout` carries upstream Compose/ConstraintLayout tests there that require Android instrumentation dependencies.

## Adding or changing a module

1. Add `include("<module>")` to the relevant `<build>/settings.gradle.kts`.
2. Create `<build>/<module>/build.gradle.kts` applying the appropriate convention plugin via the version catalog:
   - `id(libs.plugins.woody230.ktx.convention.multiplatform.get().pluginId)` for plain KMP modules
   - `id(libs.plugins.woody230.ktx.convention.serialization.get().pluginId)` for `kotlinx.serialization` modules
   - `id(libs.plugins.woody230.ktx.convention.compose.get().pluginId)` for Compose Multiplatform modules
3. The conventions derive the Android namespace and Maven artifact as described above, set the version from `libs.versions.woody230.ktx`, configure Apache 2.0 licensing, Dokka/sources/signing, and add `kotlin-stdlib-common` as an `api` dependency to `commonMain`. Set `multiplatformPublishExtension { description.set(...) }` (and `developer { ... }` for adapted third-party code).
4. Declare dependencies in `multiplatformDependencies { commonMain { api/implementation(...) } ... }` using `libs.*`, `libs.bundles.*`, and `projects.*` (type-safe project accessors, valid within the same included build). Cross-build internal dependencies are declared with `libs.woody230.ktx.*` and resolved through `substituteModulesUsingProjects` in the root `settings.gradle.kts`; add the mapping there if it does not already exist. Prefer `api` for types exposed in the public signature.
   Additional plugins are applied explicitly when needed: `libs.plugins.ktx.serialization` for `kotlinx.serialization` modules outside the `serialization` included build (and for `misc/datetime-serialization`, `misc/geometry-serialization`, `misc/intl-serialization`, `misc/settings`, `misc/value-enumeration`, `compose/serialization`), and `libs.plugins.woody230.gradle.internal.android.desugar` for modules needing Android desugaring (e.g. `misc/datetime`, `misc/datetime-serialization`).
5. Update `README.md` with a short section documenting the module and its usage (and update `compose-layout.md` when changing the Compose Interactor/Presenter/Projector model).

## Dependencies and version catalog

All versions and coordinates live in `gradle/libs.versions.toml` (imported as `libs` via the bundled Gradle plugin), shared by all included builds. Comments in `[versions]` flag entries that must be updated manually: `panuszewski-typesafe-conventions` and `woody230-gradle` are pinned in each `settings.gradle.kts` `plugins {}` block, and `woody230-ktx` is both this project's version and the version used for published internal dependencies. `convention-plugins/settings.gradle.kts` must declare `dev.panuszewski.typesafe-conventions` *before* `io.github.woody230.gradle.internal.bundled`.

## Code and test conventions

- `kotlin.code.style=official`; 4-space indentation.
- Put shared implementation in `commonMain` and platform-specific code in `jvmMain` / `androidMain`, with matching tests in `commonTest`, `jvmTest`, or `androidHostTest`.
- Tests generally use `kotlin.test` (`@Test`, `assertEquals`, etc.) and commonly follow `// Arrange`, `// Act`, `// Assert` sections. Android host tests instead use JUnit4 + Robolectric/AndroidX Test (`AndroidJUnit4`).
- Public API is published with Dokka KDoc, so document new public declarations. Never commit `local.properties` or signing/publishing credentials.
- For third-party code adapted to multiplatform (e.g. `compose/accompanist`, `compose/constraint-layout`), preserve upstream license headers and note the origin/version in the module's `build.gradle.kts` and `README.md`. `compose/accompanist` keeps upstream package names (`com.google.accompanist.*`, `dev.chrisbanes.snapper.*`), while `compose/constraint-layout` main sources live under `com.bselzer.ktx.constraintlayout.*` (its copied upstream tests remain under `androidx.constraintlayout.*`).
