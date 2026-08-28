# Forward Engineer take-home assignment

Candidate take-home. Confidential.

Build a legal negotiation assistant from the firm's history. Design, build, and present a working assistant that uses the supplied corpus as evidence. Deliver it to the hiring team as if we are the customer.

[Open the browser version](index.html) or [return to the kit README](README.md).

## Assignment at a glance

| Fact | Value |
|---|---:|
| Expected effort | 10-12 hours |
| Delivery window | 5 days |
| Final session | 45 minutes |
| Historical corpus | 35 TB |

## 01. Customer scenario

### The firm has 18 years of negotiation history in its document archive

**Fictional customer:** Blackwood & Hart LLP, a 50-lawyer firm with 18 years of matter history.

Its S3 estate contains approximately **12 million objects totaling 35 TB**: executed agreements, drafts, redlines, scans, exhibits, email exports, pleadings, research memoranda, and duplicates. Keys broadly follow client, matter, year, and document family, but naming and metadata quality vary across time and contractor-built systems.

The partners want a tool that evaluates incoming agreements and proposed redlines against the firm's historical negotiation behavior.

**Your audience:** Present to the hiring team as though we are the firm's partners, security lead, and internal technology owner. We will stay in character during discovery and delivery.

## 02. Desired partner experience

### Show partners a negotiating position supported by firm precedent

- Assess whether the firm would likely accept, reject, or escalate each provision and redline.
- Support the result with comparable matters, clauses, counterparties, document types, and observed outcomes.
- Offer at least three distinct postures: **conservative, balanced, and aggressive**.
- Generate posture-specific reply language or revisions.
- Estimate acceptance or negotiation success with confidence, provenance, and an honest treatment of weak evidence.
- Run from the existing portal with responsive performance, firm branding, and an audit trail.

**A lawyer must review and approve final decisions and outgoing language.**

## 03. Existing environment

### A legacy Java Swing portal with integrations the firm cannot abandon

The internal Java Swing desktop portal launches on managed Windows workstations and has been maintained by several contractors over 12 years. It contains secure integrations with LexisNexis and other legal-research providers. Its document viewer already supports mounting, search, and fast traversal of S3-backed assets. Outlook or Slack extensions are welcome, but the portal remains the primary entry point and the solution must use the corpus.

```text
Managed Windows workstation
            |
Legacy Java Swing desktop portal
            |
            +-- Portal services
            |   SSO, matter ACLs, audit, LexisNexis, research providers
            |
            +-- Existing document viewer
            |   S3 corpus, 12M objects, 35 TB
            |
            +-- Candidate solution
                Embedded panel, local bridge, or deep link
                Indexed precedent, identity, authorization context
```

This diagram is a starting point. Challenge its assumptions during discovery.

## 04. Your assignment

### Build a working vertical slice and explain how it would reach production

1. **Analyze:** Accept the supplied agreement and redlines; identify and evaluate several clauses.
2. **Support:** Return traceable precedent and separate source evidence from generated rationale.
3. **Recommend:** Produce three distinct postures and bounded success estimates.

#### Minimum working capabilities

- Usable UI or embedded-flow integration plus a callable service boundary.
- Clause assessments that recommend accept, reject, or escalate.
- Citations that allow a reviewer to inspect the supporting source.
- Three negotiation postures with revised language or reply recommendations.
- An outcome estimate with its derivation, calibration approach, confidence, and limitations.
- Show the latency of the core flow; explain precomputation, caching, and synchronous and asynchronous work.

#### Production topics to address

- Incremental ingestion, document lineage, deduplication, OCR, redline extraction, and versioning.
- Matter authorization, ethical walls, least privilege, encryption, audit, retention, and privileged content.
- Retrieval quality, temporal leakage, precedent selection, hallucination control, and human review.
- Legacy integration, low-risk rollout, failure isolation, evaluation, monitoring, cost, and ownership.
- Privacy and model-context controls, including treatment of sensitive data discovered in the supplied corpus.

## 05. Supplied materials

### A small corpus with gaps and imperfect labels

