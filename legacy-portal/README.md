# Legacy portal mock

This Swing app stands in for the firm's legacy portal. It is intentionally dated. `PortalDesktopLauncher` opens it in a normal desktop window.

The app starts a loopback bridge on `127.0.0.1:8765`. It loads complete matter documents from disk and exposes the selected document, matter, user, and permissions. The research connections are simulated. The candidate system opens in the default browser.

## Run

- Java 17 or newer
- macOS/Linux: `./run.sh`
- Windows: `run.bat`
- Maven: `mvn package && java --add-modules jdk.httpserver -jar target/blackwood-legacy-portal-1.0.0.jar`

Run from either the kit root (`./legacy-portal/run.sh`) or this directory (`./run.sh`) so the viewer can resolve `assets/sample-corpus`.

The server binds only to loopback. Authentication is intentionally absent.

## Related files

- [Assignment](../ASSIGNMENT.md)
- [Sample corpus](../assets/sample-corpus/README.md)
- [Integration notes](../assets/integration/INTEGRATION_NOTES.md)
- [Bridge API specification](../assets/integration/openapi.yaml)
- [Portal context example](../assets/integration/portal-context.json)
