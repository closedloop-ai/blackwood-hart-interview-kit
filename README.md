# Blackwood & Hart: Forward engineer interview kit

Read the assignment in either format:

- [Browser assignment](index.html): branded local version. No web server required.
- [Markdown assignment](ASSIGNMENT.md): complete version for repository review.
- [PDF assignment](output/pdf/blackwood-hart-forward-engineer-assignment.pdf): downloadable, print-ready version.

## Candidate resources

- [Candidate assumptions and questions](QUESTIONS.md)
- [Synthetic precedent corpus guide](assets/sample-corpus/README.md)
- [Portal integration notes](assets/integration/INTEGRATION_NOTES.md)
- [Bridge API specification](assets/integration/openapi.yaml)
- [Portal context example](assets/integration/portal-context.json)
- [Legacy portal setup and run guide](legacy-portal/README.md)

## Quick start

1. [Fork the public kit](https://github.com/closedloop-ai/blackwood-hart-interview-kit/fork), then clone your fork. The upstream repository is read-only. Do not open a pull request against it.
2. Read the [assignment](ASSIGNMENT.md) and [corpus guide](assets/sample-corpus/README.md).
3. Review the [candidate worksheet](QUESTIONS.md) before customer discovery.
4. Run the legacy portal mock:
   - macOS/Linux: `cd legacy-portal && ./run.sh`
   - Windows: `cd legacy-portal` then `run.bat`
   - Maven: `mvn package`, then `java --add-modules jdk.httpserver -jar target/blackwood-legacy-portal-1.0.0.jar`

Use Java 17 or newer. The mock uses only the JDK and does not connect to real services.

## Candidate data boundary

Every person, firm, client, matter, agreement, and result in this kit is fictional. The kit contains no legal advice or real client data.
