package com.example.foodvista.models;

public class Food {
    private int id;
    private String foodName;
    private int calories;
    private String type;
    private String description;

    public Food() {
    }

    public Food(int id, String foodName, int calories, String type, String description) {
        this.id = id;
        this.foodName = foodName;
        this.calories = calories;
        this.type = type;
        this.description = description;
    }

    public Food(String foodName, int calories, String type, String description) {
        this.foodName = foodName;
        this.calories = calories;
        this.type = type;
        this.description = description;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getFoodName() {
        return foodName;
    }

    public void setFoodName(String foodName) {
        this.foodName = foodName;
    }

    public int getCalories() {
        return calories;
    }

    public void setCalories(int calories) {
        this.calories = calories;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}