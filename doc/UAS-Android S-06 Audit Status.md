# UAS-Android — S-06 Audit Status

**Scope:** Gradle 8.9 Distribution Checksum Verification
**Report date:** 2026-12-23
**Mode:** evidence collection was READ-ONLY; this document is the only write
**Decision:** Model A — Adopted (split closure)
**Branch:** `test/phase1-avd-smoke`
**HEAD:** `17f712b4c284d9313a424dc1d8cb8326fd9b7851`
**Stored at:** `doc/UAS-Android S-06 Audit Status.md` (untracked in Git as of 2026-12-23)

---

## 0. Supersession

> **SUPERSESSION:** The earlier criterion *"Audit Closure = Repository Publication"* is withdrawn.
> **Governing model:** Model A (split closure).
>
> - Technical closure → **S-06**: VERIFIED (independent of publication)
> - Governance closure → **S-06-DOC**: OPEN until documented, committed, pushed, verified

---

## 1. S-06 — Distribution Checksum Verification

**Status: VERIFIED**

| Verification item | Result | Evidence |
|---|---|---|
| Official SHA-256 comparison | VERIFIED | `d725d707bfabd4dfdc958c624003b3c80accc03f7037b5122c4b1d0ef15cecab` |
| Local distribution download | VERIFIED | `%TEMP%\g89.zip`, created 21:37:42 |
| Local file size | VERIFIED | 136,114,148 bytes |
| Local SHA-256 verification | VERIFIED | exact match with official checksum |
| `distributionSha256Sum` value | VERIFIED | matches official Gradle 8.9 binary ZIP checksum |

**Conclusion:** the downloaded Gradle 8.9 binary distribution matches the official
SHA-256 checksum. The Wrapper distribution checksum verification requirement is satisfied.

This establishes the integrity of the downloaded distribution against the published
checksum. It does not establish the integrity of every project file or successful
runtime execution.

### 1.1 E-S06-6 — Downloaded distribution archive

| Attribute | Observed value |
|---|---|
| File | `%TEMP%\g89.zip` |
| Resolved TEMP | `C:\Users\color\AppData\Local\Temp\` |
| Size | 136,114,148 bytes |
| CreationTime | 23.12.2026 21:37:42 |
| LastWriteTime | 23.12.2026 21:38:01 |
| SHA-256 | `D725D707BFABD4DFDC958C624003B3C80ACCC03F7037B5122C4B1D0EF15CECAB` |
| Expected official SHA-256 | same value |

**Status: VERIFIED — local checksum match**

### 1.2 E-S06-7 — Extracted distribution directory

| Attribute | Observed value |
|---|---|
| Directory | `%TEMP%\g89x\` (resolved: `C:\Users\color\AppData\Local\Temp\g89x\`) |
| CreationTime | 23.12.2026 21:38:07 |
| LastWriteTime | 23.12.2026 21:38:12 |
| Files | 299 |
| Directories | 6 |
| Total items | 305 |
| Aggregate file bytes | 151,055,340 |
| JAR files | 293 |
| `bin` entries | 2 (`gradle` 8,834 B, `gradle.bat` 3,035 B) |
| Visible structure | `gradle-8.9\{bin, init.d, lib, lib\plugins, LICENSE, NOTICE, README}` |

**Cross-check against the archive (per-entry content comparison):**

| Check | Result |
|---|---|
| ZIP file entries | 299 |
| Bytes hashed from ZIP entries | 151,055,340 |
| Per-entry name + size match on disk | 299 / 299 |
| **Per-entry SHA-256 content match (ZIP entry vs disk file)** | **299 / 299 identical** |
| Content differing | 0 |
| Missing on disk | 0 |

**Method note:** a per-entry SHA-256 comparison was performed — stronger than a CRC32
check, because it detects any byte difference regardless of file size. Archive-level
integrity is independently covered by the ZIP checksum (`d725d707…15cecab`).

**Status: VERIFIED — inventory AND extracted content match the verified archive**

### 1.3 Regeneration note (relevant to S-07)

- `%TEMP%\g89x\gradle-8.9\lib\plugins\gradle-wrapper-main-8.9.jar` SHA-256 =
  `8607c6b8…df26` (42,661 bytes).
- This differs from the official Gradle 8.9 project Wrapper JAR checksum
  `49849512…4f17`.
- Confirms: the project Wrapper JAR is **not** extracted from the distribution ZIP;
  regeneration requires `gradle wrapper --gradle-version 8.9` on an environment with a JDK.

### 1.4 Chronology

The archive and extraction timestamps (21:37:42, 21:38:07) are later than the
documented `gradle-wrapper.properties` modification at 21:32:38. This is
chronologically consistent with a subsequent download and extraction.

---

## 2. Scope Separation

| Item | Scope | Status |
|---|---|---|
| S-06 | Gradle 8.9 distribution checksum verification | VERIFIED |
| E-S06-6 | Local archive evidence | VERIFIED |
| E-S06-7 | Extraction inventory + content verification | VERIFIED |
| S-06-CHG | Authorized change record (see §8) | VERIFIED |
| S-06-DOC | Documentation, repository inclusion and publication | OPEN |
| S-07 | Operational compatibility of Wrapper JAR 9.9.4 with Gradle 8.9 | NOT TESTED |
| Build verification | Successful local Android build | NOT TESTED |

---

## 3. S-06-DOC — Documentation and Publication

**Status: OPEN**

Required activities:

1. ~~Incorporate the verified checksum evidence into the final Markdown report~~ — done (§1).
2. ~~Include distribution filename, file size and complete SHA-256 value~~ — done.
3. ~~Include the official checksum reference~~ — done (§3.1).
4. Review the final report for internal consistency — done (reviewed 2026-12-23).
5. Review the intended repository changes — pending.
6. Stage and commit only after explicit authorization — NOT AUTHORIZED.
7. Push only after separate authorization — NOT AUTHORIZED.
8. Verify the published commit and repository contents — NOT DONE.
9. Record the CI result, if applicable — NOT DONE.

This report is stored at `doc/UAS-Android S-06 Audit Status.md` and is **untracked**
in Git. It is not committed and not pushed.

### 3.1 Official checksum references

1. `https://gradle.org/release-checksums/` — retrieved twice, identical content,
   233,265 bytes each.
