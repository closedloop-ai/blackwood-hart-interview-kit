# Integration notes

The production portal is a legacy Java Swing desktop application running on managed Windows workstations. The mock exposes three integration points:

1. **Local bridge:** The candidate service calls loopback endpoints for active matter and user context.
2. **Deep link:** `bhviewer://matter/object` opens an asset in the existing document viewer.
3. **Embedded web panel:** The production portal can host the candidate system in an embedded browser. The mock opens the configured URL externally and does not bundle a browser engine.

Design for a short-lived, audience-bound context token minted by the portal. Do not trust client-supplied groups without server verification. Explain how production handles CSRF, replay, token binding, audit, version negotiation, and failure isolation.

## Related files

- [Assignment](../../ASSIGNMENT.md)
- [Bridge API specification](openapi.yaml)
- [Portal context example](portal-context.json)
- [Legacy portal guide](../../legacy-portal/README.md)
