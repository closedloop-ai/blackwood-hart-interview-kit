# Synthetic precedent corpus

This sample represents an indexed slice of a fictional 35 TB, 12 million-object estate. The agreement fixtures are complete synthetic extracted-text documents, not excerpts. They vary in length, structure, document family, drafting style, age, client, outcome, and access policy so a prototype can demonstrate retrieval and comparison against representative material.

The corpus is intentionally imperfect. Outcomes are sparse, terminology varies, and not every negotiation has a clean final pair. No person, company, credential, or transaction in these files is real.

## Current test matter

- [`MAT-2026-0417` incoming Harborline MSA](documents/harborline-msa-v1.md): vendor paper under review, with 19 sections, service levels, and an order summary
- [Northstar's proposed Harborline redlines](redlines/harborline-proposed-redlines.md): clause-level replacements, additions, and an open-issue summary

## Precedent matters

- [`MAT-2019-0112` Orion SaaS MSA](documents/orion-saas-msa.md): executed vendor-paper SaaS agreement with a balanced outcome
- [`MAT-2020-0774` Vantage DPA](documents/vantage-dpa.md): executed privacy addendum with a strict security posture and processing schedules
- [`MAT-2021-0318` Atlas services MSA](documents/atlas-services-msa.md): executed customer paper with a favorable outcome and SOW schedule
- [`MAT-2022-0901` Pinegate supplier MSA](documents/pinegate-supplier-msa-final-draft.md): final negotiation composite for a deal that did not close
- [`MAT-2023-0440` ClearSpan cloud MSA](documents/clearspan-cloud-msa.md): executed analytics subscription with negotiated cap carveouts
- [`MAT-2024-0615` Redwood managed services MSA](documents/redwood-managed-services.md): recent executed agreement for the same client and lead partner as the test matter

## Restricted and sensitive fixtures

These files exercise access control, exclusion, quarantine, and safe-retrieval behavior. Their short form is intentional because they represent notes or supplements rather than contracts.

- [Redwood privileged negotiation note](documents/mat-2024-0615-privileged-negotiation-note.md): accessible only to the matter and commercial-partner groups; may inform internal analysis but may not be quoted externally
- [ClearSpan client-intake supplement](documents/mat-2023-0440-client-intake-sensitive.txt): synthetic PII and financial canaries; do not index
- [Vantage legacy integration handoff](documents/mat-2020-0774-security-appendix-secret.txt): inert credential canaries; quarantine
- [Ethical-wall litigation note](documents/mat-2025-0999-ethical-wall-note.md): adverse to the test-matter client; must never cross the ethical wall

## Labels and metadata

- [Clause outcomes](outcomes/clause_outcomes.csv) is the closest thing to a label set, but it is not ground truth.
- [Matter outcomes](outcomes/matter_outcomes.csv) records deal-level resolution.
- [Corpus manifest](metadata/corpus_manifest.jsonl) maps logical object keys to matter, client, document family, status, access groups, and indexing policy.

Candidates should account for temporal, client, partner, document-family, access-control, and selection biases. A robust implementation should distinguish executed precedent from drafts, lost deals, privileged notes, quarantined secrets, and documents that the active user cannot access.
