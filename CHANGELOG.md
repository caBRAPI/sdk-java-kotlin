# Changelog

All notable changes to this project will be documented in this file.

## [1.1.0] - 2026-12-15

### Added
- Added Lombok (`1.18.48`) with `annotationProcessorPaths` in `pom.xml`.
- Added `@Getter`, `@Setter`, `@NoArgsConstructor`, and `@Accessors(chain = true)` across all 68 model classes for cleaner code and chainable setters.
- Added convenience constructor `caBRAPI(String apiKey)` and `CoreClient.Options(String apiKey)`.

### Changed
- Refactored `caBRAPI`, `CoreClient`, and `HttpClient.HttpResponse` to use Lombok annotations (`@Getter`, `@Accessors(fluent = true)`, `@NoArgsConstructor`, `@AllArgsConstructor`).
- Updated all example files in `src/test/java/examples/` to instantiate `CoreClient.Options` without `CoreClient.Mode`.

### Removed
- Removed `CoreClient.Mode` (`PUBLIC`/`PRIVATE`), `isPrivate()`, `isPublic()`, and `assertPrivate()` checks from `CoreClient` and all 7 SDK modules, as the Java/Kotlin SDK does not run in the browser.
