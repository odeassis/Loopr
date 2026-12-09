# Product Discovery Document — Nutritional Tracking Platform

---

- ​​**Version:** 1.1
- **Original record date:** 11/30/2026
- **Last update:** 12/04/2026
- **Status:** Product scope and pilot agreed upon
- **Nature:** Record of discovery and product decisions
- **Technical context:** AVABio 380 (8 electrodes, 5/50/250 kHz) · Android clinical app · patient app

---

## 1. Executive Summary

Nulltri is a **nutritional tracking platform that bridges the gap between the consultation and the execution of a dietary plan**. Its primary promise to the patient is to help them get back on track when a meal deviates from the plan. For the nutritionist, the tracking features should highlight challenges and offer alternatives, assisting in decisions on how to make adjustments during follow-up appointments.

Version 1 covers the initial consultation and the follow-up via a web-based dashboard. The nutritionist records the patient’s medical history and assessment, prepares or manually transcribes the dietary plan, and publishes it to the patient’s Android app. All pilot participants will have their initial consultation with the founding nutritionist.

## 2. Premises

- P1. The product is being developed for the founding nutritionist’s clinic and must support multiple practitioners without requiring a rewrite.
- P2. The equipment is owned by the clinic; BLE (Bluetooth Low Energy) data capture occurs exclusively within the professional-facing app.
- P3. The patient uses the app for viewing data and following the plan; they are not involved in hardware configuration.
- P4. No derived metrics are calculated on the client-side (the app).
- P5. Clinical metrics are only made available to the patient after review by a professional.
- P6. The product does not provide medical diagnoses.
- P7. The clinic serves as the unit for registration and data isolation. The founder will be the first professional to use the dashboard. - P8. The dashboard guides and records the care process. Publishing the plan and releasing results to the patient are explicit actions taken by the nutritionist.

## 3. Product Thesis

The care process begins with the first consultation, during which the patient describes a challenge she faces in her daily eating routine. Together, they select a priority meal, and the nutritionist provides guidance on how to handle unexpected situations. During follow-up sessions, they review the recorded episodes to assess what occurred and determine whether any guidance requires adjustment.

### 3.1 Core Loop

```mermaid
flowchart TD
A["First consultation via web dashboard"] --> B["Nutritionist publishes the plan and alternatives for the priority meal"]
B --> C["Patient views the day's meals on the Android app"]
C --> D["Patient reviews alternatives and records the outcome"]
D --> E["Nutritionist reviews the challenges encountered and the alternatives used"]
E --> F["During the follow-up, the patient and nutritionist decide on necessary adjustments"]
F --> B
```

### 3.2 Initial Consultation and Publication

The nutritionist initiates a consultation session, which includes sections for anamnesis, assessment, a care plan, and guidance. She can navigate between these sections as the conversation unfolds, save the session as a draft, and resume it later. The anamnesis is completed by the professional during the consultation, following a framework established by the founder. Frequently referenced data—such as meal routines and reported dietary restrictions—can be captured in structured fields, while personal accounts and observations can be entered as free text. The specific fields will be defined based on the established framework.

During the initial consultation, the patient and the nutritionist identify a specific meal that typically deviates from the plan. The professional manually records the meals, portion sizes, guidance, and alternatives, preparing one or two options for this priority meal, along with practical instructions on when to use each one. Calculations performed using external tools can serve as a basis for populating the plan within Nulltri.

The dashboard provides a preview of what the patient will receive. Finalizing the consultation session and publishing the care plan are separate actions. The intended workflow is to publish the plan during the consultation itself. If certain details require further confirmation, the session can be saved, and the plan will remain in draft status until it is published. The nutritionist then grants access and asks the patient to open the priority meal section and locate the agreed-upon alternative.

The assessment section allows for the manual entry of measurement results. The professional can choose which specific results and comments to share with the patient.

### 3.3 Execution in the Patient App

- The **Today** screen displays all meals for the day and highlights the priority meal, providing direct access to "View alternatives" and the logging feature.
- The care plan follows a recurring weekly structure. When publishing a change, the nutritionist selects an effective start date. Each logged entry remains associated with the guidance that was in effect on the date the meal occurred.
- Patients can set a daily reminder for the priority meal; the notification opens the meal entry for that specific day. - The outcome is recorded with a single tap: **Followed the plan**, **Used an alternative**, or **Did it differently**. Providing a reason is optional—for instance, it could indicate a lack of time or missing ingredients. Days with no response appear as **No record** on the dashboard.
- Recipes can be linked directly to a specific meal or alternative and are included in the tracking overview.
- Under **Progress**, the patient can view the date, released results, and the nutritionist’s comments for each consultation.

