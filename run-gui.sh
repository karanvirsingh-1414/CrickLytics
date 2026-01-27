#!/bin/bash

# CricStatz GUI Launcher Script

echo "========================================"
echo "CricStatz - IPL Manager GUI"
echo "========================================"
echo ""

# Check if JavaFX is installed
if [ -z "$JAVAFX_HOME" ]; then
    echo "❌ JAVAFX_HOME not set!"
    echo ""
    echo "Please set JAVAFX_HOME first:"
    echo "  export JAVAFX_HOME=\"/usr/local/Cellar/openjfx/22.0.1/libexec\""
    echo ""
    echo "Or install JavaFX:"
    echo "  brew install openjfx"
    exit 1
fi

# Check if Java is installed
if ! command -v java &> /dev/null; then
    echo "❌ Java not installed!"
    echo "Install Java first: brew install openjdk"
    exit 1
fi

echo "✓ JavaFX found at: $JAVAFX_HOME"
echo "✓ Compiling project..."
echo ""

# Compile all Java files
javac --module-path "$JAVAFX_HOME" --add-modules javafx.controls,javafx.fxml *.java

if [ $? -ne 0 ]; then
    echo "❌ Compilation failed!"
    exit 1
fi

echo ""
echo "✓ Compilation successful!"
echo "✓ Starting CricStatz GUI..."
echo ""

# Run the GUI application
java --module-path "$JAVAFX_HOME" --add-modules javafx.controls,javafx.fxml CricStatzGUI

echo ""
echo "✓ CricStatz closed. Goodbye!"
