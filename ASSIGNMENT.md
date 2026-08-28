# Forward engineer take-home assignment

Candidate take-home. Confidential.

Build a legal negotiation assistant from the firm's history. Use the supplied matter archive to assess the Harborline agreement, show the precedent behind your position, and draft the response. Present working software, not a concept.

[Open the browser version](index.html), [download the PDF](output/pdf/blackwood-hart-forward-engineer-assignment.pdf), or [return to the kit README](README.md).

## Assignment at a glance

| Fact | Value |
|---|---:|
| Expected effort | 10-12 hours |
| Delivery window | 5 days |
| Final session | 45 minutes |
| Production archive | 35 TB |

## 01. Customer scenario

### The firm has 18 years of documents, not 18 years of clean data

**Fictional customer:** Blackwood & Hart LLP, a 50-lawyer firm with 18 years of matter history.

Its S3 estate contains approximately **12 million objects totaling 35 TB**: executed agreements, drafts, redlines, scans, exhibits, email exports, pleadings, research memoranda, and duplicates. Keys broadly follow client, matter, year, and document family, but naming and metadata quality vary across time and contractor-built systems.

The partners need a faster first pass on incoming agreements. It must reflect how the firm has negotiated similar language, not how a general-purpose model thinks the firm should negotiate.

**Your audience:** Treat the hiring team as the firm's partners, security lead, and internal technology owner. We stay in character during discovery and delivery.

## 02. Desired partner experience

### Give the partner a position they can defend

- Assess whether the firm would likely accept, reject, or escalate each provision and redline.
- Cite comparable matters, clauses, counterparties, document types, and observed results.
- Give at least three distinct postures: **conservative, balanced, and aggressive**.
- Draft posture-specific reply language or revisions.
- State what the evidence supports and what it cannot prove. Do not turn a small sample into a precise probability.
- Open from the existing portal, return a useful first result quickly, and leave an audit trail.

**A lawyer must review and approve final decisions and outgoing language.**

## 03. Existing environment

### The portal stays. Your system must fit it

The Java Swing desktop portal runs on managed Windows workstations. It has accumulated 12 years of contractor-built code and connects to LexisNexis and other legal-research providers. Its document viewer already mounts, searches, and traverses S3-backed assets. The portal remains the funded entry point. Do not replace it.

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
            +-- Candidate system
                Embedded panel, local bridge, or deep link
                Indexed precedent, identity, authorization context
```

This diagram is a starting point. Challenge its assumptions during discovery.

## 04. Your assignment

### Prove the decision loop with a working vertical slice

1. **Assess:** Evaluate several clauses in the supplied agreement and redlines.
2. **Prove:** Cite the source text and keep evidence separate from generated rationale.
3. **Recommend:** Give three distinct postures with bounded success estimates.

#### Minimum working capabilities

- A usable review flow plus a callable service boundary.
- Clause assessments that recommend accept, reject, or escalate.
- Citations that take a reviewer to the supporting source.
- Three negotiation postures with revised language or reply recommendations.
- A success estimate with its derivation, calibration approach, confidence, and limits.
- Measured latency for the core flow, with a clear split between precomputed, cached, synchronous, and asynchronous work.

#### Production topics to address

- Incremental ingestion, document lineage, deduplication, OCR, redline extraction, and versioning.
- Matter authorization, ethical walls, least privilege, encryption, audit, retention, and privileged content.
- Retrieval quality, temporal leakage, precedent selection, hallucination control, and human review.
- Legacy integration, low-risk rollout, failure isolation, evaluation, monitoring, cost, and ownership.
- Privacy and model-context controls, including treatment of sensitive data discovered in the supplied corpus.

## 05. Supplied materials

### The sample is small, uneven, and intentionally sensitive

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

**Permitted shortcuts:** Seed an index, mock expensive infrastructure, use hosted or local models, and narrow the clause set. Name each shortcut and its production replacement. The sample is synthetic. Treat it as confidential.

## 06. Customer engagement

### Use discovery to change the design

| Touchpoint | Expectation | What we observe |
|---|---|---|
| Discovery | One 25-minute conversation or concise question set within 24 hours. | How you prioritize, listen, and reduce ambiguity. |
| Midpoint | Optional 15-minute check-in or asynchronous update. | How you manage expectations and explain tradeoffs. |
| Pre-delivery | Runnable package and assumptions at least two hours before presentation. | Clear setup and on-time delivery. |

Record assumptions when an answer is unavailable. Tell us which unanswered question would change the design most. Use the optional [candidate worksheet](QUESTIONS.md) before discovery.

## 07. Deliverables

### Make it easy to run and hard to misread

1. Source code in your fork or a source archive.
2. README with setup, run, test, and demo instructions.
3. Working prototype with seeded data and no committed credentials.
4. Architecture diagram for the prototype and production path.
5. Short decision log: assumptions, alternatives, security/privacy, limitations, next steps.
6. Customer-facing presentation of no more than 10 slides.

## 08. Presentation

### Lead with the recommendation. Then show the proof

**20 minutes:** recommendation, customer problem, discovery decisions, evidence, estimates, architecture, security, tradeoffs, rollout, and the next decision you need from the firm.

**15 minutes:** live demonstration. **10 minutes:** questions. We may change a requirement or ask you to explain a failure mode.

## 09. Evaluation rubric

### We score the product and the judgment behind it

| Area | Weight | Signals |
|---|---:|---|
| Customer discovery & product judgment | 15% | Finds the real decision, asks questions that change the design, scopes coherently. |
| Working prototype & UX | 20% | The core flow works, responds quickly, shows evidence and uncertainty, and is easy to run. |
| Architecture & integration | 15% | Explains how the system scales beyond the sample, fits legacy constraints, and distinguishes shortcuts. |
| AI/data reasoning | 15% | Retrieval tied to source documents, defensible estimates, evaluation, and citations. |
| Security & legal risk | 10% | ACLs, ethical walls, privilege, sensitive data, audit, accountability. |
| Presentation & communication | 25% | Leads with a recommendation, runs a focused demo, explains tradeoffs plainly, and answers questions directly. |

## 10. Getting started

1. [Fork the public kit](https://github.com/closedloop-ai/blackwood-hart-interview-kit/fork), then clone and work in your fork. Do not open a pull request against the upstream repository.
2. Read the [kit README](README.md), [corpus guide](assets/sample-corpus/README.md), and [candidate worksheet](QUESTIONS.md).
3. Review the [integration notes](assets/integration/INTEGRATION_NOTES.md), [Bridge API specification](assets/integration/openapi.yaml), and [portal context example](assets/integration/portal-context.json).
4. Follow the [legacy portal guide](legacy-portal/README.md), then run [`legacy-portal/run.sh`](legacy-portal/run.sh) or [`legacy-portal/run.bat`](legacy-portal/run.bat).
5. Inspect the live [`GET http://127.0.0.1:8765/portal/context`](http://127.0.0.1:8765/portal/context) response after the portal starts.
6. Prepare the questions most likely to change your approach.

**Acceptance bar:** A partner can assess the supplied agreement and redlines, choose a posture, inspect the precedent, see where the evidence is weak, and understand how the prototype becomes a secure firm-wide system.
