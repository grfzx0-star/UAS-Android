# UAS-Android

![Status](https://img.shields.io/badge/Status-Foundation--In--Progress-blue?style=flat)
![Platform](https://img.shields.io/badge/Platform-Android-green?style=flat)
![Language](https://img.shields.io/badge/Language-Kotlin-purple?style=flat)
![UI](https://img.shields.io/badge/UI-Jetpack_Compose-orange?style=flat)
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
