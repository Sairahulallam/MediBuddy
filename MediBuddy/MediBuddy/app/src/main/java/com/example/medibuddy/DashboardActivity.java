package com.example.medibuddy;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class DashboardActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        TextView label = findViewById(R.id.textWelcome);
        label.setText("Welcome to MediBuddy!\n\nAvailable Features:\n- Add Medicine\n- View Reminders\n- Edit Profile\n- Logout");
    }
}
