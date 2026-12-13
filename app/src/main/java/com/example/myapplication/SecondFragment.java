package com.example.myapplication;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class SecondFragment extends Fragment {

    private TextView tvBackupStatus;
    private TextView tvLastBackup;
    private TextView tvBackupHistory;
    private Button btnRefreshHistory;

    private SharedPreferences preferences;

    public SecondFragment() {
        // Required empty public constructor
    }

    @Nullable
    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater,
            @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(
                R.layout.fragment_second,
                container,
                false
        );

        tvBackupStatus = view.findViewById(R.id.tvBackupStatus);
        tvLastBackup = view.findViewById(R.id.tvLastBackup);
        tvBackupHistory = view.findViewById(R.id.tvBackupHistory);
        btnRefreshHistory = view.findViewById(R.id.btnRefreshHistory);

        preferences = requireActivity().getSharedPreferences(
                "backup_prefs",
                android.content.Context.MODE_PRIVATE
        );

        btnRefreshHistory.setOnClickListener(v -> loadBackupHistory());

        loadBackupHistory();

        return view;
    }

    private void loadBackupHistory() {

        String status = preferences.getString(
                "backup_status",
                "Waiting"
        );

        String lastBackup = preferences.getString(
                "last_backup",
                "Not available"
        );

        String history = preferences.getString(
                "backup_history",
                ""
        );

        tvBackupStatus.setText("Status: " + status);

        tvLastBackup.setText("Last Backup: " + lastBackup);

        if (history.isEmpty()) {
            tvBackupHistory.setText(
                    "No backup history available."
            );
        } else {
            tvBackupHistory.setText(history);
        }
    }

    @Override
    public void onResume() {
        super.onResume();
        loadBackupHistory();
    }
}