### 3.4 Follow-up Consultation

The dashboard provides a summary of reported challenges and any alternatives used, with the option to view daily details. The nutritionist reviews this summary during the follow-up consultation. This session is treated as a new appointment, with access to the initial consultation records, the current plan, and the history of plan execution. The professional documents what the patient has confirmed and, in cases of change, notes which guidance was adjusted and why.

---

## 4. Recording Ideas

Verdict Legend:

- **ADOPT**
- **ADOPT WITH MODIFICATIONS**
- **POSTPONE**
- **DISCARD**
- **REFERENCE**

### I1 — Adding value to the consultation beyond a report and a printed diet plan

- **Origin:** Author
- **Verdict: ADOPT (core thesis)**

This is the product’s fundamental value proposition. It is justified because the current consultation deliverable is inadequate and easily lost—a piece of paper that the patient often misplaces.

**Consideration:** There is a risk that "adding value" could turn into an accumulation of features lacking a cohesive focus. This is mitigated by the adherence criteria outlined in section 3.

### I2 — Patient app as a comprehensive experience

- **Origin:** Author
- **Verdict: ADOPT (with reduced scope)**

**Consideration:** The Android v1 version focuses execution on the **Today** view, with the plan available for reference and results published under **Progress**. Recipes appear within the corresponding meal or option.

### I3 — Calendar for following the plan

- **Source:** Author
- **Verdict: ADOPT for v1 — top priority**

The most valuable—yet least glamorous—feature of the project. It is the mechanism through which a prescription is translated into behavior.

**Note:** The weekly schedule is recurring and allows for changes with a specified start date. The calendar must account for the patient’s time zone and link entries to the guidance in effect for that specific day. Version 1 includes an optional daily reminder for the priority meal.

### I4 — Gamification

- **Origin:** Author
- **Verdict: POSTPONE**

**Consideration:** Re-evaluate badges and streaks after observing which behaviors are worth reinforcing. A future iteration could recognize the execution of the plan—or the act of getting back on track—while allowing for up to two "rest days" within a streak.

### I5 — Nutritionist’s products: mini-courses, recipes, protocols (paid or free; linked or unlinked to consultations)

- **Origin:** Author
- **Verdict: ADOPT WITH MODIFICATIONS and segmentation**

This breaks down into three distinct categories with very different cost implications:

- **Recipes:** Included in v1; linked to specific meals and integrated into the ongoing care/monitoring process.
- **Protocols (as templates):** To be reconsidered once the clinic identifies specific guidance that is frequently repeated.
- **Video-based mini-courses:** Candidates for a later stage. The initial test should be driven by demand for a specific topic.

**Consideration:** When there is demand for a specific resource, the clinic can test selling it as a standalone item through existing channels. The results will inform future investment in dedicated checkout systems and payment processing.

**Regulatory consideration:** An independent educational course does not confer a professional qualification; the certificate must explicitly state this. Claims regarding "weight loss" or "muscle gain" require careful copywriting.

### I6 — "Nutritionist’s Recommendations" (including a catalog of local merchants and products)

- **Origin:** Author
- **Verdict: ADOPT WITH MODIFICATIONS**

**Consideration:** A catalog of local merchants is an "operational graveyard." Who handles the data entry? Who updates prices and SKUs? How are store closures managed? If the answer is "the nutritionist," she effectively ends up with a second, unpaid job.

Modification: Recommendations should be **clinical and general** in nature, rather than commercial. The plan specifies "brown rice, up to 100 mg of sodium per 100 g, no added sugar." The app translates this into a specific product—in v2, via an affiliate marketplace link. A proprietary local catalog will only be introduced in v3, featuring 3–5 stores per city, with a designated person responsible for updates.

**Regulatory consideration:** Recommendations involving commissions require transparency (Nutritionist’s Code of Ethics, CFN Resolution 599/2018). This must be clearly indicated in the UI, ensuring that clinical criteria always take precedence over commercial interests.

### I7 — Photos of nutrition labels, product comparisons, and analysis of "why Y is better than Z"

