package com.example.foodvista.api;

import com.example.foodvista.models.Food;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class FoodApiSimulator {

    private List<Food> foodItems;
    private List<Food> foodFacts;
    private Random random;

    public FoodApiSimulator() {
        random = new Random();
        initializeFoodItems();
        initializeFoodFacts();
    }

    private void initializeFoodItems() {
        foodItems = new ArrayList<>();
        
        String[] foodNames = {"Apple", "Banana", "Chicken Breast", "Salmon", "Brown Rice", 
                              "Avocado", "Broccoli", "Eggs", "Almonds", "Greek Yogurt", 
                              "Spinach", "Sweet Potato", "Oatmeal", "Quinoa", "Blueberries"};
        
        int[] calories = {95, 105, 165, 206, 216, 322, 55, 78, 164, 59, 23, 112, 158, 222, 84};
        
        String[] types = {"Fruit", "Fruit", "Protein", "Protein", "Carbohydrate", 
                         "Fruit", "Vegetable", "Protein", "Nut", "Dairy", 
                         "Vegetable", "Vegetable", "Breakfast", "Carbohydrate", "Fruit"};
        
        String[] descriptions = {
            "Rich in fiber and vitamin C",
            "Great source of potassium",
            "Lean protein source",
            "Rich in omega-3 fatty acids",
            "Whole grain with fiber",
            "Healthy fats and fiber",
            "Vitamin C and iron rich",
            "Complete protein source",
            "Healthy fats and protein",
            "High protein dairy product",
            "Iron and calcium rich",
            "Vitamin A and fiber",
            "Heart healthy breakfast",
            "Complete protein grain",
            "Antioxidant rich berries"
        };

        for (int i = 0; i < foodNames.length; i++) {
            Food food = new Food(foodNames[i], calories[i], types[i], descriptions[i]);
            foodItems.add(food);
        }
    }

    private void initializeFoodFacts() {
        foodFacts = new ArrayList<>();
        
        String[] facts = {
            "Honey never spoils. Archaeologists have found pots of honey in ancient Egyptian tombs that are over 3,000 years old and still perfectly good to eat.",
            "Bananas are berries, but strawberries aren't.",
            "Apples float in water because they are 25% air.",
            "Almonds are members of the peach family.",
            "Chocolate was once used as currency by the Aztecs.",
            "Carrots were originally purple, not orange.",
            "Peanuts are not nuts; they are legumes.",
            "Hawaiian pizza was invented in Canada.",
            "The fear of cooking is known as mageirocophobia.",
            "Pound cake got its name from its original recipe, which called for a pound each of flour, butter, eggs, and sugar.",
            "Avocados are fruits, and they're technically berries.",
            "Ketchup was once sold as medicine.",
            "Cranberries can bounce like rubber balls when they're ripe.",
            "Pineapples take about two years to grow.",
            "The world's most expensive pizza costs $12,000 and is topped with edible gold."
        };
        
        String[] factSources = {"Food History", "Botany Facts", "Food Science", "Agriculture", 
                               "History", "Agriculture", "Botany", "Food History", "Psychology", 
                               "Cooking History", "Botany", "Medical History", "Agriculture", 
                               "Agriculture", "World Records"};
        
        for (int i = 0; i < facts.length; i++) {
            Food fact = new Food("Fact #" + (i + 1), 0, factSources[i], facts[i]);
            foodFacts.add(fact);
        }
    }

    public List<Food> getFoodItems() {
        return new ArrayList<>(foodItems);
    }

    public List<Food> getFoodFacts() {
        List<Food> randomFacts = new ArrayList<>();
        int count = 5;
        
        for (int i = 0; i < count; i++) {
            int index = random.nextInt(foodFacts.size());
            randomFacts.add(foodFacts.get(index));
        }
        
        return randomFacts;
    }

    public String getFoodItemsJson() {
        JSONArray jsonArray = new JSONArray();
        
        try {
            for (Food food : foodItems) {
                JSONObject jsonObject = new JSONObject();
                jsonObject.put("foodName", food.getFoodName());
                jsonObject.put("calories", food.getCalories());
                jsonObject.put("type", food.getType());
                jsonObject.put("description", food.getDescription());
                jsonArray.put(jsonObject);
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        
        return jsonArray.toString();
    }

    public String getRandomFoodFactJson() {
        int index = random.nextInt(foodFacts.size());
        Food fact = foodFacts.get(index);
        
        try {
            JSONObject jsonObject = new JSONObject();
            jsonObject.put("title", fact.getFoodName());
            jsonObject.put("category", fact.getType());
            jsonObject.put("fact", fact.getDescription());
            return jsonObject.toString();
        } catch (JSONException e) {
            e.printStackTrace();
        }
        
        return "{}";
    }

    public Food getRandomFoodItem() {
        int index = random.nextInt(foodItems.size());
        return foodItems.get(index);
    }
}