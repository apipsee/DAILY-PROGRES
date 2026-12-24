# DAPIP - Daily Progress Tracker

A minimal, modern Android app to track daily tasks and monitor your progress. Built with Kotlin and Jetpack Compose.

## Features

✨ **Task Management**
- Create, complete, and delete tasks
- Track time logged vs. target minutes per task
- Today's progress circle visualization

🎨 **Modern UI**
- Purple-themed design with dark/light mode toggle
- Liquid glass aesthetic with rounded cards
- Minimalist, clean interface

⚡ **Performance**
- Lightweight & responsive
- Local SQLite storage
- No network required

## Tech Stack

- **Language:** Kotlin
- **UI:** Jetpack Compose
- **Database:** Room (SQLite)
- **Target:** Android 12+ (API 34+), Min API 24
- **Build:** Gradle

## Installation

### Manual APK Install

1. Download `dapip.apk` from [Releases](https://github.com/apipsee/DAILY-PROGRES/releases/tag/v1.0.0)
2. Transfer to your Android phone
3. Open file manager, tap APK to install
4. Grant permissions, launch app

### From Source

```bash
git clone https://github.com/apipsee/DAILY-PROGRES.git
cd daily-progres-dev
./gradlew assembleDebug
```

APK: `app/build/outputs/apk/debug/app-debug.apk`

## Usage

### Add a Task
Tap the **+** button (FAB) → Enter task name & target time (minutes) → Tap "Add"

### Complete a Task
Check the checkbox next to a task to mark it complete

### Delete a Task
Tap the trash icon on any task

### Toggle Theme
Tap the sun/moon icon in the header (top-right)

## Project Structure

```
app/src/main/
├── kotlin/com/apipsee/dailyprogress/
│   ├── data/              # Task model, Room DAO, Database
│   ├── ui/
│   │   ├── screens/       # HomeScreen composable
│   │   ├── TaskViewModel  # State & logic
│   │   └── theme/         # Colors, typography
│   └── MainActivity.kt    # Entry point
└── res/
    ├── mipmap/            # App icon (all scales)
    └── AndroidManifest.xml
```

## Color Palette

- **Primary:** `#B19CD9` (Purple)
- **Dark:** `#7B4397` (Purple Dark)
- **Background:** `#0F0F0F` (Dark) / `#FAFAFA` (Light)
- **Surface:** `#1A1A1A` (Dark) / `#FFFFFF` (Light)

## Version

**v1.0.0** — Initial release  
Theme toggle, modern UI, task CRUD with daily progress tracking

## License

MIT License — See LICENSE file

---

Built with ❤️ by [apipsee](https://github.com/apipsee)