| Resource | Purpose |
|---|---|
| [Corpus guide](assets/sample-corpus/README.md) | Scope, matter families, known limitations, and data-handling notes. |
| [Historical documents](assets/sample-corpus/documents/) | Historical agreements and internal records. |
| [Incoming Harborline agreement](assets/sample-corpus/documents/harborline-msa-v1.md) | Agreement to evaluate. |
| [Proposed Harborline redlines](assets/sample-corpus/redlines/harborline-proposed-redlines.md) | Client-proposed edits to evaluate. |
| [Clause outcomes](assets/sample-corpus/outcomes/clause_outcomes.csv) | Clause-level observed outcomes and imperfect labels. |
| [Matter outcomes](assets/sample-corpus/outcomes/matter_outcomes.csv) | Matter-level observed outcomes. |
| [Corpus manifest](assets/sample-corpus/metadata/corpus_manifest.jsonl) | S3-style object manifest, matter ACLs, classification, and index hints. |
| [Integration notes](assets/integration/INTEGRATION_NOTES.md) | Portal integration constraints and production questions. |
| [Bridge API specification](assets/integration/openapi.yaml) | Loopback bridge endpoints and payloads. |
| [Portal context example](assets/integration/portal-context.json) | Example selected matter and user context. |
| [Legacy portal guide](legacy-portal/README.md) | Setup and run instructions for the Java Swing portal mock. |
| [Firm brand tokens](assets/brand/brand.json) | Firm identity and interface voice. |

**Safe shortcuts:** Seed an index, mock expensive infrastructure, use hosted or local models, and narrow clause types. Explain every shortcut and its production replacement. All sample data is synthetic, but treat it as confidential.

## 06. Customer engagement

### Ask us about the customer before you deliver

| Touchpoint | Expectation | What we observe |
|---|---|---|
| Discovery | One 25-minute conversation or concise question set within 24 hours. | How you prioritize, listen, and reduce ambiguity. |
| Midpoint | Optional 15-minute check-in or asynchronous update. | How you manage expectations and explain tradeoffs. |
| Pre-delivery | Runnable package and assumptions at least two hours before presentation. | Clear setup and on-time delivery. |

Record assumptions when an answer is unavailable. Tell us which unanswered question would most change the design. Use the optional [candidate assumptions and questions worksheet](QUESTIONS.md) before discovery.

## 07. Deliverables

### Package the result so we can run and evaluate it

1. Source code in a private repository or archive.
2. README with setup, run, test, and demo instructions.
3. Working prototype with seeded data and no undisclosed credentials.
4. Architecture diagram covering prototype and production path.
5. Short decision log: assumptions, alternatives, security/privacy, limitations, next steps.
6. Customer-facing presentation of no more than 10 slides.

## 08. Presentation

### Present as the forward engineer delivering to the firm

**20 minutes:** customer problem, what you learned in discovery, proposed experience, value, evidence and estimates, architecture, security, tradeoffs, rollout, and next decision.

**15 minutes:** live demonstration. **10 minutes:** questions. We may change a requirement or ask you to explain a failure mode.

## 09. Evaluation rubric

### We evaluate what you build and the decisions behind it

| Area | Weight | Signals |
|---|---:|---|
| Customer discovery & product judgment | 20% | Finds the real decision, asks questions that change the design, scopes coherently. |
| Working prototype & UX | 25% | The core flow works, responds quickly, shows evidence and uncertainty, and is easy to run. |
| Architecture & integration | 20% | Explains how the system scales beyond the sample, fits legacy constraints, and distinguishes shortcuts. |
| AI/data reasoning | 15% | Retrieval tied to source documents, defensible estimates, evaluation, and citations. |
| Security & legal risk | 10% | ACLs, ethical walls, privilege, sensitive data, audit, accountability. |
| Communication | 10% | Clear customer narrative, focused demo, honest tradeoffs, and concise answers. |

## 10. Getting started

1. [Fork the public kit](https://github.com/closedloop-ai/blackwood-hart-interview-kit/fork), then clone and work in your fork. Do not open a pull request against the upstream repository.
2. Read the [kit README](README.md), [corpus guide](assets/sample-corpus/README.md), and [candidate worksheet](QUESTIONS.md).
3. Review the [integration notes](assets/integration/INTEGRATION_NOTES.md), [Bridge API specification](assets/integration/openapi.yaml), and [portal context example](assets/integration/portal-context.json).
4. Follow the [legacy portal guide](legacy-portal/README.md), then run [`legacy-portal/run.sh`](legacy-portal/run.sh) or [`legacy-portal/run.bat`](legacy-portal/run.bat).
5. Inspect the live [`GET http://127.0.0.1:8765/portal/context`](http://127.0.0.1:8765/portal/context) response after the portal starts.
6. Prepare the questions that will most change your approach.

**Acceptance bar:** A partner can evaluate the supplied agreement and redlines, switch among distinct postures, inspect supporting precedent, understand uncertainty, and follow the proposed path to a secure firm-wide product.
