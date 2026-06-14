@echo off
echo ===================================================
echo   Starting Lost ^& Found Management System...
echo ===================================================
java -Dfile.encoding=UTF-8 -cp "bin;lib/*" App
if %errorlevel% neq 0 (
    echo [ERROR] Application closed with exit code %errorlevel%.
    pause
)
