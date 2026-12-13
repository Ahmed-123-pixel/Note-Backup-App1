
package com.example.myapplication;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.Navigation;
import androidx.work.ExistingPeriodicWorkPolicy;
import androidx.work.OneTimeWorkRequest;
import androidx.work.PeriodicWorkRequest;
import androidx.work.WorkManager;

import java.util.concurrent.TimeUnit;

public class FirstFragment extends Fragment {

    private EditText etNotes;
    private Button btnBackup, btnDaily, btnHistory;
    private TextView tvStatus;
    private SharedPreferences preferences;

    @Nullable
    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater,
            ViewGroup container,
            Bundle savedInstanceState) {

        View view = inflater.inflate(
                R.layout.fragment_first,
                container,
                false
        );

        etNotes = view.findViewById(R.id.etNotes);
        btnBackup = view.findViewById(R.id.btnBackup);
        btnDaily = view.findViewById(R.id.btnDaily);
        tvStatus = view.findViewById(R.id.tvStatus);
        btnHistory = view.findViewById(R.id.btnHistory);

        preferences = requireActivity().getSharedPreferences(
                "NotesPrefs", Context.MODE_PRIVATE
        );

        String savedNotes = preferences.getString("notes", "");
        etNotes.setText(savedNotes);

        // Automatically save notes
        etNotes.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(
                    CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(
                    CharSequence s, int start, int before, int count) {

                preferences.edit()
                        .putString("notes", s.toString())
                        .apply();
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        });

        // Manual backup
        btnBackup.setOnClickListener(v -> {

            OneTimeWorkRequest backupRequest =
                    new OneTimeWorkRequest.Builder(BackupWorke.class)
                            .build();

            WorkManager.getInstance(requireContext())
                    .enqueue(backupRequest);

            tvStatus.setText("Backup Status: Backup requested");

            Toast.makeText(
                    requireContext(),
                    "Backup started",
                    Toast.LENGTH_SHORT
            ).show();
        });

        // Daily backup
        btnDaily.setOnClickListener(v -> {

            PeriodicWorkRequest dailyRequest =
                    new PeriodicWorkRequest.Builder(
                            BackupWorke.class,
                            24,
                            TimeUnit.HOURS
                    ).build();

            WorkManager.getInstance(requireContext())
                    .enqueueUniquePeriodicWork(
                            "DailyBackup",
                            ExistingPeriodicWorkPolicy.KEEP,
                            dailyRequest
                    );

            tvStatus.setText("Backup Status: Daily backup enabled");

            Toast.makeText(
                    requireContext(),
                    "Daily backup enabled",
                    Toast.LENGTH_SHORT
            ).show();
        });

        // Open Backup Dashboard
        btnHistory.setOnClickListener(v -> {
            Navigation.findNavController(v)
                    .navigate(R.id.action_FirstFragment_to_SecondFragment);
        });

        return view;
    }
}

