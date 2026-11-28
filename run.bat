@echo off
setlocal
title Hotel Management System
rem Always work inside the folder where this file is stored
cd /d "%~dp0"

echo ============================================
echo   HOTEL MANAGEMENT SYSTEM - launcher
echo ============================================
echo.

if not exist "src\hotel\Main.java" goto nofile

rem ---- find the Java compiler (javac): PATH first, then JAVA_HOME ----
set "JAVAC=javac"
set "JAVA=java"
javac -version >nul 2>nul
if errorlevel 1 (
    if defined JAVA_HOME if exist "%JAVA_HOME%\bin\javac.exe" (
        set "JAVAC=%JAVA_HOME%\bin\javac.exe"
        set "JAVA=%JAVA_HOME%\bin\java.exe"
    )
)
"%JAVAC%" -version >nul 2>nul
if errorlevel 1 goto nojdk

echo Using:
"%JAVAC%" -version
echo.

echo Compiling the project...
if not exist "out" mkdir "out"
"%JAVAC%" -encoding UTF-8 -d out src\hotel\*.java
if errorlevel 1 goto compileerror
echo Compilation successful.
echo.

"%JAVA%" -cp out hotel.Main
goto end

:nofile
echo ERROR: src\hotel\Main.java was not found.
echo Please EXTRACT the zip first (right-click - Extract All),
echo then run run.bat from the extracted HotelManagement folder.
goto end

:nojdk
echo ERROR: The Java JDK (javac) was not found.
echo A JDK is needed, not just the JRE.
echo 1. Install JDK 8 or newer (for example Oracle JDK or Eclipse Temurin).
echo 2. Make sure its "bin" folder is in PATH (or JAVA_HOME is set).
echo 3. Close this window and run run.bat again.
goto end

:compileerror
echo.
echo ERROR: Compilation failed. Please read the message above.
goto end

:end
echo.
pause
endlocal
