#!/usr/bin/env sh
set -eu
if command -v mvn >/dev/null 2>&1; then mvn -q package; exec java --add-modules jdk.httpserver -jar target/blackwood-legacy-portal-1.0.0.jar; fi
mkdir -p target/classes
javac --release 17 --add-modules jdk.httpserver -d target/classes src/main/java/com/blackwoodhart/portal/*.java
exec java --add-modules jdk.httpserver -cp target/classes com.blackwoodhart.portal.PortalDesktopLauncher
