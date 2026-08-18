# Fix Unresolved reference 'androidResources'

The error `Unresolved reference 'androidResources'` occurs because the project is using Android Gradle Plugin (AGP) version `8.5.2`, while the `androidResources` block in the `com.android.kotlin.multiplatform.library` plugin requires at least AGP `8.10.0`.

Additionally, the project is using Gradle `9.1.0`, so it is highly recommended to upgrade AGP to a compatible version (e.g., `9.1.0`).

## Proposed Changes

### [gradle](file:///D:/appfinance/gradle)

#### [MODIFY] [libs.versions.toml](file:///D:/appfinance/gradle/libs.versions.toml)
- Upgrade `agp` version from `8.5.2` to `9.1.0`.

### [app/shared](file:///D:/appfinance/app/shared)

#### [MODIFY] [build.gradle.kts](file:///D:/appfinance/app/shared/build.gradle.kts)
- Change `androidLibrary {}` block to `android {}` as required by AGP 9.1.0 for the Android Multiplatform plugin.

### [core](file:///D:/appfinance/core)

#### [MODIFY] [build.gradle.kts](file:///D:/appfinance/core/build.gradle.kts)
- Change `androidLibrary {}` block to `android {}`.

## Verification Plan

### Automated Tests
- Run Gradle Sync to ensure the DSL is correctly recognized.
- Run `./gradlew :app:shared:assemble` to verify the build.

### Manual Verification
- Check if the `androidResources` reference is resolved in the IDE.
