package com.example.foodvista.activities;

import android.content.DialogInterface;
import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import com.example.foodvista.R;
import com.example.foodvista.database.FoodDBHelper;
import com.example.foodvista.utils.FirebaseAuthHelper;
import com.google.firebase.auth.FirebaseUser;

public class ProfileActivity extends AppCompatActivity {

    private TextView totalFoodsCount;
    private TextView totalCaloriesCount;
    private FoodDBHelper dbHelper;
    private FirebaseAuthHelper authHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        dbHelper = new FoodDBHelper(this);
        authHelper = new FirebaseAuthHelper(this);

        TextView userName = findViewById(R.id.userName);
        TextView userEmail = findViewById(R.id.userEmail);
        TextView profileFullName = findViewById(R.id.profileFullName);
        TextView profileEmail = findViewById(R.id.profileEmail);
        TextView joinedDate = findViewById(R.id.joinedDate);
        totalFoodsCount = findViewById(R.id.totalFoodsCount);
        totalCaloriesCount = findViewById(R.id.totalCaloriesCount);
        ImageView editName = findViewById(R.id.editName);
        Button logoutButton = findViewById(R.id.logoutButton);

        // Get current user from Firebase
        FirebaseUser currentUser = authHelper.getCurrentUser();

        if (currentUser != null) {
            String email = currentUser.getEmail();
            String name = authHelper.getCurrentUserName();

            userName.setText(name);
            userEmail.setText(email);
            profileFullName.setText(name);
            profileEmail.setText(email);

            // Set joined date (you can store this in Firebase if needed)
            joinedDate.setText("Member since " + getJoinedDate(currentUser));
        }

        loadStatistics();

        editName.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showEditNameDialog();
            }
        });

        logoutButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showLogoutConfirmation();
            }
        });
    }

    private String getJoinedDate(FirebaseUser user) {
        // For simplicity, using current date
        // In real app, you should store creation timestamp in Firebase
        return "Dec 2024";
    }

    private void loadStatistics() {
        Cursor cursor = dbHelper.getAllFoods();
        int foodCount = cursor.getCount();
        int totalCalories = 0;

        if (cursor.moveToFirst()) {
            do {
                int calories = cursor.getInt(cursor.getColumnIndex("calories"));
                totalCalories += calories;
            } while (cursor.moveToNext());
        }
        cursor.close();

        totalFoodsCount.setText(String.valueOf(foodCount));
        totalCaloriesCount.setText(String.format("%,d", totalCalories));
    }

    private void showEditNameDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Edit Name");

        final View customLayout = getLayoutInflater().inflate(R.layout.dialog_edit_name, null);
        builder.setView(customLayout);

        builder.setPositiveButton("Save", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                TextView nameInput = customLayout.findViewById(R.id.nameInput);
                String newName = nameInput.getText().toString().trim();

                if (!newName.isEmpty()) {
                    TextView userName = findViewById(R.id.userName);
                    TextView profileFullName = findViewById(R.id.profileFullName);

                    userName.setText(newName);
                    profileFullName.setText(newName);

                    Toast.makeText(ProfileActivity.this, "Name updated locally", Toast.LENGTH_SHORT).show();
                    // Note: To update in Firebase, you'd need to update displayName
                }
            }
        });

        builder.setNegativeButton("Cancel", null);
        builder.show();
    }

    private void showLogoutConfirmation() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Logout");
        builder.setMessage("Are you sure you want to logout?");

        builder.setPositiveButton("Yes", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                authHelper.signOut();
                Intent intent = new Intent(ProfileActivity.this, LoginActivity.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                startActivity(intent);
                finish();
                Toast.makeText(ProfileActivity.this, "Logged out successfully", Toast.LENGTH_SHORT).show();
            }
        });

        builder.setNegativeButton("No", null);
        builder.show();
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadStatistics();
    }
}