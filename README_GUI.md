# CricStatz - GUI Version

## Overview
CricStatz ab GUI ke saath chalata hai! Abhi terminal ko forget karo, ab beautiful interface hai.

## Features

### Admin Panel
- **Simulate Match** - Naa match create karo aur scores add karo
- **Add Team** - Naya team add karo (11 players ke saath)
- **View Teams** - Sab teams dekho details ke saath
- **Delete Team** - Team delete karo

### User Panel  
- **Teams** - Sab teams dekho
- **Points Table** - Leaderboard dekho (sorted by points, wins, and NRR)
- **Match History** - Pichle sab matches dekho
- **Statistics**:
  - Player Stats - Individual player ka performance dekho
  - Orange Cap - Top 5 Run Scorers
  - Purple Cap - Top 5 Wicket Takers
  - Highest Team Total - Sabse zyada runs

## Installation Steps

### 1. Download JavaFX SDK
Mac par:
```bash
# HomeBrew se install karo
brew install openjfx

# Ya manually download karo se https://gluonhq.com/products/javafx/
```

### 2. Set JAVAFX_HOME (Mac/Linux)
Apne `.zshrc` ya `.bash_profile` mein yeh add karo:
```bash
export JAVAFX_HOME="/usr/local/Cellar/openjfx/22.0.1/libexec"
```

Phir run karo:
```bash
source ~/.zshrc
```

### 3. Compile the Project
```bash
cd /Users/karanvirsingh/Desktop/projects/CrickLytics2

# Sab files compile karo
javac *.java

# Ya agar JavaFX nahi mila to:
javac --module-path $JAVAFX_HOME --add-modules javafx.controls,javafx.fxml *.java
```

### 4. Run the GUI
```bash
# Direct run karo
java --module-path $JAVAFX_HOME --add-modules javafx.controls,javafx.fxml CricStatzGUI

# Ya simple version (agar JAVAFX_HOME set hai)
java CricStatzGUI
```

## Default Admin Password
```
admin123
```

## Project Structure
```
CrickLytics2/
├── Main.java                  # Original terminal version
├── CricStatzGUI.java          # New GUI version (Start yahan se!)
├── Player.java                # Player class
├── Team.java                  # Team class
├── Match.java                 # Match class
├── FileManager.java           # Data persistence
├── matches.ser                # Match history (binary format)
├── teams.ser                  # Team data (binary format)
└── README_GUI.md             # Ye file
```

## How to Use

### For Admin Users
1. Click "Admin Login" button
2. Enter password: `admin123`
3. Use dashboard options:
   - Simulate match
   - Manage teams
   - View match history

### For Regular Users
1. Click "User Dashboard"
2. Browse teams, check leaderboard
3. View match history
4. Check player statistics

## Troubleshooting

### JavaFX not found
```bash
# Check if installed
java -version

# Install again
brew install openjfx

# Verify path
ls $JAVAFX_HOME/lib
```

### Compilation fails
```bash
# Clean and rebuild
rm -f *.class
javac --module-path $JAVAFX_HOME --add-modules javafx.controls,javafx.fxml *.java
```

### GUI doesn't start
- Ensure Java 11+ installed: `java -version`
- Check JavaFX path is correct
- Try running with explicit module path

## Data Storage
- Teams and match data are saved in serialized format
- `teams.ser` - Team information
- `matches.ser` - Match history
- Data persists between sessions

## Future Enhancements
- Live match tracking
- Player comparison charts
- Match predictions
- Database integration (instead of serialization)
- Web-based version

---
Enjoy using CricStatz GUI! 🏏
