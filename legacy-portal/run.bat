@echo off
where mvn >nul 2>nul
if %errorlevel%==0 (
  call mvn -q package
  java --add-modules jdk.httpserver -jar target\blackwood-legacy-portal-1.0.0.jar
  exit /b
)
if not exist target\classes mkdir target\classes
javac --release 17 --add-modules jdk.httpserver -d target\classes src\main\java\com\blackwoodhart\portal\*.java
java --add-modules jdk.httpserver -cp target\classes com.blackwoodhart.portal.PortalDesktopLauncher
