package com.example.foodvista.adapters;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;
import com.example.foodvista.R;
import com.example.foodvista.database.FoodDBHelper;
import com.example.foodvista.models.Food;
import java.util.List;

public class FoodAdapter extends RecyclerView.Adapter<FoodAdapter.ViewHolder> {

    private List<Food> foodList;
    private Context context;
    private boolean isApiFood;
    private FoodDBHelper dbHelper;

    public FoodAdapter(List<Food> foodList, Context context, boolean isApiFood) {
        this.foodList = foodList;
        this.context = context;
        this.isApiFood = isApiFood;
        if (!isApiFood) {
            this.dbHelper = new FoodDBHelper(context);
        }
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;
        if (isApiFood) {
            view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_food_grid, parent, false);
        } else {
            view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_food_list, parent, false);
        }
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Food food = foodList.get(position);
        
        holder.foodName.setText(food.getFoodName());
        holder.calories.setText(food.getCalories() + " kcal");
        holder.type.setText(food.getType());
        holder.description.setText(food.getDescription());
        
        int colorRes = getColorForType(food.getType());
        holder.type.setBackgroundResource(colorRes);
        
        if (isApiFood) {
            holder.itemView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    showFoodDetails(food);
                }
            });
        } else {
            holder.deleteButton.setVisibility(View.VISIBLE);
            holder.deleteButton.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    showDeleteConfirmation(food.getId(), position);
                }
            });
        }
        
        setFoodIcon(holder.foodIcon, food.getType());
    }

    @Override
    public int getItemCount() {
        return foodList.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        CardView cardView;
        ImageView foodIcon;
        TextView foodName;
        TextView calories;
        TextView type;
        TextView description;
        Button deleteButton;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            cardView = itemView.findViewById(R.id.cardView);
            foodIcon = itemView.findViewById(R.id.foodIcon);
            foodName = itemView.findViewById(R.id.foodName);
            calories = itemView.findViewById(R.id.calories);
            type = itemView.findViewById(R.id.type);
            description = itemView.findViewById(R.id.description);
            deleteButton = itemView.findViewById(R.id.deleteButton);
        }
    }

    private int getColorForType(String foodType) {
        switch (foodType.toLowerCase()) {
            case "breakfast":
                return R.drawable.bg_type_breakfast;
            case "lunch":
                return R.drawable.bg_type_lunch;
            case "dinner":
                return R.drawable.bg_type_dinner;
            case "snack":
                return R.drawable.bg_type_snacks;
            case "dessert":
                return R.drawable.bg_type_dessert;
            case "beverage":
                return R.drawable.bg_type_beverages;
            case "fruit":
                return R.drawable.bg_type_fruit;
            case "vegetable":
                return R.drawable.bg_type_vegetable;
            case "protein":
                return R.drawable.bg_type_protein;
            case "carbohydrate":
                return R.drawable.bg_type_crab;
            default:
                return R.drawable.bg_type_default;
        }
    }

    private void setFoodIcon(ImageView imageView, String foodType) {
        int iconRes;
        switch (foodType.toLowerCase()) {
            case "breakfast":
                iconRes = R.drawable.ic_breakfast;
                break;
            case "lunch":
                iconRes = R.drawable.ic_lunch;
                break;
            case "dinner":
                iconRes = R.drawable.ic_dinner;
                break;
            case "snack":
                iconRes = R.drawable.ic_snacks;
                break;
            case "dessert":
                iconRes = R.drawable.ic_dessert;
                break;
            case "beverage":
                iconRes = R.drawable.ic_beverages;
                break;
            case "fruit":
                iconRes = R.drawable.ic_fruit;
                break;
            case "vegetable":
                iconRes = R.drawable.ic_vegetable;
                break;
            case "protein":
                iconRes = R.drawable.ic_protein;
                break;
            case "carbohydrate":
                iconRes = R.drawable.ic_crab;
                break;
            default:
                iconRes = R.drawable.ic_default;
        }
        imageView.setImageResource(iconRes);
    }

    private void showFoodDetails(Food food) {
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setTitle(food.getFoodName());
        
        String message = "Calories: " + food.getCalories() + " kcal\n" +
                        "Type: " + food.getType() + "\n\n" +
                        "Description:\n" + food.getDescription();
        
        builder.setMessage(message);
        builder.setPositiveButton("OK", null);
        
        if (food.getCalories() == 0) {
            builder.setTitle("Food Fact");
        }
        
        builder.show();
    }

    private void showDeleteConfirmation(int foodId, int position) {
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setTitle("Delete Food");
        builder.setMessage("Are you sure you want to delete this food item?");
        
        builder.setPositiveButton("Delete", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                boolean deleted = dbHelper.deleteFood(foodId);
                if (deleted) {
                    foodList.remove(position);
                    notifyItemRemoved(position);
                    notifyItemRangeChanged(position, foodList.size());
                    Toast.makeText(context, "Food deleted successfully", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(context, "Failed to delete food", Toast.LENGTH_SHORT).show();
                }
            }
        });
        
        builder.setNegativeButton("Cancel", null);
        builder.show();
    }
}