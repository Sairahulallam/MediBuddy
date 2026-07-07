package com.example.medibuddy;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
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

public class AddMedicineActivity extends AppCompatActivity {
    private EditText nameInput, dosageInput;
    private Spinner diseaseSpinner;
    private TimePicker timePicker;
    private String userEmail;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_medicine);

        nameInput = findViewById(R.id.medicineNameInput);
        dosageInput = findViewById(R.id.dosageInput);
        diseaseSpinner = findViewById(R.id.diseaseSpinner);
        timePicker = findViewById(R.id.timePicker);
        Button saveButton = findViewById(R.id.saveButton);

        // Setup disease spinner
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(this,
                R.array.disease_array, android.R.layout.simple_spinner_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        diseaseSpinner.setAdapter(adapter);

        // Get user email
        SharedPreferences preferences = getSharedPreferences("UserData", MODE_PRIVATE);
        userEmail = preferences.getString("user_email", null);

        saveButton.setOnClickListener(v -> saveMedicine());
    }

    private void saveMedicine() {
        String name = nameInput.getText().toString().trim();
        String dosage = dosageInput.getText().toString().trim();
        String disease = diseaseSpinner.getSelectedItem().toString();
        int hour = timePicker.getHour();
        int minute = timePicker.getMinute();

        // Validate inputs
        if (name.isEmpty() || dosage.isEmpty()) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        Medicine newMedicine = new Medicine(name, dosage, hour, minute, disease);
        saveMedicineToPrefs(newMedicine);
        Toast.makeText(this, "Medicine saved!", Toast.LENGTH_SHORT).show();
        finish();
    }

    private void saveMedicineToPrefs(Medicine medicine) {
        SharedPreferences medPrefs = getSharedPreferences(
                "MedicinesData_" + userEmail, MODE_PRIVATE);

        String json = medPrefs.getString("medicine_list", "[]");
        Type type = new TypeToken<ArrayList<Medicine>>(){}.getType();
        ArrayList<Medicine> medicines = new Gson().fromJson(json, type);

        if (medicines == null) {
            medicines = new ArrayList<>();
        }

        medicines.add(medicine);

        medPrefs.edit()
                .putString("medicine_list", new Gson().toJson(medicines))
                .apply();
    }
}