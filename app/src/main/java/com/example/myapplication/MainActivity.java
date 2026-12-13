package com.example.myapplication;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.content.SharedPreferences;
import androidx.appcompat.app.AppCompatActivity;
import androidx.work.WorkManager;
import androidx.work.OneTimeWorkRequest;
import androidx.work.PeriodicWorkRequest;
import androidx.work.ExistingPeriodicWorkPolicy;
import androidx.work.ExistingWorkPolicy;
import androidx.work.WorkInfo;

import java.util.concurrent.TimeUnit;

public class MainActivity extends AppCompatActivity {

    EditText etNotes;
    Button btnBackup, btnDaily;
    TextView tvStatus;

    WorkManager workManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize views
        etNotes = findViewById(R.id.etNotes);
        btnBackup = findViewById(R.id.btnBackup);
        btnDaily = findViewById(R.id.btnDaily);
        tvStatus = findViewById(R.id.tvStatus);

        workManager = WorkManager.getInstance(this);

        // Load previously saved notes
        SharedPreferences preferences =
                getSharedPreferences(
                        "NotesPrefs",
                        MODE_PRIVATE
                );

        etNotes.setText(
                preferences.getString("notes", "")
        );

        // Observe manual backup status
        observeBackupStatus();

        // Back up now button
        btnBackup.setOnClickListener(v -> {

            // Save notes
            preferences.edit()
                    .putString(
                            "notes",
                            etNotes.getText().toString()
                    )
                    .apply();

            // Create one-time work request
            OneTimeWorkRequest backupRequest =
                    new OneTimeWorkRequest.Builder(
                            BackupWorke.class
                    ).build();

            // Enqueue work
            workManager.enqueueUniqueWork(
                    "ManualBackup",
                    ExistingWorkPolicy.REPLACE,
                    backupRequest
            );

            tvStatus.setText("Backup Status: Enqueued");

        });

        // Daily backup button
        btnDaily.setOnClickListener(v -> {

            // Save latest notes
            preferences.edit()
                    .putString(
                            "notes",
                            etNotes.getText().toString()
                    )
                    .apply();

            scheduleDailyBackup();

        });

        // Automatically schedule daily backup
        scheduleDailyBackup();
    }

    // Observe WorkManager status
    private void observeBackupStatus() {

        workManager
                .getWorkInfosForUniqueWorkLiveData(
                        "ManualBackup"
                )
                .observe(this, workInfos -> {

                    if (workInfos != null &&
                            !workInfos.isEmpty()) {

                        WorkInfo workInfo =
                                workInfos.get(0);

                        String state =
                                workInfo.getState().name();

                        tvStatus.setText(
                                "Backup Status: " + state
                        );
                    }
                });
    }

    // Schedule daily backup
    private void scheduleDailyBackup() {

        PeriodicWorkRequest dailyRequest =
                new PeriodicWorkRequest.Builder(
                        BackupWorke.class,
                        24,
                        TimeUnit.HOURS
                ).build();

        workManager.enqueueUniquePeriodicWork(
                "DailyBackup",
                ExistingPeriodicWorkPolicy.KEEP,
                dailyRequest
        );

        tvStatus.setText(
                "Daily Backup Scheduled Successfully"
        );
    }
}
