# kmmify - Kotlin Multiplatform Library Template

Welcome to kmmify, a comprehensive template designed to jumpstart your Kotlin Multiplatform library
projects. This template simplifies the creation and maintenance of cross-platform libraries,
enabling shared business logic across multiple platforms including iOS, Android, Web, and various
native platforms like Linux, Windows, watchOS, and tvOS. Kmmify is the perfect starting point for developers
looking to build robust, multiplatform solutions efficiently.

![kmmify](.art/kmmify.webp)

[![Style Guide-Kotlin](https://img.shields.io/badge/Style%20Guide-Kotlin-7F52FF.svg?style=flat&labelColor=black&color=7F52FF&logo=kotlin)](https://styles.goatbytes.io/lang/kotlin)
![License](https://img.shields.io/badge/License-Apache%20V2.0-blue)
![Platform](https://img.shields.io/badge/Platform-Android%20|%20iOS%20|%20Desktop%20|%20Web-green)
![Kotlin](https://img.shields.io/badge/Kotlin-2.5.0-7F52FF?logo=kotlin)

## Key Features

- **Extensive Multiplatform Support:** Configured for Android, JVM, iOS, macOS, tvOS, watchOS,
  Linux, Windows, JavaScript and WebAssembly, ensuring broad compatibility and versatility.
- **API Compatibility Checks:** Kotlin's built-in ABI validation catches accidental public API
  changes before they ship.
- **Code Coverage:** Kover is configured to generate coverage reports for the JVM and Android
  targets.
- **Pre-configured Build System:** Includes ready-to-use Gradle scripts for building and testing
  your libraries.
- **Code Quality Assurance:** Set up with Detekt for static code analysis to maintain high code
  standards.
- **Documentation Ready:** Integrated with MkDocs and Dokka for generating comprehensive project
  documentation.
- **Release Signing:** Sign your artifacts before publishing for enhanced security and integrity.
- **GitHub Packages Publishing:** Easily publish your library to GitHub Packages with a single
  command.
- **CI/CD Ready:** Integrated with GitHub Actions for automated testing and deployment.

## Quick Start Guide

### Prerequisites

- JDK 17 or newer
- Kotlin Multiplatform compatible IDE (IntelliJ IDEA or Android Studio)
- Xcode (macOS only) to build and test the Apple targets

### Supported Targets

| Platform  | Targets                                                                  |
|-----------|--------------------------------------------------------------------------|
| Android   | `android` (minSdk 24)                                                    |
| JVM       | `jvm`                                                                    |
| Web       | `js` (browser, Node.js), `wasmJs` (browser, Node.js)                     |
| iOS       | `iosArm64`, `iosSimulatorArm64`                                          |
| macOS     | `macosArm64`                                                             |
| tvOS      | `tvosArm64`, `tvosSimulatorArm64`                                        |
| watchOS   | `watchosArm64`, `watchosDeviceArm64`, `watchosSimulatorArm64`            |
| Linux     | `linuxX64`, `linuxArm64`                                                 |
| Windows   | `mingwX64`                                                               |

Apple targets can only be built on macOS. Every other target can be built on any host.

### Repository Setup

1. Click on the **Use this template** button to create a new repository from this template.
2. Clone the repository to your local machine using the following command:
   ```shell
   git clone https://github.com/goatbytes/kmmify.git
   ```
3. Modify the [`BuildConfig.kt`](buildSrc/src/main/kotlin/BuildConfig.kt) file with your project
   details.

### Build and Test

Build every target and run all tests available on the current host:

```shell
./gradlew check
```

### API Compatibility

The public API is recorded in `core/api/`. After an intentional API change, update the dump and
commit it:

```shell
./gradlew updateKotlinAbi
```

`./gradlew check` fails if the public API no longer matches the dump.

### Code Coverage

```shell
./gradlew koverHtmlReport
```

### Static Code Analysis with Detekt

Run Detekt to ensure code quality:

```shell
./gradlew detektAll
```

### Generate Documentation

Generate project documentation using Dokka:

```shell
./gradlew dokkaGenerate
```

### Publish Documentation to GitHub Pages

1. Install `mkdocs` and its plugins:
   ```shell
   pip install -r docs/requirements.txt
   ```
2. Serve the documentation locally:
   ```shell
   mkdocs serve
   ```
3. Access the documentation at `http://localhost:8000`.
4. Publish the documentation to GitHub Pages:
   ```shell
   mkdocs gh-deploy
   ```

### Secure Publishing with Release Signing

Ensure your library is securely published by signing your artifacts before release:

#### Setup for Release Signing

To sign your releases, you need to generate signing keys. You can use tools like GPG or OpenSSL.
Then ensure the following properties are set in your `~/.gradle/gradle.properties` or passed via
environment variables:

- SIGNING_KEY_ID
- SIGNING_KEYRING
- SIGNING_PASSWORD

### Publish to GitHub Packages

Push a tag that starts with `v` (for example `v1.0.0`) or run the **Deploy Artifacts to GitHub
Packages** workflow manually. All publications are built and published from a single macOS runner.
The workflow uses the built-in `GITHUB_TOKEN` unless `GH_USERNAME` and `GH_TOKEN` secrets are set.

To publish from your machine instead:

```shell
GH_USERNAME=<user> GH_TOKEN=<token> ./gradlew publishAllPublicationsToGitHubPackagesRepository
```

## Contributing

Contributions are welcome! Please read our [contributing guide](CONTRIBUTING.md) and submit pull
requests to our repository.

## License

Distributed under the Apache v2.0 License. See `LICENSE.txt` for more information.

## About GoatBytes.IO

![GoatBytesLogo](.art/banner.webp)

At **GoatBytes.IO**, our mission is to develop secure software solutions that empower businesses to
transform the world. With a focus on innovation and excellence, we strive to deliver cutting-edge
products that meet the evolving needs of businesses across various industries.

[![GitHub](https://img.shields.io/badge/GitHub-GoatBytes-181717?logo=github)](https://github.com/goatbytes)
[![Twitter](https://img.shields.io/badge/Twitter-GoatBytes-1DA1F2?logo=twitter)](https://twitter.com/goatbytes)
[![LinkedIn](https://img.shields.io/badge/LinkedIn-GoatBytes-0077B5?logo=linkedin)](https://www.linkedin.com/company/goatbytes)
[![Instagram](https://img.shields.io/badge/Instagram-GoatBytes.io-E4405F?logo=instagram)](https://www.instagram.com/goatbytes.io/)
