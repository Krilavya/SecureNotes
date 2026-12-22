@echo off
setlocal
set MAVEN_VERSION=3.9.11
set MAVEN_HOME=%~dp0.mvn\wrapper\apache-maven-%MAVEN_VERSION%
set MAVEN_ZIP=%~dp0.mvn\wrapper\apache-maven-%MAVEN_VERSION%-bin.zip

if exist "%MAVEN_HOME%\bin\mvn.cmd" goto runmaven

echo Maven %MAVEN_VERSION% is not installed globally. Downloading it into this project...
powershell -NoProfile -ExecutionPolicy Bypass -Command "$ProgressPreference='SilentlyContinue'; Invoke-WebRequest -Uri 'https://archive.apache.org/dist/maven/maven-3/%MAVEN_VERSION%/binaries/apache-maven-%MAVEN_VERSION%-bin.zip' -OutFile '%MAVEN_ZIP%'"
if errorlevel 1 (
  echo Download failed. Check your internet connection or try the alternate Apache mirror: https://archive.apache.org/dist/maven/
  exit /b 1
)
powershell -NoProfile -ExecutionPolicy Bypass -Command "Expand-Archive -LiteralPath '%MAVEN_ZIP%' -DestinationPath '%~dp0.mvn\wrapper' -Force"
if errorlevel 1 exit /b 1

del "%MAVEN_ZIP%" 2>nul

:runmaven
call "%MAVEN_HOME%\bin\mvn.cmd" %*
exit /b %ERRORLEVEL%
