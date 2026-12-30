# TBIB - kdateTimeExt

Extensions for formatting and modifying kotlinx-datetime values.

This standalone Kotlin 2.4.21 build targets JVM 21 and desktop Kotlin/Native (Windows x64, Linux x64/arm64, macOS arm64). Intel Macs use the JVM target. All extension implementations are shared in commonMain. The source packages use `org.github.tbib`. Existing platform targets in the parent project retain their original APIs.

## Build

Run `gradle build` from this directory with Gradle 9.5.1 and JDK 21. Gradle resolves dependencies from Maven Central and Google Maven.

## Modules

- [dateTimeExt](packages/dateTimeExt)

The code in this directory is available under the [MIT license](LICENSE).
