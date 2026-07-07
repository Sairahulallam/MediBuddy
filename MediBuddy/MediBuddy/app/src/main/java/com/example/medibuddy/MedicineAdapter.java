package com.example.medibuddy;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import com.google.gson.Gson;
import java.util.ArrayList;
import android.content.SharedPreferences;
import android.app.AlertDialog;
import android.content.Intent;
public class MedicineAdapter extends ArrayAdapter<Medicine> {
    private Context context;
    private ArrayList<Medicine> medicines;
    private String userEmail;

    public MedicineAdapter(Context context, ArrayList<Medicine> medicines, String userEmail) {
        super(context, R.layout.medicine_list_item, medicines);
        this.context = context;
        this.medicines = medicines;
        this.userEmail = userEmail;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        Medicine medicine = getItem(position);

        if (convertView == null) {
            convertView = LayoutInflater.from(context)
                    .inflate(R.layout.medicine_list_item, parent, false);
        }

        // Initialize views
        TextView nameTv = convertView.findViewById(R.id.nameTextView);
        TextView dosageTv = convertView.findViewById(R.id.dosageTextView);
        TextView timeTv = convertView.findViewById(R.id.timeTextView);
        TextView diseaseTv = convertView.findViewById(R.id.diseaseTextView);
        Button editBtn = convertView.findViewById(R.id.editButton);
        Button deleteBtn = convertView.findViewById(R.id.deleteButton);

        // Set medicine data
        nameTv.setText(medicine.getName());
        dosageTv.setText("Dosage: " + medicine.getDosage());
        timeTv.setText("Time: " + medicine.getTime());
        diseaseTv.setText("For: " + medicine.getDisease());

        // Edit button click
        // In your getView() method, update the edit button click listener:
        editBtn.setOnClickListener(v -> {
            Intent intent = new Intent(context, EditMedicineActivity.class);
            intent.putExtra("medicine_position", position);

            // Add user email to the intent
            intent.putExtra("user_email", userEmail);

            // Add flags to maintain the activity stack
            intent.addFlags(Intent.FLAG_ACTIVITY_REORDER_TO_FRONT);

            context.startActivity(intent);
        });

        // Delete button with confirmation
        deleteBtn.setOnClickListener(v -> showDeleteConfirmation(position));

        return convertView;
    }

    private void showDeleteConfirmation(int position) {
        new AlertDialog.Builder(context)
                .setTitle("Delete Medicine")
                .setMessage("Are you sure you want to delete this medicine?")
                .setPositiveButton("Delete", (dialog, which) -> deleteMedicine(position))
                .setNegativeButton("Cancel", null)
                .show();
    }

    private void deleteMedicine(int position) {
        Medicine medicine = medicines.get(position);

        // Cancel any pending alarms
        new AlarmScheduler(context).cancelMedicineReminder(medicine);

        // Remove from list
        medicines.remove(position);
        notifyDataSetChanged();

        // Save changes
        saveMedicines();

        Toast.makeText(context, medicine.getName() + " deleted", Toast.LENGTH_SHORT).show();
    }

    private void saveMedicines() {
        SharedPreferences sharedPref = context.getSharedPreferences(
                "MedicinesData_" + userEmail, Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = sharedPref.edit();
        Gson gson = new Gson();
        editor.putString("medicine_list", gson.toJson(medicines));
        editor.apply();
    }
}