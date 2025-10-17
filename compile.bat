@echo off
echo Compiling Java Customer Management System...

REM Create output directory if it doesn't exist
if not exist "out" mkdir out

REM Compile Java files with JDBC driver in classpath
javac -cp "lib\*" src\*.java -d out

if %ERRORLEVEL% EQU 0 (
    echo Compilation successful!
) else (
    echo Compilation failed! Please check for errors.
    pause
)
