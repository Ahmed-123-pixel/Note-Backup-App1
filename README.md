# Notes Backup App

## Introduction
Notes Backup App is an Android application developed using Java and Android Studio. It allows users to write and save notes and create backups using Android WorkManager.

The application is designed to help users protect their notes and manage backup activities easily.

## Features

- **Write Notes:** Users can write and save their personal notes.
- **Automatic Saving:** Notes are automatically saved using SharedPreferences.
- **Manual Backup:** Users can start a backup whenever they want.
- **Daily Backup:** Users can schedule recurring backups using WorkManager.
- **Backup Dashboard:** Users can view their current backup status.
- **Last Backup Information:** Displays the date and time of the last backup.
- **Backup History:** Displays previous backup activity.
- **Refresh History:** Users can refresh the backup information.

## Technologies Used

- Java
- Android Studio
- XML
- Android SDK
- WorkManager
- SharedPreferences

## Project Structure

```text
NotesBackupApp/
│
├── app/
│   └── src/main/
│       ├── java/com/example/myapplication/
│       │   ├── MainActivity.java
│       │   ├── FirstFragment.java
│       │   ├── SecondFragment.java
│       │   └── BackupWorker.java
│       │
│       └── res/
│           ├── layout/
│           │   ├── activity_main.xml
│           │   ├── fragment_first.xml
│           │   └── fragment_second.xml
│           │
│           └── navigation/
│               └── nav_graph.xml
│
└── README.md
```

## How to Run the Project

1. Clone or download this repository.
2. Open the project in Android Studio.
3. Allow Gradle synchronization to finish.
4. Connect an Android emulator or physical device.
5. Click the Run button.
6. Start writing notes and use the backup features.

## Backup Process

The application uses Android WorkManager to perform background backup operations.

- Manual backups are scheduled using OneTimeWorkRequest.
- Daily backups are scheduled using PeriodicWorkRequest.
- Backup information is stored using SharedPreferences.
- Notes are backed up into the app's internal storage.

## Future Improvements

- Cloud backup integration.
- Restore notes from backup.
- Export notes to external storage.
- Password protection.
- Improved backup history management.

## Developer
Developed as an Android application project using Java and Android Studio.

