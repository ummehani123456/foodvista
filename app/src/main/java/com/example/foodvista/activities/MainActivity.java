package com.example.foodvista.activities;

import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.foodvista.R;
import com.example.foodvista.adapters.FoodAdapter;
import com.example.foodvista.api.FoodApiSimulator;
import com.example.foodvista.database.FoodDBHelper;
import com.example.foodvista.models.Food;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private RecyclerView myFoodsRecyclerView;
    private RecyclerView apiFoodsRecyclerView;
    private RecyclerView factsRecyclerView;
    private FoodAdapter myFoodsAdapter;
    private FoodAdapter apiFoodsAdapter;
    private FoodAdapter factsAdapter;
    private FoodDBHelper dbHelper;
    private FoodApiSimulator apiSimulator;
    private List<Food> myFoodsList;
    private List<Food> apiFoodsList;
    private List<Food> factsList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        dbHelper = new FoodDBHelper(this);
        apiSimulator = new FoodApiSimulator();

        ImageView profileButton = findViewById(R.id.profileButton);
        FloatingActionButton fabAddFood = findViewById(R.id.fabAddFood);

        myFoodsRecyclerView = findViewById(R.id.myFoodsRecyclerView);
        apiFoodsRecyclerView = findViewById(R.id.apiFoodsRecyclerView);
        factsRecyclerView = findViewById(R.id.factsRecyclerView);

        myFoodsList = new ArrayList<>();
        apiFoodsList = new ArrayList<>();
        factsList = new ArrayList<>();

        setupMyFoodsRecyclerView();
        setupApiFoodsRecyclerView();
        setupFactsRecyclerView();

        loadMyFoods();
        loadApiFoods();
        loadFoodFacts();

        profileButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, ProfileActivity.class);
                startActivity(intent);
            }
        });

        fabAddFood.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, AddFoodActivity.class);
                startActivityForResult(intent, 1);
            }
        });
    }

    private void setupMyFoodsRecyclerView() {
        myFoodsAdapter = new FoodAdapter(myFoodsList, this, false);
        myFoodsRecyclerView.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));
        myFoodsRecyclerView.setAdapter(myFoodsAdapter);
    }

    private void setupApiFoodsRecyclerView() {
        apiFoodsAdapter = new FoodAdapter(apiFoodsList, this, true);
        GridLayoutManager gridLayoutManager = new GridLayoutManager(this, 2);
        apiFoodsRecyclerView.setLayoutManager(gridLayoutManager);
        apiFoodsRecyclerView.setAdapter(apiFoodsAdapter);
    }

    private void setupFactsRecyclerView() {
        factsAdapter = new FoodAdapter(factsList, this, true);
        factsRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        factsRecyclerView.setAdapter(factsAdapter);
    }

    private void loadMyFoods() {
        myFoodsList.clear();
        Cursor cursor = dbHelper.getAllFoods();
        
        if (cursor.moveToFirst()) {
            do {
                int id = cursor.getInt(cursor.getColumnIndex("id"));
                String name = cursor.getString(cursor.getColumnIndex("foodName"));
                int calories = cursor.getInt(cursor.getColumnIndex("calories"));
                String type = cursor.getString(cursor.getColumnIndex("type"));
                String description = cursor.getString(cursor.getColumnIndex("description"));
                
                Food food = new Food(id, name, calories, type, description);
                myFoodsList.add(food);
            } while (cursor.moveToNext());
        }
        cursor.close();
        myFoodsAdapter.notifyDataSetChanged();
    }

    private void loadApiFoods() {
        apiFoodsList.clear();
        apiFoodsList.addAll(apiSimulator.getFoodItems());
        apiFoodsAdapter.notifyDataSetChanged();
    }

    private void loadFoodFacts() {
        factsList.clear();
        factsList.addAll(apiSimulator.getFoodFacts());
        factsAdapter.notifyDataSetChanged();
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 1 && resultCode == RESULT_OK) {
            loadMyFoods();
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadMyFoods();
    }
}