@echo off
REM CricStatz GUI Launcher for Windows

echo ========================================
echo CricStatz - IPL Manager GUI
echo ========================================
echo.

REM Check if JAVAFX_HOME is set
if "%JAVAFX_HOME%"=="" (
    echo Error: JAVAFX_HOME is not set!
    echo.
    echo Please download JavaFX from https://gluonhq.com/products/javafx/
    echo Then set JAVAFX_HOME environment variable to the lib folder location
    echo.
    echo Example:
    echo   set JAVAFX_HOME=C:\javafx-sdk-22.0.1\lib
    pause
    exit /b 1
)

echo JavaFX found at: %JAVAFX_HOME%
echo Compiling project...
echo.

REM Compile all Java files
javac --module-path "%JAVAFX_HOME%" --add-modules javafx.controls,javafx.fxml *.java

if %ERRORLEVEL% NEQ 0 (
    echo Compilation failed!
    pause
    exit /b 1
)

echo.
echo Compilation successful!
echo Starting CricStatz GUI...
echo.

REM Run the GUI application
java --module-path "%JAVAFX_HOME%" --add-modules javafx.controls,javafx.fxml CricStatzGUI

echo.
echo CricStatz closed. Goodbye!
pause
