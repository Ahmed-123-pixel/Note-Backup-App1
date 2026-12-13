package com.example.myapplication;
import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.NonNull;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import androidx.work.ListenableWorker;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class BackupWorke extends Worker {

    public BackupWorke(
            @NonNull Context context,
            @NonNull WorkerParameters params) {
        super(context, params);
    }

    @NonNull
    @Override
    public ListenableWorker.Result doWork() {

        SharedPreferences preferences =
                getApplicationContext().getSharedPreferences(
                        "NotesPrefs",
                        Context.MODE_PRIVATE
                );

        SharedPreferences backupPrefs =
                getApplicationContext().getSharedPreferences(
                        "backup_prefs",
                        Context.MODE_PRIVATE
                );

        try {

            // Read saved notes
            String notes = preferences.getString(
                    "notes",
                    "No notes available"
            );

            // Write notes into backup file
            try (FileOutputStream fos =
                         getApplicationContext().openFileOutput(
                                 "backup_notes.txt",
                                 Context.MODE_PRIVATE
                         )) {

                fos.write(notes.getBytes(StandardCharsets.UTF_8));
            }

            // Get current date and time
            String date = new SimpleDateFormat(
                    "dd-MM-yyyy HH:mm:ss",
                    Locale.getDefault()
            ).format(new Date());

            // Read previous backup history
            String oldHistory = backupPrefs.getString(
                    "backup_history",
                    ""
            );

            // Add new successful backup record
            String newHistory =
                    "Backup Successful - " + date +
                            "\n\n" + oldHistory;

            // Save backup status and history
            backupPrefs.edit()
                    .putString("backup_status", "Successful")
                    .putString("last_backup", date)
                    .putString("backup_history", newHistory)
                    .apply();

            // Backup completed successfully
            return ListenableWorker.Result.success();

        } catch (IOException e) {

            e.printStackTrace();

            // Record failed backup attempt
            String date = new SimpleDateFormat(
                    "dd-MM-yyyy HH:mm:ss",
                    Locale.getDefault()
            ).format(new Date());

            String oldHistory = backupPrefs.getString(
                    "backup_history",
                    ""
            );

            String newHistory =
                    "Backup Failed - " + date +
                            "\n\n" + oldHistory;

            backupPrefs.edit()
                    .putString("backup_status", "Retrying")
                    .putString("backup_history", newHistory)
                    .apply();

            // Ask WorkManager to retry
            return ListenableWorker.Result.retry();
        }
    }
}





