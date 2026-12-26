# UAS-Android

![Status](https://img.shields.io/badge/Status-Foundation--In--Progress-blue?style=flat)
![Android](https://img.shields.io/badge/Android-3DDC84?logo=android&logoColor=white)
![Kotlin](https://img.shields.io/badge/Kotlin-7F52FF?logo=kotlin&logoColor=white)
![Jetpack Compose](https://img.shields.io/badge/Jetpack%20Compose-4285F4?logo=jetpackcompose&logoColor=white)
![Gradle](https://img.shields.io/badge/Gradle-02303A?logo=gradle&logoColor=white)
![Operation](https://img.shields.io/badge/Operation-Offline--First-lightgrey?style=flat)
![License](https://img.shields.io/badge/License-TBD-lightgrey?style=flat)

## Overview

An offline-first Android application focused on privacy, simplicity, and local password utilities.

## Initial Features

- **Password Generator** — Generate passwords locally using `SecureRandom`.
- **Password Strength Checker** — Provide a simple local heuristic estimate.
- **Accent Color Selection** — Choose from a built-in palette to personalize the interface.
- **Offline-First Operation** — No network permission or external API is required by the initial app.
- **No Password Vault** — The initial version does not persist entered or generated passwords.

## Technology Stack

- Kotlin
- Jetpack Compose
- Android SDK
- Gradle Kotlin DSL

## Privacy & Security

- Password generation and evaluation run locally.
- No cloud dependency or external API.
- No password persistence in the initial version.
- Strength feedback is heuristic and is not a security guarantee.
- Security requirements must be reviewed before sensitive-data storage is introduced.

## Project Status

**Foundation implementation — not yet build-verified.**

The initial Android project structure and first UI draft are on the feature branch. Build and device verification remain pending.

## Development Principles

- Keep the initial scope small.
- Prefer local processing.
- Minimize external dependencies.
- Verify each stage before merging.
- Do not merge this feature branch into `main` without review.

## License

To be determined.

---

Privacy-focused. Offline-first. Simple by design.
