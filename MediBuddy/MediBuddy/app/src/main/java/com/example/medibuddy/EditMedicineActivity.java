package com.example.medibuddy;

import android.app.TimePickerDialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TimePicker;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Calendar;

public class EditMedicineActivity extends AppCompatActivity {
    private EditText medicineNameInput, dosageInput;
    private Spinner diseaseSpinner;
    private Button saveButton, timeButton;
    private int selectedHour, selectedMinute;
    private int medicinePosition;
    private ArrayList<Medicine> medicineList;
    private String userEmail;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_medicine);

        // Initialize views
        medicineNameInput = findViewById(R.id.medicineNameInput);
        dosageInput = findViewById(R.id.dosageInput);
        diseaseSpinner = findViewById(R.id.diseaseSpinner);
        saveButton = findViewById(R.id.saveButton);
        timeButton = findViewById(R.id.timeButton);

        // Get user email
        SharedPreferences preferences = getSharedPreferences("UserData", MODE_PRIVATE);
        userEmail = preferences.getString("user_email", null);

        // Get medicine position
        medicinePosition = getIntent().getIntExtra("medicine_position", -1);
        if (medicinePosition == -1) {
            finish();
            return;
        }

        // Load medicine data
        loadMedicineData();

        // Setup disease spinner
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(this,
                R.array.disease_array, android.R.layout.simple_spinner_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        diseaseSpinner.setAdapter(adapter);

        timeButton.setOnClickListener(v -> showTimePicker());
        saveButton.setOnClickListener(v -> saveMedicine());
    }

    private void loadMedicineData() {
        SharedPreferences sharedPref = getSharedPreferences("MedicinesData_" + userEmail, MODE_PRIVATE);
        Gson gson = new Gson();
        String json = sharedPref.getString("medicine_list", null);
        Type type = new TypeToken<ArrayList<Medicine>>(){}.getType();
        medicineList = gson.fromJson(json, type);

        if (medicineList != null && medicinePosition < medicineList.size()) {
            Medicine medicine = medicineList.get(medicinePosition);
            medicineNameInput.setText(medicine.getName());
            dosageInput.setText(medicine.getDosage());
            selectedHour = medicine.getHour();
            selectedMinute = medicine.getMinute();
            timeButton.setText(String.format("%02d:%02d", selectedHour, selectedMinute));

            // Set spinner selection
            ArrayAdapter adapter = (ArrayAdapter) diseaseSpinner.getAdapter();
            int position = adapter.getPosition(medicine.getDisease());
            diseaseSpinner.setSelection(position);
        }
    }

    private void showTimePicker() {
        TimePickerDialog timePickerDialog = new TimePickerDialog(this,
                (view, hourOfDay, minute) -> {
                    selectedHour = hourOfDay;
                    selectedMinute = minute;
                    timeButton.setText(String.format("%02d:%02d", hourOfDay, minute));
                }, selectedHour, selectedMinute, true);
        timePickerDialog.show();
    }

    private void saveMedicine() {
        String name = medicineNameInput.getText().toString().trim();
        String dosage = dosageInput.getText().toString().trim();
        String disease = diseaseSpinner.getSelectedItem().toString();

        if (name.isEmpty() || dosage.isEmpty()) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        // Cancel old alarm
        Medicine oldMedicine = medicineList.get(medicinePosition);
        new AlarmScheduler(this).cancelMedicineReminder(oldMedicine);

        // Update medicine
        Medicine updatedMedicine = new Medicine(name, dosage, selectedHour, selectedMinute, disease);
        medicineList.set(medicinePosition, updatedMedicine);

        // Save changes
        SharedPreferences sharedPref = getSharedPreferences("MedicinesData_" + userEmail, MODE_PRIVATE);
        SharedPreferences.Editor editor = sharedPref.edit();
        Gson gson = new Gson();
        editor.putString("medicine_list", gson.toJson(medicineList));
        editor.apply();

        // Schedule new alarm
        new AlarmScheduler(this).scheduleMedicineReminder(updatedMedicine);

        Toast.makeText(this, "Medicine updated", Toast.LENGTH_SHORT).show();
        finish();
    }
}