- **Source:** Author
- **Verdict: POSTPONE AS A STANDALONE MODULE**

Revisit this once recurring questions regarding purchasing decisions linked to the plan arise. An initial test could involve comparing two products for the same meal to see if such a comparison helps the patient make a choice.

**Consideration:** The verdict must be **deterministic**—not generated by an unconstrained LLM. A rules engine should normalize both labels to a 100 g basis, apply the standards set by RDC 429/2020 and the NOVA classification (identifying ultra-processed foods, high sodium via front-of-pack labeling, added sugar, and fiber content), and then issue a structured verdict. The LLM should merely draft the final statement based on this verdict. If the LLM hallucinates, the professional will lose trust and abandon the feature.

**Consideration:** A major pitfall lies in the variation between "per serving" vs. "per 100 g" bases, household measurements, and %DV (Daily Value). Brazilian food labels are designed in a way that complicates direct comparison. Without rigorous normalization, the comparison tool could produce nonsensical results. If the data bases are divergent and cannot be normalized, the system should issue an explicit warning rather than providing a numerical comparison.

**Technical consideration:** Issues such as perspective distortion, reflections, and curved packaging mean that OCR (optical character recognition) must include a fallback option for manual data entry.

### I8 — Reference to Whop and Webdiet/Dietbox

- **Origin:** Author
- **Verdict: REFERENCE (not a feature)**

Whop serves as a model for checkout, paid content, and creator payouts. Webdiet and Dietbox serve as a functional baseline for prescriptions and anthropometry.

**Note:** What is being adopted from Whop is the **payout model**, not the storefront. From Webdiet and Dietbox, the clinical comprehensiveness is adopted; the improvement lies in addressing the current lack of an execution layer.

### I9 — Capturing bioimpedance data from the scale

- **Origin:** Author
- **Verdict: DEFER AUTOMATIC CAPTURE**

Detailed in a separate document (reverse engineering, driver, fixture). High risk and uncertain timeline.

**Note:** v1 will support manual entry. Automatic capture is a separate deliverable.

### I10 — Patient view: metrics, history, and progress

- **Origin:** Author
- **Verdict: ADOPT**

**Note:** v1 will display results and the nutritionist’s assessment for each consultation, once published. Trend charts and target ranges are reserved for a later phase. The specifications for these visualizations must adhere to established rules: labeling of estimates, seven-day moving average, fixed axes, prioritization of individual target ranges, and the placement of impedance and phase angle data outside the standard view.

### I11 — Web-based system for professionals: plan creation and comprehensive clinical view

- **Origin:** Author
- **Verdict: ADOPT**

The web dashboard facilitates both the initial consultation and follow-up visits. It organizes the medical history (anamnesis), assessments, manual data entry, and the publication of plans, guidance, and consultation history. The execution summary provides context for follow-up appointments. **Note:** Version 1 (v1) allows for the manual preparation or transcription of a nutrition plan. Improvements to data entry, nutritional calculations, and the food composition database will be evaluated based on observations of the clinical workflow.

---

## 5. Cross-cutting considerations

### 5.1 Food composition database

In v1, the nutrition plan is populated manually by the nutritionist. If the process of entering plans becomes a recurring bottleneck, the first step should be to identify which part of the workflow is the most time-consuming. When the need for built-in calculation features within Nulltri arises, various databases—such as TACO (NEPA/Unicamp), TBCA (USP), POF/IBGE, or other commercial or curated alternatives—should be evaluated, taking into account their terms for commercial use and associated costs.

### 5.2 Regulatory

- CFN Resolution 599/2018 (ethics and advertising): requires transparency regarding commercial recommendations and sets limits on the disclosure of client outcomes.
- Tele-nutrition: must comply with current regulations, including requirements for professional identification and medical/clinical record-keeping.
- Law 8.234/91: the prescription of diets and supplements is an exclusive professional prerogative; the app does not generate prescriptions autonomously.
- RDC 429/2020 and IN 75/2020: pertain to food labeling and serve as the foundation for the comparison engine.
- LGPD (General Data Protection Law) 13.709/2018: health data is classified as sensitive (Art. 11); requires granular consent, with the roles of "controller" and "processor" defined by contract.
- Law 9.609/98, Art. 6, IV: provides the legal basis for reverse engineering for the purpose of interoperability.