2. `https://services.gradle.org/distributions/gradle-8.9-bin.zip.sha256`
3. `https://downloads.gradle.org/distributions/gradle-8.9-bin.zip.sha256`

All three confirm `d725d707bfabd4dfdc958c624003b3c80accc03f7037b5122c4b1d0ef15cecab`
for the Gradle 8.9 **binary-only** ZIP.

---

## 4. S-07 — Wrapper Operational Compatibility

**Status: NOT TESTED**

Verification required for:

- Wrapper JAR version: Gradle 9.9.4 (SHA-256 `621008af…f73cdaf8`).
- Configured distribution: Gradle 8.9 (SHA-256 `d725d707…15cecab`).
- Actual Wrapper execution.
- Successful Gradle initialization.
- Android build execution.

**Blocking prerequisite:** the regeneration path (§1.3) requires a JDK; none is
available in the current environment (`java` not found, `JAVA_HOME` empty), and no
Android SDK or `adb` is present. S-07 remains blocked on that prerequisite,
independent of S-06.

---

## 5. Temporary Evidence Preservation

| Item | Current decision |
|---|---|
| `%TEMP%\g89.zip` (136,114,148 B) | RETAIN — evidence preservation |
| `%TEMP%\g89x\` (299 files, 151,055,340 B) | RETAIN pending separate cleanup decision |
| ZIP SHA-256 | preserved in this document |
| ZIP deletion | NOT AUTHORIZED |
| Extracted directory deletion | NOT AUTHORIZED |

**Observation on retention necessity:** the checksum is publicly verifiable at any
time (one `curl` against `services.gradle.org`). Retention of the local copies is
therefore optional — the reproducible number, not the file, is the durable evidence.
No deletion is authorized at this stage.

---

## 6. Closure Decision — Model A

S-06 is technically verified and is closed independently of repository publication.
The documentation and publication workflow remains open under S-06-DOC.
Operational compatibility remains a separate, untested item under S-07.

---

## 7. Governance

- READ-ONLY evidence collection.
- No unauthorized file modifications.
- One authorized modification: see §8 (S-06-CHG).
- One authorized write: this document (`doc/UAS-Android S-06 Audit Status.md`).
- No deletion.
- No staging.
- No commit.
- No push.
- No Wrapper execution.
- No build execution.

---

## 8. S-06-CHG — Authorized Change Record

| Field | Value |
|---|---|
| File | `gradle/wrapper/gradle-wrapper.properties` |
| Before | 278 B / 9 lines / Git blob `245bb906…` |
| After | 365 B / 10 lines / Git blob `458d344d…` |
| File SHA-256 (after) | `4CC85F9E176E77B16207919BD7DD60BDE65BD26D317F83F1223A9DBA7815CB01` |
| Added key | `distributionSha256Sum` (line 4, immediately after `distributionUrl`) |
| Value added | `d725d707bfabd4dfdc958c624003b3c80accc03f7037b5122c4b1d0ef15cecab` |
| EOL | LF only, no BOM, 0 CR bytes |
| `LastWriteTime` | 2026-12-23 21:32:38 |
| Authorization | explicit, in-session |
| **Status** | **VERIFIED** |

**Reversibility:** the pre-edit content remains in the Git object store as blob
`245bb906…` (278 bytes). Recover with:

```
git cat-file -p 245bb9063d527a85ae4693894b17b5f858d85b4f > gradle/wrapper/gradle-wrapper.properties
```

---

## 9. Final Classification

- **S-06:** VERIFIED.
- **E-S06-6:** VERIFIED.
- **E-S06-7:** VERIFIED.
- **S-06-CHG:** VERIFIED.
- **S-06-DOC:** OPEN.
- **S-07:** NOT TESTED.
- **Repository publication:** NOT DONE.
- **Temporary evidence:** RETAINED (274 MiB).

**Audit closure is not equivalent to repository publication. Both are tracked separately under Model A.**
