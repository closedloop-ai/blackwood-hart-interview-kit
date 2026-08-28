# Legacy portal mock

This is a deliberately old-fashioned Java Swing desktop portal. `PortalDesktopLauncher` opens the portal in a normal desktop window with the integration constraints and visual character of the firm's legacy application.

The app starts a loopback bridge on `127.0.0.1:8765`. The portal lists the representative matter documents, loads each complete fixture from disk, simulates the existing research integrations, exposes the selected matter and user context, and opens a candidate-configured solution URL.

## Run

- Java 17 or newer
- macOS/Linux: `./run.sh`
- Windows: `run.bat`
- Maven: `mvn package && java --add-modules jdk.httpserver -jar target/blackwood-legacy-portal-1.0.0.jar`

Run from either the kit root (`./legacy-portal/run.sh`) or this directory (`./run.sh`) so the viewer can resolve `assets/sample-corpus`.

The server binds only to loopback. It is a mock and does not implement production authentication.

## Related files

- [Assignment](../ASSIGNMENT.md)
- [Sample corpus](../assets/sample-corpus/README.md)
- [Integration notes](../assets/integration/INTEGRATION_NOTES.md)
- [Bridge API specification](../assets/integration/openapi.yaml)
- [Portal context example](../assets/integration/portal-context.json)
