# UAS-Android

![Status](https://img.shields.io/badge/Status-Foundation--In--Progress-blue?style=flat)
![Platform](https://img.shields.io/badge/Platform-Android-green?style=flat)
![Language](https://img.shields.io/badge/Language-Kotlin-purple?style=flat)
![UI](https://img.shields.io/badge/UI-Jetpack_Compose-orange?style=flat)
![Operation](https://img.shields.io/badge/Operation-Offline--First-lightgrey?style=flat)
![License](https://img.shields.io/badge/License-TBD-lightgrey?style=flat)

An offline-first Android application focused on privacy, simplicity, and local password utilities.

The project aims to provide practical password tools through a lightweight and easy-to-use Android interface.

---

## Overview

### Initial Features

- **Password Generator** — Generate strong, customizable passwords locally using `SecureRandom`.
- **Password Strength Checker** — Provide a simple local heuristic estimate of password strength. This feedback is not a security guarantee.
- **Accent Color Selection** — Choose from a built-in palette to personalize the interface.
- **Offline-First Operation** — No network permission or external API is required by the initial app.
- **No Password Vault** — The initial version does not persist entered or generated passwords.

### Technology Stack

- Kotlin
- Jetpack Compose
- Android SDK
- Gradle Kotlin DSL

---

## Privacy & Security

Privacy and security are core design principles:

- Password generation and evaluation run locally.
- No cloud dependency or external API.
- No network permission required by the initial app.
- No password persistence in the initial version.
- Strength feedback is heuristic and must not be treated as a security guarantee.
- Security requirements must be reviewed before sensitive-data storage is introduced.

---

## Project Scope & Status

### Initial Scope

The initial version focuses on two core functions:

### Initial Scope
The initial version focuses on two core functions:
1. **Password generation.**
2. **Password strength evaluation.**

Accent color selection provides basic interface personalization.

Additional functionality may be considered after the initial scope has been implemented and verified.

### Current Status

**Foundation implementation — build-verified (debug APK).**

The initial Android project structure and first UI draft are on the feature branch. The debug APK build is verified by the Android CI workflow on GitHub Actions. Device/emulator verification remains pending.

### Development Principles

### Development Principles
- Keep the initial scope small.
- Prefer local processing.
- Minimize external dependencies.
- Prioritize privacy and security.
- Verify each development stage before moving forward.
- Do not merge this feature branch into `main` without review.

---

## More Projects & Technologies

[![GitHub](https://img.shields.io/badge/GitHub-grfzx0--star-181717?logo=github&logoColor=white)](https://github.com/grfzx0-star)
[![Python AI](https://img.shields.io/badge/AI-Python_Projects-3776AB?logo=python&logoColor=white)](https://github.com/grfzx0-star)
[![Color Instagram](https://img.shields.io/badge/Browser-Color_Instagram-E4405F?logo=googlechrome&logoColor=white)](https://github.com/grfzx0-star)

[![COLORText](https://img.shields.io/badge/Windows-COLORText-0078D4?logo=windows&logoColor=white)](https://github.com/grfzx0-star)
[![UAS Android](https://img.shields.io/badge/Android-UAS--Android-3DDC84?logo=android&logoColor=white)](https://github.com/grfzx0-star/UAS-Android)
[![DriverMasterPro](https://img.shields.io/badge/Windows-DriverMasterPro-0078D4?logo=windows&logoColor=white)](https://github.com/grfzx0-star/DriverMasterPro)

---

## License

To be determined.

---

*Privacy-focused. Offline-first. Simple by design.*
