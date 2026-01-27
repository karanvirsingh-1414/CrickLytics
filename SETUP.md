# CricStatz GUI - Complete Setup Guide

## Quick Start

### Mac / Linux Users
```bash
cd /Users/karanvirsingh/Desktop/projects/CrickLytics2
./run-gui.sh
```

### Windows Users
```
Double-click: run-gui.bat
```

---

## Detailed Setup

### Step 1: Install Java (if not installed)

#### Mac
```bash
brew install openjdk
```

#### Linux
```bash
sudo apt-get install openjdk-17-jdk
```

#### Windows
Download from: https://adoptium.net/

Verify installation:
```bash
java -version
javac -version
```

---

### Step 2: Install JavaFX

#### Mac
```bash
# Option 1: Using Homebrew (Easiest)
brew install openjfx

# Option 2: Manual download
# Visit https://gluonhq.com/products/javafx/
# Download and extract to a directory
```

#### Linux
```bash
# Ubuntu/Debian
sudo apt-get install openjfx

# Or download from: https://gluonhq.com/products/javafx/
```

#### Windows
1. Download from: https://gluonhq.com/products/javafx/
2. Extract to a folder (e.g., `C:\javafx-sdk-22.0.1`)
3. Remember the path!

---

### Step 3: Set Environment Variables

#### Mac/Linux
Add to `~/.zshrc` or `~/.bash_profile`:
```bash
export JAVAFX_HOME="/usr/local/Cellar/openjfx/22.0.1/libexec"
```

Then reload:
```bash
source ~/.zshrc
```

#### Windows
1. Open "Environment Variables" (System Properties → Advanced)
2. Click "New" under User variables
3. Variable name: `JAVAFX_HOME`
4. Variable value: `C:\javafx-sdk-22.0.1` (your JavaFX path)
5. Click OK and restart terminal

---

### Step 4: Verify JavaFX Installation

```bash
echo $JAVAFX_HOME
ls $JAVAFX_HOME/lib
```

Should show files like:
- `javafx.base.jar`
- `javafx.controls.jar`
- `javafx.fxml.jar`
- etc.

---

### Step 5: Run the Project

#### Option A: Using the launcher script (Mac/Linux)
```bash
cd /Users/karanvirsingh/Desktop/projects/CrickLytics2
./run-gui.sh
```

#### Option B: Manual compilation and run
```bash
cd /Users/karanvirsingh/Desktop/projects/CrickLytics2

# Compile
javac --module-path $JAVAFX_HOME/lib --add-modules javafx.controls,javafx.fxml *.java

# Run
java --module-path $JAVAFX_HOME/lib --add-modules javafx.controls,javafx.fxml CricStatzGUI
```

#### Option C: Windows (manual)
```cmd
cd C:\path\to\CrickLytics2

REM Compile
javac --module-path "%JAVAFX_HOME%" --add-modules javafx.controls,javafx.fxml *.java

REM Run
java --module-path "%JAVAFX_HOME%" --add-modules javafx.controls,javafx.fxml CricStatzGUI
```

---

## GUI Features Overview

### 🏠 Main Menu
- Admin Login
- User Dashboard
- Exit

### 👨‍💼 Admin Dashboard (Password: `admin123`)
- **Simulate Match** - Create new match results
- **Add Team** - Add 11-player team
- **View Teams** - See all teams and players
- **Delete Team** - Remove a team
- **View Points Table** - Leaderboard
- **Match History** - All past matches

### 👥 User Dashboard
- **Teams** - View all teams
- **Points Table** - Ranking table
- **Match History** - Previous matches
- **Statistics**
  - Player Stats - Search player performance
  - Orange Cap - Top 5 batsmen
  - Purple Cap - Top 5 bowlers
  - Highest Team Total - Best team score

---

## Troubleshooting

### JavaFX not found
```bash
# Check if installed
brew list openjfx

# Reinstall
brew reinstall openjfx

# Check path
echo $JAVAFX_HOME
```

### "Module not found" error
Ensure `--module-path` and `--add-modules` flags are included in compile and run commands.

### Compilation errors
```bash
# Clean up .class files
rm -f *.class

# Recompile with full path
javac --module-path "$JAVAFX_HOME/lib" --add-modules javafx.controls,javafx.fxml *.java
```

### GUI doesn't open
1. Check Java version: `java -version` (should be 11+)
2. Try with explicit module path
3. Check if JavaFX path is correct

### Data files missing
- If `teams.ser` or `matches.ser` don't exist, they will be created automatically
- First run starts with empty database

---

## File Structure

```
CrickLytics2/
├── CricStatzGUI.java          ← Start here (GUI main file)
├── Main.java                  ← Old terminal version
├── Player.java                ← Player class
├── Team.java                  ← Team class
├── Match.java                 ← Match class
├── FileManager.java           ← Data storage
├── run-gui.sh                 ← Mac/Linux launcher
├── run-gui.bat                ← Windows launcher
├── SETUP.md                   ← This file
├── README_GUI.md              ← Features guide
├── teams.ser                  ← Team data (auto-created)
└── matches.ser                ← Match history (auto-created)
```

---

## Admin Password
```
admin123
```

---

## Using Terminal Version (Original)

If you prefer the terminal version:
```bash
cd /Users/karanvirsingh/Desktop/projects/CrickLytics2
javac *.java
java Main
```

---

## Tips

1. **First Time Setup**: Create a few teams before simulating matches
2. **Data Persistence**: All data is saved automatically
3. **Custom Styling**: Edit `-fx-background-color`, `-fx-text-fill` in CricStatzGUI.java
4. **Multiple Teams**: You can create unlimited teams
5. **Player Tracking**: Stats are updated for every simulated match

---

## FAQ

**Q: Can I modify admin password?**
A: Yes, in CricStatzGUI.java, change `"admin123"` to your password in `showAdminLogin()` method

**Q: How to backup data?**
A: Copy `teams.ser` and `matches.ser` files

**Q: Can I run both versions?**
A: Yes! GUI (CricStatzGUI.java) and Terminal (Main.java) are separate

**Q: How to reset all data?**
A: Delete `teams.ser` and `matches.ser` files

---

Happy cricket analytics! 🏏📊
