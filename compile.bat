@echo off
echo ===================================================
echo   Compiling Lost ^& Found Management System...
echo ===================================================
if not exist bin mkdir bin
javac -encoding UTF-8 -d bin -cp "lib/*;src" src/*.java
if %errorlevel% neq 0 (
    echo [ERROR] Compilation failed!
    pause
    exit /b %errorlevel%
)
echo [SUCCESS] Compilation completed successfully. Compiled classes are in 'bin/' directory.
pause
