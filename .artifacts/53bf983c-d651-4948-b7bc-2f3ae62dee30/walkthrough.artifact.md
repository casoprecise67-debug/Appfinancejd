# Walkthrough - Fixing AGP and Firebase GitLive

Fixed the `Unresolved reference 'androidResources'` error and resolved subsequent build issues by upgrading the build system and fixing code compatibility.

## Changes Made

### Build System Upgrade
- **AGP Upgrade**: Upgraded Android Gradle Plugin from `8.5.2` to `9.1.0` in [libs.versions.toml](file:///D:/appfinance/gradle/libs.versions.toml).
- **Gradle Upgrade**: Updated Gradle to `9.3.1` in [gradle-wrapper.properties](file:///D:/appfinance/gradle/wrapper/gradle-wrapper.properties).
- **DSL Migration**: Renamed `androidLibrary { ... }` to `android { ... }` in:
    - [app/shared/build.gradle.kts](file:///D:/appfinance/app/shared/build.gradle.kts)
    - [core/build.gradle.kts](file:///D:/appfinance/core/build.gradle.kts)
- **Plugin Cleanup**: Removed the now redundant `org.jetbrains.kotlin.android` plugin from [app/androidApp/build.gradle.kts](file:///D:/appfinance/app/androidApp/build.gradle.kts) as AGP 9.0+ handles Kotlin natively.

### Multiplatform Fixes
- **Target Alignment**: Added missing `iosArm64` and `iosSimulatorArm64` targets to [core/build.gradle.kts](file:///D:/appfinance/core/build.gradle.kts) to match the targets in the shared module.

### Firebase GitLive Fixes
- **DSL Update**: Migrated the `where` query syntax to the new lambda-based DSL and fixed data extraction in:
    - [AuthRepository.kt](file:///D:/appfinance/core/src/commonMain/kotlin/com/example/appfinance/core/repository/AuthRepository.kt)
    - [FinanceRepository.kt](file:///D:/appfinance/core/src/commonMain/kotlin/com/example/appfinance/core/repository/FinanceRepository.kt)

## Verification Results

### Automated Tests
- **Gradle Sync**: Completed successfully.
- **Project Build**: Ran `./gradlew :app:shared:assemble` which finished successfully.

> [!TIP]
> With AGP 9.1.0, the `androidResources` block is now correctly recognized within the `android { ... }` block of the Kotlin Multiplatform Android plugin.
