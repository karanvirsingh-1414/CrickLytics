#!/bin/bash

echo "========================================"
echo "CricStatz - IPL Manager (Dark GUI)"
echo "========================================"
echo ""

echo "Compiling project..."
javac Main.java Player.java Team.java Match.java FileManager.java CricStatzDarkGUI.java 2>&1

if [ $? -ne 0 ]; then
    echo "Compilation failed!"
    exit 1
fi

echo "✓ Compilation successful!"
echo "✓ Starting CricStatz Dark GUI..."
echo ""

java CricStatzDarkGUI

echo ""
echo "✓ CricStatz closed. Goodbye!"
