package com.example.medibuddy;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.ArrayList;

public class BootReceiver extends BroadcastReceiver {
    @Override
    public void onReceive(Context context, Intent intent) {
        if (Intent.ACTION_BOOT_COMPLETED.equals(intent.getAction())) {
            SharedPreferences preferences =
                    context.getSharedPreferences("UserData", Context.MODE_PRIVATE);
            String userEmail = preferences.getString("user_email", null);

            if (userEmail != null) {
                SharedPreferences medPrefs = context.getSharedPreferences(
                        "MedicinesData_" + userEmail, Context.MODE_PRIVATE);
                Gson gson = new Gson();
                String json = medPrefs.getString("medicine_list", null);
                Type type = new TypeToken<ArrayList<Medicine>>(){}.getType();
                ArrayList<Medicine> medicines = gson.fromJson(json, type);

                if (medicines != null) {
                    for (Medicine medicine : medicines) {
                        new AlarmScheduler(context).scheduleMedicineReminder(medicine);
                    }
                }
            }
        }
    }
}