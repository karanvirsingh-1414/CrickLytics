#!/bin/bash

# CricStatz - Dark GUI Runner
# All text visible on dark background

echo "========================================"
echo "CricStatz - IPL Manager (Dark Theme)"
echo "========================================"
echo ""
echo "Compiling..."

cd "$(dirname "$0")"
javac Main.java Player.java Team.java Match.java FileManager.java CricStatzDarkGUI.java 2>&1 | grep -v "Note:"

if [ $? -eq 0 ] || [ $? -eq 1 ]; then
    echo "✓ Ready!"
    echo ""
    echo "Starting GUI..."
    java CricStatzDarkGUI
else
    echo "❌ Compilation failed"
    exit 1
fi
