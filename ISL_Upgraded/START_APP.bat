@echo off
title ISL Knowledge Database - Launcher
color 0A

echo ============================================================
echo   ISL Knowledge Database - Build and Run
echo ============================================================
echo.

REM ── Paths ────────────────────────────────────────────────────
set JAVAFX_LIB=C:\javafx-sdk-21\javafx-sdk-21.0.1\lib
set MYSQL_JAR=lib\mysql-connector-j-8.0.33.jar
set OUT_DIR=out
set SRC_DIR=src

REM ── Validate required files ──────────────────────────────────
if not exist "%MYSQL_JAR%" (
    echo [ERROR] MySQL JAR not found: %MYSQL_JAR%
    echo         Place mysql-connector-j-8.0.33.jar inside the lib\ folder.
    pause & exit /b 1
)
if not exist "%JAVAFX_LIB%\javafx.controls.jar" (
    echo [ERROR] JavaFX SDK not found at: %JAVAFX_LIB%
    echo         Download JavaFX 21 from https://gluonhq.com/products/javafx/
    echo         and extract to C:\javafx-sdk-21\
    pause & exit /b 1
)

REM ── Create output folder ──────────────────────────────────────
if not exist "%OUT_DIR%" mkdir "%OUT_DIR%"

REM ── Collect all .java source files ───────────────────────────
echo [1/2] Compiling sources...
dir /s /b "%SRC_DIR%\*.java" > sources.txt 2>nul
if %errorlevel% neq 0 (
    echo [ERROR] No .java files found in %SRC_DIR%
    del sources.txt 2>nul
    pause & exit /b 1
)

javac -encoding UTF-8 ^
    -cp "%MYSQL_JAR%;%JAVAFX_LIB%\*" ^
    -d "%OUT_DIR%" ^
    @sources.txt

del sources.txt 2>nul

if %errorlevel% neq 0 (
    echo.
    echo [ERROR] Compilation failed. Fix the errors above and retry.
    pause & exit /b 1
)
echo        Compilation successful.
echo.

REM ── Run the application ──────────────────────────────────────
echo [2/2] Launching ISL Knowledge Database...
echo.

java ^
    -cp "%OUT_DIR%;%MYSQL_JAR%" ^
    --module-path "%JAVAFX_LIB%" ^
    --add-modules javafx.controls,javafx.fxml,javafx.graphics,javafx.base,javafx.swing,javafx.web,javafx.media ^
    com.isl.MainApp

if %errorlevel% neq 0 (
    echo.
    echo [ERROR] Application crashed. Check MySQL is running and isl_project database exists.
    echo         Run isl_project.sql in MySQL Workbench first.
)

pause
