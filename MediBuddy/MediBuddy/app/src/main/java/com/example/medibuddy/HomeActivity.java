package com.example.medibuddy;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.ArrayList;

public class HomeActivity extends AppCompatActivity {
    private ListView medicineListView;
    private ArrayList<Medicine> medicineList;
    private MedicineAdapter adapter;
    private String userEmail;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        medicineListView = findViewById(R.id.medicineListView);
        Button addMedicineButton = findViewById(R.id.addMedicineButton);
        Button logoutButton = findViewById(R.id.logoutButton);
        Button nutritionButton = findViewById(R.id.nutritionButton);
        nutritionButton.setOnClickListener(v -> {
            startActivity(new Intent(HomeActivity.this, NutritionActivity.class));
        });

        // Initialize medicine list
        medicineList = new ArrayList<>();

        // Get user email
        SharedPreferences preferences = getSharedPreferences("UserData", MODE_PRIVATE);
        userEmail = preferences.getString("user_email", null);

        if (userEmail == null) {
            startActivity(new Intent(this, LoginActivity.class));
            finish();
            return;
        }

        // Initialize adapter with all required parameters
        adapter = new MedicineAdapter(this, medicineList, userEmail);
        medicineListView.setAdapter(adapter);

        addMedicineButton.setOnClickListener(v ->
                startActivity(new Intent(this, AddMedicineActivity.class)));

        logoutButton.setOnClickListener(v -> {
            preferences.edit().clear().apply();
            startActivity(new Intent(this, LoginActivity.class));
            finish();
        });
    }
    @Override
    protected void onResume() {
        super.onResume();

        // Refresh user email in case it changed
        SharedPreferences preferences = getSharedPreferences("UserData", MODE_PRIVATE);
        userEmail = preferences.getString("user_email", null);

        if (userEmail == null) {
            startActivity(new Intent(this, LoginActivity.class));
            finish();
            return;
        }

        loadMedicines();
    }

    private void loadMedicines() {
        SharedPreferences medPrefs = getSharedPreferences(
                "MedicinesData_" + userEmail, MODE_PRIVATE);
        String json = medPrefs.getString("medicine_list", "[]");

        Log.d("MediBuddy", "Loading medicines: " + json);

        try {
            Type type = new TypeToken<ArrayList<Medicine>>(){}.getType();
            ArrayList<Medicine> loadedMedicines = new Gson().fromJson(json, type);

            if (loadedMedicines != null) {
                medicineList.clear();
                medicineList.addAll(loadedMedicines);
                adapter.notifyDataSetChanged();

                if (medicineList.isEmpty()) {
                    Toast.makeText(this, "No medicines found", Toast.LENGTH_SHORT).show();
                } else {
                    Log.d("MediBuddy", "Loaded " + medicineList.size() + " medicines");
                }
            }
        } catch (Exception e) {
            Log.e("MediBuddy", "Error loading medicines", e);
            Toast.makeText(this, "Error loading medicines", Toast.LENGTH_SHORT).show();
        }
    }

}