package com.example.foodvista.activities;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.foodvista.R;
import com.example.foodvista.database.FoodDBHelper;

public class AddFoodActivity extends AppCompatActivity {

    private EditText foodNameInput;
    private EditText caloriesInput;
    private Spinner foodTypeSpinner;
    private EditText descriptionInput;
    private FoodDBHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_food);

        dbHelper = new FoodDBHelper(this);

        foodNameInput = findViewById(R.id.foodNameInput);
        caloriesInput = findViewById(R.id.caloriesInput);
        foodTypeSpinner = findViewById(R.id.foodTypeSpinner);
        descriptionInput = findViewById(R.id.descriptionInput);
        Button saveButton = findViewById(R.id.saveButton);
        Button cancelButton = findViewById(R.id.cancelButton);

        setupFoodTypeSpinner();

        saveButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                saveFood();
            }
        });

        cancelButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }

    private void setupFoodTypeSpinner() {
        String[] foodTypes = {"Select Type", "Breakfast", "Lunch", "Dinner", "Snack", "Dessert", "Beverage", "Fruit", "Vegetable", "Protein", "Carbohydrate"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, foodTypes);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        foodTypeSpinner.setAdapter(adapter);
    }

    private void saveFood() {
        String foodName = foodNameInput.getText().toString().trim();
        String caloriesStr = caloriesInput.getText().toString().trim();
        String foodType = foodTypeSpinner.getSelectedItem().toString();
        String description = descriptionInput.getText().toString().trim();

        if (foodName.isEmpty()) {
            Toast.makeText(this, "Please enter food name", Toast.LENGTH_SHORT).show();
            return;
        }

        if (caloriesStr.isEmpty()) {
            Toast.makeText(this, "Please enter calories", Toast.LENGTH_SHORT).show();
            return;
        }

        if (foodType.equals("Select Type")) {
            Toast.makeText(this, "Please select food type", Toast.LENGTH_SHORT).show();
            return;
        }

        int calories;
        try {
            calories = Integer.parseInt(caloriesStr);
            if (calories <= 0) {
                Toast.makeText(this, "Calories must be positive", Toast.LENGTH_SHORT).show();
                return;
            }
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Invalid calories value", Toast.LENGTH_SHORT).show();
            return;
        }

        if (description.isEmpty()) {
            description = "No description provided";
        }

        long result = dbHelper.addFood(foodName, calories, foodType, description);
        
        if (result != -1) {
            Toast.makeText(this, "Food added successfully!", Toast.LENGTH_SHORT).show();
            
            Intent resultIntent = new Intent();
            setResult(Activity.RESULT_OK, resultIntent);
            finish();
        } else {
            Toast.makeText(this, "Failed to add food", Toast.LENGTH_SHORT).show();
        }
    }
}