# Blackwood & Hart: Forward Engineer Interview Kit

Choose the assignment format that fits how you are viewing the kit:

- [Browser assignment](index.html): branded version for a local browser. No web server is required.
- [GitHub assignment](ASSIGNMENT.md): complete Markdown version for repository review.

## Candidate resources

- [Candidate assumptions and questions](QUESTIONS.md)
- [Synthetic precedent corpus guide](assets/sample-corpus/README.md)
- [Portal integration notes](assets/integration/INTEGRATION_NOTES.md)
- [Bridge API specification](assets/integration/openapi.yaml)
- [Portal context example](assets/integration/portal-context.json)
- [Legacy portal setup and run guide](legacy-portal/README.md)

## Quick start

1. [Fork the public kit](https://github.com/closedloop-ai/blackwood-hart-interview-kit/fork), then clone and work in your fork. The upstream repository is distribution-only. Do not open a pull request against it.
2. Read the [assignment](ASSIGNMENT.md) and [corpus guide](assets/sample-corpus/README.md).
3. Review the [candidate worksheet](QUESTIONS.md) before customer discovery.
4. Run the legacy portal mock:
   - macOS/Linux: `cd legacy-portal && ./run.sh`
   - Windows: `cd legacy-portal` then `run.bat`
   - Maven: `mvn package`, then `java -jar target/blackwood-legacy-portal-1.0.0.jar`

Java 17+ is recommended. The mock uses only the JDK and does not connect to real services.

## Candidate data boundary

All people, firms, clients, matters, agreements, and outcomes in this kit are fictional and synthetic. No legal advice or real client data is included.
