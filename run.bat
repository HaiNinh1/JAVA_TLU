@echo off
echo Running Customer Management System...

REM Check if compiled classes exist
if not exist "out\Main.class" (
    echo Classes not found. Please compile first using compile.bat
    pause
    exit /b 1
)

REM Run the application with JDBC driver in classpath
java -cp "out;lib\*" Main

pause
