# AliasVault — External Engineering Reference

- **Project:** UAS-Android
- **Reference project:** AliasVault
- **Repository:** https://github.com/aliasvault/aliasvault
- **Reference type:** External research and architecture study
- **Status:** Research reference only — not an implementation decision
- **Review mode:** READ-ONLY
- **Last recorded:** 2027-01-02

## 1. Purpose

AliasVault is recorded as an external reference for studying password-management and privacy-oriented application design.

This reference may inform future technical research for UAS-Android. It does not expand or redefine the current project scope.

## 2. Current UAS-Android Scope Boundary

The current repository README describes the initial UAS-Android scope as:

- Local password generation using Android `SecureRandom`.
- Local heuristic password-strength evaluation.
- Accent-color selection.
- Offline-first operation.
- No password vault or password persistence in the initial version.

Accordingly, AliasVault must not be treated as evidence that UAS-Android already implements vault storage, synchronization, passkeys, TOTP, email aliases, or self-hosting.

Any future scope change requires a separate project decision and review.

## 3. Research Areas

The following topics are candidates for comparative study only:

1. **Cryptographic architecture** — key hierarchy, authenticated encryption, key derivation, and cryptographic boundaries.
2. **Secret storage** — local data protection, Android Keystore integration, and storage lifecycle.
3. **Authentication** — master-password handling, biometric unlock, and session boundaries.
4. **Backup and recovery** — export format, backup protection, restore behavior, and recovery limitations.
5. **Offline behavior** — local availability, synchronization boundaries, and conflict handling where applicable.
6. **Application security** — threat model, attack surface, dependency management, and security testing.
7. **Privacy architecture** — data minimization, telemetry policy, and server-side knowledge boundaries.

These are review questions, not claims that AliasVault implements each mechanism in a particular way. Verify implementation details against the upstream source and current documentation before drawing conclusions.

## 4. Evaluation Rules

- Use upstream source code and official documentation as primary evidence.
- Record the exact file, symbol, documentation section, or commit supporting each finding.
- Distinguish verified behavior from documentation claims and assumptions.
- Do not copy code or introduce dependencies as part of this reference.
- Do not infer that a feature belongs in UAS-Android merely because AliasVault provides it.
- Assess compatibility with UAS-Android's Android/Kotlin architecture and explicitly documented scope before proposing any adoption.

## 5. Non-Goals and Authorization

This document does **not** authorize:

- Changes to application source code or build configuration.
- Addition of a password vault or other new product features.
- Adoption or copying of AliasVault code.
- New network, cloud, synchronization, or self-hosting functionality.
- Dependency additions, Git operations beyond recording this document, or release actions.

Any implementation proposal must be reviewed and explicitly authorized separately.

## 6. Upstream Reference

- [AliasVault repository](https://github.com/aliasvault/aliasvault)

**Record status:** External reference registered. No technical evaluation or implementation verification is implied by this document.
