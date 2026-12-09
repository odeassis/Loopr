# Android migration backlog

These are proposed implementation tickets. IDs in the dependency column are prerequisites. Pull a ticket forward when its dependencies pass. Each exit criterion describes evidence to attach to the future PR, using synthetic data or redacted device results. The [feature specification](feature_specification.md) supplies product behavior and the [verification plan](migration_walkthrough.md) names the reference suites.

## Phase 0 • Fork and build foundations

| ID | Work | Depends on | Acceptance |
| --- | --- | --- | --- |
| A01 | Establish the fork, reference tag, ownership, licensing inventory and upstream update procedure. | — | A clean checkout resolves the pinned SHA. Every proposed bundled dataset, font and image has a recorded distribution decision and notice. |
| A02 | Create the Android build, app identity, dependency catalog, DI entry points and Linux CI. Arrange test signing separate from production signing. | A01 | A clean checkout assembles and installs an empty shell on API 28 and a current stable API. Unit, lint and instrumentation jobs run. Debug fixtures and signing secrets stay out of the release artifact. |
| A03 | Index reference routes, file/metric contracts and fixture provenance. Inventory authorized hardware/firmware, phone OEMs and private-only evidence. | A01 | Map each journey to a fixture or a clearly labeled missing test. Produce hashed reference outputs on a compatible Swift/Dart host. Record which band/phone combinations can be exercised. |

## Phase 1 • Portable contracts

| ID | Work | Depends on | Acceptance |
| --- | --- | --- | --- |
| A04 | Define value types for measurement source, units, quality, algorithm version, day/zone, clock and device identity. | A02, A03 | JVM tests distinguish zero, absent, partial and stale. A 23-hour day, a 25-hour day, travel and cross-midnight sleep agree with reference outputs. |
| A05 | Implement Gen 4 byte codec, reassembly, versioned record decoding, clock correlation and typed command allowlist. | A04 | Golden frames, clock, CRC, fragmentation/coalescing and malformed vectors pass. Unknown historical payloads remain recoverable. The final writer rejects disallowed and wrong-generation commands. |

## Phase 2 • Persistence and replay

| ID | Work | Depends on | Acceptance |
| --- | --- | --- | --- |
| A06 | Model ledger, product identity, RR relationships, raw archive, cursor/batch, metric series and dirty-day tables. Establish Room migration, retention and snapshot strategy. | A04 | Real SQLite tests cover a richer duplicate, RR replacement, archive expiry, indexes, rollback and a consistent export during writes. Reopening retains the correct token and child counts. |
| A07 | Implement the single sync coordinator against the transaction interface and a deterministic replay transport. | A05, A06 | An event trace proves commit precedes ACK. Disk-full, stale generation, discard, duplicate end, failed ACK and tokenless tail pass the failure matrix. Replay produces the same canonical ledger. |

## Phase 3 • Android radio and metrics

| ID | Work | Depends on | Acceptance |
| --- | --- | --- | --- |
| A08 | Implement band selection, identity verification, GATT setup, subscription confirmation and reconnect. | A07 | On a physical Gen 4, pair, receive live HR, retrieve a backlog, disconnect during transfer and resume. Record model, firmware, OS and transaction outcomes with identifiers removed. |
| A09 | Add lifecycle ownership, on-demand live streams, foreground connection service, user stop and deferred work. | A08 | Exercise screen lock, radio toggle, competing band owner, permission loss, process kill, force-stop and user relaunch. Only one owner writes. Live packets stay out of the history store. |
| A10 | Port RR quality and primitives first, followed by nocturnal HR/HRV and movement, sleep and respiration, then baselines, recovery, strain, stress, workouts and ages. | A04, A03 | Compare each enabled family with reference vectors and field tolerances. Record missing-data, unsupported-model and algorithm-version results. Quarantine a family with unexplained drift. |
| A11 | Wire the canonical scheduler, dirty ranges, source precedence and versioned read models. | A06, A10 | Backfill a synthetic month. An edit, delete or algorithm revision recomputes affected days and baselines. Restart mid-derivation and reproduce a clean run. |

## Phase 4 • First user journey

| ID | Work | Depends on | Acceptance |
| --- | --- | --- | --- |
| A12 | Build Compose shell, back stacks, adaptive theme, profile/units, resumable onboarding, pairing, skip and device status. | A04, A06, A08 | First launch works with a band and without one. Denial, rotation and process recreation preserve a valid screen and permit later pairing. |
| A13 | Connect Today and Data to one real metric, its historical day and method. Add manual weight entry and retrieval. | A11, A12 | A synced day and a manual entry survive cold launch offline. Selected day, source, unit and value agree across both destinations. Empty-day and inaccessible-source states are readable by TalkBack. |
| A14 | Add basic inspect/export, single-day deletion and reset, including queued work and device association cleanup. | A06, A09, A13 | Export and erase the alpha dataset on device, restart, and verify no late callback restores erased data. A different day survives single-day deletion. |

**Alpha gate.** A01–A14 pass on their specified environments. Use the working reading and measured backfill to size the remaining product slices.

## Phase 5 • Local product and interchange

