package com.example.medibuddy;

public class NutritionItem {
    private String foodName;
    private int calories;
    private int protein;
    private int carbs;
    private int fats;

    public NutritionItem(String foodName, int calories, int protein, int carbs, int fats) {
        this.foodName = foodName;
        this.calories = calories;
        this.protein = protein;
        this.carbs = carbs;
        this.fats = fats;
    }

    // Getters
    public String getFoodName() { return foodName; }
    public int getCalories() { return calories; }
    public int getProtein() { return protein; }
    public int getCarbs() { return carbs; }
    public int getFats() { return fats; }
}