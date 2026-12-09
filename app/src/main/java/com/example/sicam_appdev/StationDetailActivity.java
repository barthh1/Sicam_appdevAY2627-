package com.example.sicam_androiday2627;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import com.example.sicam_androiday2627.databinding.ActivityStationDetailBinding;



import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.sicam_androiday2627.databinding.ActivityStationDetailBinding;

public class StationDetailActivity extends AppCompatActivity {

    public static final String EXTRA_STATION_ID = "extra_station_id";
    public static final String EXTRA_STATION_CODE = "extra_station_code";
    public static final String EXTRA_LAB_ROOM = "extra_lab_room";
    public static final String EXTRA_STATUS = "extra_status";
    public static final String EXTRA_ISSUE_NOTE = "extra_issue_note";

    private static final String LEGACY_EXTRA_STATUS = "status";
    private static final String LEGACY_EXTRA_ISSUE_NOTE = "issue_note";

    private ActivityStationDetailBinding binding;
    private String stationId = "";
    private String stationCode = "PC-01";
    private String labRoom = "CompLab 1";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityStationDetailBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        String[] statuses = {"Ready", "Needs Check", "Issue Logged"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this, android.R.layout.simple_spinner_dropdown_item, statuses);
        binding.spStatus.setAdapter(adapter);

        Intent incoming = getIntent();
        String currentStatus = "Ready";
        String currentNote = "";

        if (incoming != null) {
            if (incoming.hasExtra(EXTRA_STATION_ID)) {
                String idVal = incoming.getStringExtra(EXTRA_STATION_ID);
                if (idVal != null) {
                    stationId = idVal;
                }
            }
            if (incoming.hasExtra(EXTRA_STATION_CODE)) {
                String codeVal = incoming.getStringExtra(EXTRA_STATION_CODE);
                if (codeVal != null && !codeVal.trim().isEmpty()) {
                    stationCode = codeVal;
                }
            }
            if (incoming.hasExtra(EXTRA_LAB_ROOM)) {
                String roomVal = incoming.getStringExtra(EXTRA_LAB_ROOM);
                if (roomVal != null && !roomVal.trim().isEmpty()) {
                    labRoom = roomVal;
                }
            }
            if (incoming.hasExtra(EXTRA_STATUS)) {
                String statusVal = incoming.getStringExtra(EXTRA_STATUS);
                if (statusVal != null) {
                    currentStatus = statusVal;
                }
            } else if (incoming.hasExtra(LEGACY_EXTRA_STATUS)) {
                String legacyStatus = incoming.getStringExtra(LEGACY_EXTRA_STATUS);
                if (legacyStatus != null) {
                    currentStatus = legacyStatus;
                }
            }

            if (incoming.hasExtra(EXTRA_ISSUE_NOTE)) {
                String noteVal = incoming.getStringExtra(EXTRA_ISSUE_NOTE);
                if (noteVal != null) {
                    currentNote = noteVal;
                }
            } else if (incoming.hasExtra(LEGACY_EXTRA_ISSUE_NOTE)) {
                String legacyNote = incoming.getStringExtra(LEGACY_EXTRA_ISSUE_NOTE);
                if (legacyNote != null) {
                    currentNote = legacyNote;
                }
            }
        }

        binding.tvDetailTitle.setText("Inspect: " + stationCode + " (" + labRoom + ")");
        binding.etIssueNote.setText(currentNote);

        for (int i = 0; i < statuses.length; i++) {
            if (statuses[i].equalsIgnoreCase(currentStatus)) {
                binding.spStatus.setSelection(i);
                break;
            }
        }

        binding.btnSaveInspection.setOnClickListener(v -> {
            String updatedStatus = binding.spStatus.getSelectedItem().toString();
            String updatedNote = binding.etIssueNote.getText().toString().trim();

            if ("Issue Logged".equals(updatedStatus) && updatedNote.isEmpty()) {
                Toast.makeText(this, "Enter an issue note before saving.", Toast.LENGTH_SHORT).show();
                return;
            }

            String finalNote = updatedNote.isEmpty() ? "No issues reported" : updatedNote;

            Intent resultIntent = new Intent();
            resultIntent.putExtra(EXTRA_STATION_ID, stationId);
            resultIntent.putExtra(EXTRA_STATION_CODE, stationCode);
            resultIntent.putExtra(EXTRA_LAB_ROOM, labRoom);
            resultIntent.putExtra(EXTRA_STATUS, updatedStatus);
            resultIntent.putExtra(EXTRA_ISSUE_NOTE, finalNote);
            resultIntent.putExtra(LEGACY_EXTRA_STATUS, updatedStatus);
            resultIntent.putExtra(LEGACY_EXTRA_ISSUE_NOTE, finalNote);

            setResult(RESULT_OK, resultIntent);
            finish();
        });
    }
} extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityStationDetailBinding binding =
                ActivityStationDetailBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        String[] statuses = {"Ready", "Needs Check", "Issue Logged"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this, android.R.layout.simple_spinner_dropdown_item, statuses);
        binding.spStatus.setAdapter(adapter);

        String code = getIntent().getStringExtra(MainActivity.EXTRA_STATION_CODE);
        String status = getIntent().getStringExtra(MainActivity.EXTRA_STATUS);
        String note = getIntent().getStringExtra(MainActivity.EXTRA_ISSUE_NOTE);

        binding.tvDetailTitle.setText("Inspect Station: " + (code != null ? code : "PC-01"));
        if (note != null) {
            binding.etIssueNote.setText(note);
        }
        for (int i = 0; i < statuses.length; i++) {
            if (statuses[i].equals(status)) {
                binding.spStatus.setSelection(i);
                break;
            }
        }

        binding.btnSaveInspection.setOnClickListener(v -> {
            String updatedNote = binding.etIssueNote.getText().toString().trim();
            String selectedStatus = binding.spStatus.getSelectedItem().toString();
            if ("Issue Logged".equals(selectedStatus) && updatedNote.isEmpty()) {
                Toast.makeText(this, "Enter an issue note before saving.", Toast.LENGTH_SHORT).show();
                return;
            }
            Intent reply = new Intent();
            reply.putExtra(MainActivity.EXTRA_STATUS, selectedStatus);
            reply.putExtra(MainActivity.EXTRA_ISSUE_NOTE, updatedNote.isEmpty() ? "No issues reported" : updatedNote);
            setResult(RESULT_OK, reply);
            finish();
        });
    }
}