| ID | Work | Depends on | Acceptance |
| --- | --- | --- | --- |
| A15 | Implement Health Connect availability, per-type read/write adapters, source resolution and owned-record cleanup. | A06, A11, A12 | Partial grants, provider absence, expired token, own-origin echo, revoked access and external deletion all pass. RMSSD/SDNN fixtures remain distinguishable. |
| A16 | Implement file picker, WHOOP import, supported Edge formats and the iOS archive mapper. Implement Android backup/restore, user-chosen weekly backup and day/full export. | A06, A14 | Preview each format, reject corrupt/oversized input, import twice, cancel mid-stream and recover after restart. Counts, timestamps, relations, file hashes and source labels agree with the fixture manifest. A restore never replays permissions, keys or a band ACK. |
| A17 | Deliver local Food and stack repositories plus editors, favorites, repeat, aggregates and local reference catalog. | A11, A12 | Text meal → review → save → edit → delete updates the dial and totals. Incomplete nutrition stays unknown. A skipped supplement is distinct from an unlogged dose. |
| A18 | Deliver workout logging/detection, program and template editing, live session, rest timers, recovery, weekly dose and capacity tests. | A09, A11, A12 | Process death during a workout recovers the session. Ending twice creates one workout. An overlapping import does not double-count zone minutes. Verify all four manual capacity tests and derived heart-rate recovery. |
| A19 | Implement versioned protocols, template/file validation, check-ins, experiments, journal and opt-in cycle tracking. | A11, A12, A17, A18 | The five templates cross-read on Swift and Kotlin. Editing a rule retains its history. Missing readings, washout nights and underpowered experiments produce the expected results. Refused imports leave the active protocol intact. |
| A20 | Complete Data pages, history, records, manual labs, PhenoAge and Cardio Age presentations and method catalog. | A11, A13, A15 | Source and method are reachable for each visible number. Printed lab qualifiers and missing inputs survive edits and export. An unsupported composite remains unavailable. |
| A21 | Complete the Today dial, offline coaching, Patterns, journal comparisons, weekly review and staged dashboard publishing. | A17, A18, A19, A20 | Dial navigation preserves date and object ID. Removing source evidence invalidates affected patterns immediately. Offline notes work without a key. Dashboard HTML and JSON contain exactly the previewed metrics. |

**Beta gate.** Exercise A15–A21 with all five real destinations and repeat the A14 export/deletion cases against every new data family. Compare backup/restore with a fresh install and a populated app.

## Phase 6 • Integrations and phone release

| ID | Work | Depends on | Acceptance |
| --- | --- | --- | --- |
| A22 | Add CameraX capture, photo picker, bundled barcode/label/lab OCR, local dictation and Open Food Facts client. | A17, A20 | Lab OCR works offline on English, German and low-confidence fixtures. A lab image is discarded after review. An offline barcode miss and denied camera/microphone allow manual entry. |
| A23 | Add Keystore credentials, explicit provider/feature consent, Ask, optional photo estimates, request log and optional morning briefings. | A15, A21, A22 | Inspect recorded outbound requests. Disabling a scope, rotating a key or cancelling an estimate blocks subsequent access/late responses. Confirm-before-write, separate photo consent, protected-origin exclusion and log expiry pass on a release-like build. |
| A24 | Add GPS recording, GPX, calendar handoff, device actions, live checks, alerts, band wake and phone fallback, ordinary reminders and ongoing activity notifications. | A09, A18, A19 | Test screen-off routed workout, denied location, interrupted strap alarm with readback, restricted exact alarms and reboot. Display actual delivery capability and distinguish workout completion from route availability. |
| A25 | Add phone widgets, shortcuts and notification deep links backed by filtered, versioned snapshots. | A21, A24 | Clicking from cold start opens the correct destination. Unknown versions, stale data, denied access and deletion all render safe states. A shortcut cannot bypass an action's authorization. |
| A26 | Qualify the phone build, license screen, Android privacy disclosure and release/rollback process. | A16, A21, A23, A24, A25 | Execute the release matrix on a signed candidate, reconcile the manifest/SDKs with egress and store disclosures, publish a compatibility ledger and record unresolved differences. Confirm upgrade and data-preserving recovery before rollout. |

## Phase 7 • Independent extensions

| ID | Work | Depends on | Acceptance |
| --- | --- | --- | --- |
| A27 | Qualify experimental 5.0/MG by generation-specific codec, opt-in, firmware, model and capability. Start with offline decode and passive evidence. | A07, A09, A26 | Gen 4 frames cannot reach a Gen 5 writer or vice versa. Unknown firmware degrades safely. Add each supported capability only with independent redacted hardware evidence for its exact tuple. |
| A28 | Add Wear OS app, tile, complications and phone-mediated actions. | A25, A26 | A disconnected watch identifies stale data, honors revocation on reconnect and never becomes a second band owner. Repeat test on physical paired devices. |
| A29 | Evaluate optional on-device rewriting of offline coach notes. | A21, A26 | Use only a verified on-device path. Reject changed numerical claims and fall back to deterministic text on unsupported devices or model failure. |
