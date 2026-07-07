package com.example.medibuddy;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.List;
import android.widget.Toast;

public class NutritionActivity extends AppCompatActivity {

    private EditText foodNameInput, caloriesInput, proteinInput, carbsInput, fatsInput;
    private Button addButton, calculateButton;
    private TextView resultText;
    private List<NutritionItem> nutritionItems = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_nutrition);

        // Initialize views
        foodNameInput = findViewById(R.id.foodNameInput);
        caloriesInput = findViewById(R.id.caloriesInput);
        proteinInput = findViewById(R.id.proteinInput);
        carbsInput = findViewById(R.id.carbsInput);
        fatsInput = findViewById(R.id.fatsInput);
        addButton = findViewById(R.id.addButton);
        calculateButton = findViewById(R.id.calculateButton);
        resultText = findViewById(R.id.resultText);

        addButton.setOnClickListener(v -> addNutritionItem());
        calculateButton.setOnClickListener(v -> calculateTotals());
    }

    private void addNutritionItem() {
        String foodName = foodNameInput.getText().toString().trim();
        int calories = Integer.parseInt(caloriesInput.getText().toString());
        int protein = Integer.parseInt(proteinInput.getText().toString());
        int carbs = Integer.parseInt(carbsInput.getText().toString());
        int fats = Integer.parseInt(fatsInput.getText().toString());

        nutritionItems.add(new NutritionItem(foodName, calories, protein, carbs, fats));

        // Clear inputs
        foodNameInput.setText("");
        caloriesInput.setText("");
        proteinInput.setText("");
        carbsInput.setText("");
        fatsInput.setText("");

        Toast.makeText(this, foodName + " added!", Toast.LENGTH_SHORT).show();
    }

    private void calculateTotals() {
        int totalCalories = 0, totalProtein = 0, totalCarbs = 0, totalFats = 0;

        for (NutritionItem item : nutritionItems) {
            totalCalories += item.getCalories();
            totalProtein += item.getProtein();
            totalCarbs += item.getCarbs();
            totalFats += item.getFats();
        }

        String result = String.format(
                "Total Nutrition:\nCalories: %d\nProtein: %dg\nCarbs: %dg\nFats: %dg",
                totalCalories, totalProtein, totalCarbs, totalFats
        );

        resultText.setText(result);
    }
}