### 5.3 Payments and platforms

Initial revenue is expected to be generated through SaaS subscriptions purchased by clinics. For individual content items, the initial pilot will utilize the sales channels already established by the clinic. Options such as web-based checkout, in-app consumption, and revenue-sharing models can be evaluated following this pilot, alongside an assessment of platform-specific policies and the reach of various payment providers. ### 5.4 Multi-tenancy

Isolation is implemented at the clinic level, starting from the very first migration, using a `tenant_id` and Row-Level Security (RLS), as per the original technical proposal. Patients, consultations, care plans, and records all belong to the clinic. The pilot phase begins with the founder as the sole practitioner. Adding another practitioner will require defining which patients they can access and who is authorized to publish changes.

### 5.5 Content and Time Leverage

The ability to reuse prescriptions within a care plan has been a feature since v1. Guidance that a clinic provides repeatedly is a prime candidate for conversion into reusable templates. The demand for courses, catalogs, and other types of content will be evaluated after observing the role they play in the execution of care plans.

### 5.6 Defensibility

Content and catalogs can be replicated within a single quarter by a well-capitalized competitor. The true defensibility lies in the accumulation of adherence data combined with the time saved by the practitioner. Focus on building around the loop, not the storefront.

---
## 6. Revenue Model


| #   | Source                                                | Role         | Note                                     |
| --- | ----------------------------------------------------- | ------------ | ---------------------------------------- |
| R1  | SaaS contracted by the clinic                         | Primary      | Test the offering with external clinics after the pilot. Pricing and billing units to be determined during this test. Billing per active patient is a hypothesis from the brainstorming phase. |
| R2  | Revenue sharing on content (90/10 split)              | Secondary    | Evaluate checkout process and revenue distribution after testing individual sales through the clinic’s own channels. |
| R3  | Affiliate commissions on products                     | Complementary| Never the primary revenue stream.        |
| R4  | Professional marketplace                              | Future       | Only after retention has been proven with a clinic. |


---

## 7. Scope

### 7.1 v1

- **Web Dashboard.** Clinic and patient registration; initial consultations and follow-ups; medical history (anamnesis); assessments with manual data entry; nutrition plans created by the nutritionist (with preview and publishing features); patient history; execution summaries; and release of results.
- **Android App.** Full nutrition plan displayed on a calendar; priority meals with approved alternatives; an optional daily reminder; one-tap outcome logging; recipes linked to specific meals; and access to results published after each consultation.
- **Access and Data Isolation.** Data is linked to the clinic from the outset; the founder manages initial operations, with patient access enabled during the consultation.

### 7.2 Future Deliverables

- Automated bioimpedance data capture, trend charts, and target ranges.
- Protocol templates, behavioral gamification, and context-aware meal notifications.
- Nutritional calculation and food composition database, based on the workflows observed during the creation of nutrition plans.
- A label-comparison tool (via photo) as a standalone module, to be implemented once recurring purchase scenarios are identified. - Video content, web checkout, and revenue sharing, as per the single-offer test.
- iOS app, accounting for the number of eligible patients excluded from the pilot due to using an iPhone.
- HL7 and FHIR export, local catalog, professional marketplace, wearables, and supplements.

### 7.3 Brainstorming items to be confirmed

CSV export and PDF import remain as proposals to be specified. Manual entry is the agreed-upon approach for the pilot.

### 7.4 Excluded from the initial scope

Open chat, ranking, social networking, weight-based gamification, health insurance integration, and course certificates.

---

## 8. Impact on data model

The v1 model must represent clinics, patients, professionals, and consultations—distinguishing between initial visits and follow-ups. Manual assessments and the release of results must be linked to the specific consultation during which they were recorded.

Plans and meals (`plan`, `plan_meal`, `plan_item`) must preserve the validity period of each published version. Meals follow a recurring schedule and may include associated alternatives and recipes. The execution record (`adherence_event`) stores the outcome and, where applicable, the reason. It must reference the meal as prescribed for that specific day and support queries by patient, date, and event type.

Future concepts will reference the following entities: `content_asset`, `content_entitlement`, `order`, `product`, `product_nutrient`, `label_scan`, `comparison_result`, `rule_verdict`, `merchant`, `affiliate_link`, `course`, `lesson`, and `progress`.

---
## 9. Resolution of Initial Decisions


