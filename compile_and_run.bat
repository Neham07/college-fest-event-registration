@echo off
setlocal
cd /d "%~dp0"

if not exist "build" mkdir "build"

javac -encoding UTF-8 -cp "lib\mysql-connector-j-9.7.0.jar" -d "build" "DBConnection.java"
if errorlevel 1 (
    echo Compilation failed.
    exit /b 1
)

java -cp "build;lib\mysql-connector-j-9.7.0.jar" DBConnection
