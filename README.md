# Example Mod

A ready-to-customize **Fabric** Minecraft mod template.

## Included

- Java 21, Gradle, and Fabric Loom
- Main and client initializers
- Mod metadata and assets
- English language file and `pack.mcmeta`
- GitHub Actions build workflow that uploads the built JAR as an artifact
- Issue templates, pull request template, contribution guide, and changelog

## Requirements

- Minecraft **1.21.1**
- Java **21**
- Gradle **8.12**

This template starts on a stable, pinned Minecraft version. Update the versions in `gradle.properties` together when targeting another Minecraft release. Minecraft version changes can also require source/API changes.

## Build

Run `gradle build`. The distributable JAR is created in `build/libs/`.

## Customize

1. Change `mod_id`, `mod_name`, `mod_version`, and `maven_group` in `gradle.properties`.
2. Change the Java package under `src/main/java` and `src/client/java`.
3. Update `fabric.mod.json` and rename the `assets/examplemod` folder to match your mod ID.
4. Add your mod's code and assets.
5. Choose a license if you want to grant reuse permissions. See `LICENSE-CHOICE.md`.

## GitHub Actions

Every push and pull request runs the build workflow. The compiled JAR is uploaded as a workflow artifact; it does **not** create a GitHub Release.

## Project structure

    .github/
      ISSUE_TEMPLATE/
      workflows/build.yml
      PULL_REQUEST_TEMPLATE.md
    src/main/java/com/example/examplemod/
    src/client/java/com/example/examplemod/
    src/main/resources/
      assets/examplemod/lang/en_us.json
      fabric.mod.json
      pack.mcmeta
    build.gradle
    gradle.properties
    settings.gradle
    README.md