| # | Topic | Decision |
| --- | --- | --- |
| D1 | Data isolation | Multi-tenant by clinic from the outset, with the founder serving as the first practitioner. |
| D2 | Content | Recipes included in v1. Test individual sales through clinic channels if there is demand for specific materials. |
| D3 | Food database | Manual plan creation in v1. Revisit the choice of database if in-product calculation addresses a recurring bottleneck. |
| D4 | Label photo analysis | Dedicated module to be added later, once recurring purchasing questions related to the plan arise. |
| D5 | Platforms | Web dashboard for the nutritionist and Android app for the patient in v1. Track instances where iPhone usage prevents access during the pilot. |


---

## 10. Risks


| Risk                                       | Prob. | Impact | Mitigation                                                 |
| ------------------------------------------- | ----- | ------- | --------------------------------------------------------- |
| Scope creep due to feature accumulation     | High  | High    | Prioritize the workflow from the initial consultation to the follow-up; apply pilot criteria. |
| Local catalog becoming an unsustainable operation | High  | High    | Use generic recommendations; opt for affiliate partnerships rather than an in-house store. |
| LLM "hallucinating" (inventing) label analysis | Med.  | High    | Verdict based on rules; text generated by LLM; review via sampling. |
| Food database lacking commercial license    | Med.  | High    | Verify commercial usage terms when evaluating nutritional calculation tools. |
| Undeclared conflict of interest             | Med. | Med.    | Include a transparency label on recommendations. |
| In-app purchase (IAP) fees eroding revenue  | High  | Med.    | Use web-based checkout; content consumed within the app. |
| Authorship contested by Avanutri            | Low   | Med.    | Art. 6, item IV, of Law 9.609/98; timestamped user-generated entries |
| Abandonment due to excessive friction in the logging process | high | high | One-tap logging and an optional daily reminder. |
| Dashboard requires too much effort during the consultation | — | — | Measure the time spent on logging, publishing, and reviewing during the pilot. |


---

## 11. Pilot at the founding clinic

### 11.1 Participants and execution

- Recruit **6 to 8 patients** who are scheduled for their **first consultation with the founding nutritionist**, use Android devices, have a follow-up appointment scheduled, and report having recently encountered an unexpected situation regarding a routine meal. Keep a record of how many eligible patients were excluded because they use an iPhone.
- During the medical/nutritional history intake, note what happened during the most recently reported episode and how the patient handled it. Use this account to select a priority meal and prepare alternatives.
- Grant access during the consultation and demonstrate where to find the alternative. Document the demonstration and the patient’s first use of the tool at home as separate events.
- Monitor for **14 days** and review during the scheduled follow-up appointment, using the dashboard summary and the patient’s own account.

### 11.2 Indicators for moving forward

| What to observe | Pilot indicator |
| --- | --- |
| Value for the patient | **At least three patients** turn to an alternative when faced with an unexpected situation and report that consulting it made their decision-making easier. During the follow-up, ask them to describe the episode and what actions they took. |
| Value for the nutritionist | In **at least two follow-up appointments**, the professional identifies a pattern in the logs, confirms it with the patient, and uses this information to adjust their guidance. |
| Operational effort | The goal is to take **up to 10 minutes** to record and publish a plan—already defined by the nutritionist—and **up to 5 minutes** to review a patient’s progress before a follow-up appointment. Time spent using the dashboard should be measured separately from the clinical time spent during the consultation. |

If few unexpected issues arise during the pilot, adjust the recruitment process or extend the observation period. If any step hits a roadblock, adjust it and re-test that specific stage. If positive signs emerge and the workflow fits into the nutritionist’s routine, test the process with a second nutritionist. The commercial offering will be tested with external clinics following the pilot; pricing is yet to be determined.

## 12. Next steps

1. Use the founder’s initial consultation script to define the fields for the patient history (anamnesis) and assessment.
2. Specify the screens and states for the consultation, care plan, execution, and follow-up, in accordance with the agreed-upon workflow.
3. Prepare the protocol for recruitment, onboarding, observation of clinical encounters, and time tracking during the pilot.

---

**Final note:** This document is a living record. An idea that is postponed is not a dead idea, but it requires an explicit trigger for re-evaluation—for example: "a local directory will only be introduced once there are ten paying professionals in the same city." Without such a trigger, postponed items tend to creep back into the scope due to external pressure.