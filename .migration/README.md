# Loopr for Android • fork proposal

**Decision proposed.** Build a native Kotlin and Jetpack Compose phone app in an Android fork of Loopr. First prove that a band can safely release history after the phone saves it. Then prove that the same observations produce the same wellness metrics on both platforms. Build the first real screen on those results. Keep the no-band path useful throughout.

**Baseline.** The reference is [datPascal/Loopr at 43071a5](https://github.com/datPascal/Loopr/tree/43071a5e594a1818fbb783fcb394619f2205cd89). This proposal comes from reviewing source, tests, fixtures and platform documentation. All milestones and checks below are future work.

| Document | Use it to answer |
| --- | --- |
| [Feature specification](feature_specification.md) | Which user journeys, file formats and Apple integrations have to survive the move? |
| [Android architecture](android-architecture.md) | Who owns the radio, the database, calculations, permissions and UI state? |
| [Implementation backlog](tasks.md) | What can an engineer pick up next, what must already work, and how is the task accepted? |
| [Verification plan](migration_walkthrough.md) | Which evidence comes from the existing repo, and what requires an Android device or a real band? |

## Create and maintain the fork

1. At implementation kickoff, fork the pinned repository into the maintainer's namespace. Set the writable fork as origin and the original as read-only upstream. Tag the reference revision, record its full SHA and preserve history. Place the Android build under `android/` so the fixture paths, licenses and Swift reference are available in the same checkout. Linux Android CI should build without Xcode or unpublished device databases.
2. Give the Android app a maintainer-owned application ID, signing identity, support contact and release channel. Keep the MIT notice, OpenStrap provenance and applicable asset/data notices in the repository and the in-app licenses screen. Review bundled fonts, exercise catalog, food reference data, anatomical graphics and onboarding imagery individually before packaging. Use original or cleared Android artwork. [License](../LICENSE) · [Notices](../NOTICES.md) · [Contribution rules](../CONTRIBUTING.md)
3. On each upstream update, compare changed protocol vectors, schemas, metric methods, routes and privacy behavior against the pinned revision. Import the change with its evidence in a reviewed PR, update the parity expectations, and advance the baseline only after both sets of contracts agree. Keep a short record of intentional Android differences such as record types and calendar behavior.

## Bottom-up delivery sequence

| Phase | Deliverable | Exit decision |
| --- | --- | --- |
| 0 • Establish the reference | Fork, reproducible Android build, fixture inventory, redacted hardware test matrix and source-to-test map. Reserve access to an authorized WHOOP 4.0 and two Android phone families early. | A clean checkout builds a minimal installable app. A reviewer can trace every supported capability to a source and its evidence level. |
| 1 • Define portable behavior | Pure Kotlin time, units, provenance, absence, Gen 4 frame and record models. Freeze deterministic inputs and expected outputs. | JVM tests reproduce byte vectors and reject corrupt or unsupported input as specified. |
| 2 • Make history durable | SQLite ledger, idempotent transactions, durable cursor and ordered sync state machine with a replay transport. | Disconnect, replay, disk-full and process-death cases preserve committed rows. Each successful history acknowledgement refers to the exact durable token and current session. |
| 3 • Connect the platform and derive metrics | Exercise Android GATT and lifecycle on real hardware while comparing analytics from immutable snapshots with the Swift and Dart references. | A real Gen 4 session survives interruption. A committed day yields the expected metric or reason for absence. Repeat derivation produces the same result. |
| 4 • Deliver the first usable slice | Resumable onboarding, pairing or skip, Today → metric → method, and local controls to inspect, export and erase captured data. Include a manual body entry for a user without hardware. | **Internal phone alpha.** A tester syncs a supported band, closes the app and reopens yesterday's reading offline. A second tester completes the manual journey with Bluetooth denied. |
| 5 • Complete the five phone destinations | Local product repositories and their Compose journeys for Food, Fitness, Protocol and Data, plus journal, patterns, reviews and a complete Today dial. Implement interoperable files and Health Connect. | **Phone beta.** Each destination performs a real read and write where applicable. Files, source precedence and deletion pass end-to-end tests. Denied optional integrations leave manual journeys usable. |
| 6 • Add optional integrations and qualify release | Meal capture, lab OCR, optional Ask, workout routes, reminders, band actions and phone surfaces, each with its own permissions and failure behavior. Exercise a release build through upgrades and hardware trials. | **Phone release candidate.** All scoped phone journeys pass the [release checks](migration_walkthrough.md). Publish precise hardware and platform coverage and the declared differences. |
| 7 • Extend the verified phone product | Independent opt-in Gen 5/MG qualification and Wear OS companion, tiles and complications. Optional on-device note rewording can be evaluated here. | Ship each extension only for configurations with evidence. Phone delivery has no dependency on these extensions. |

The critical path runs through the Gen 4 decoder, durable commit, ordered coordinator, physical GATT, daily calculation and first Compose reading. Storage and analytics can develop against fixtures while hardware is being secured. A fixture-only build can demonstrate the app, but the alpha's band milestone remains open until a physical run passes. The phases specify when to integrate. Ticket dependencies identify work that can start earlier.

## Scope and delivery assumptions

The proposed baseline is **Android 9 (API 28) and later**, phones first, with adaptive layouts for larger windows. This includes devices eligible for the Health Connect provider and puts the Android 12 Bluetooth permission transition in the test matrix. The app remains useful when the provider is absent. Select stable, mutually supported SDK and library versions at kickoff and recheck distribution requirements at release. [Health Connect setup](https://developer.android.com/health-and-fitness/health-connect/get-started)

Use public synthetic inputs in CI. Screen behavior and local data ownership are parity goals. An exact iPhone layout, iOS private database layout, or automatic transfer of someone's HealthKit store would add cost without delivering those goals. The backlog instead includes an explicit import path for user-selected compatible archives. Health metrics carry the source's wellness language, uncertainty and capability limits.

Size work after phases 0–2 by measuring fixture coverage, real sync throughput and a complete storage-to-screen slice. Radio reliability, analytics discrepancies and archive compatibility can change the critical path substantially. The first scope cuts, if needed for an earlier tester build, are optional provider features and secondary surfaces. Data durability, consent, export and deletion stay on the critical path.
