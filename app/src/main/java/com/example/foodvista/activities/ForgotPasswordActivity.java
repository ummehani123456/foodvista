package com.example.foodvista.activities;

import android.content.Intent;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.foodvista.R;
import com.example.foodvista.utils.FirebaseAuthHelper;

public class ForgotPasswordActivity extends AppCompatActivity {

    private EditText emailInput;
    private Button resetButton;
    private TextView backToLogin;
    private boolean isResetSent = false;
    private FirebaseAuthHelper authHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_forgot_password);

        authHelper = new FirebaseAuthHelper(this);

        emailInput = findViewById(R.id.emailInput);
        resetButton = findViewById(R.id.resetButton);
        backToLogin = findViewById(R.id.backToLogin);

        resetButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String email = emailInput.getText().toString().trim();

                if (email.isEmpty()) {
                    Toast.makeText(ForgotPasswordActivity.this, "Please enter your email", Toast.LENGTH_SHORT).show();
                    return;
                }

                if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                    Toast.makeText(ForgotPasswordActivity.this, "Invalid email format", Toast.LENGTH_SHORT).show();
                    return;
                }

                if (!isResetSent) {
                    resetButton.setEnabled(false);
                    resetButton.setText("SENDING...");

                    // Use Firebase Authentication
                    authHelper.sendPasswordResetEmail(email);

                    new CountDownTimer(2000, 1000) {
                        @Override
                        public void onTick(long millisUntilFinished) {
                        }

                        @Override
                        public void onFinish() {
                            resetButton.setEnabled(true);
                            resetButton.setText("RESEND LINK");
                            resetButton.setBackgroundResource(R.drawable.button_reset_disabled);
                            isResetSent = true;

                            Toast.makeText(ForgotPasswordActivity.this,
                                    "Reset link sent to " + email,
                                    Toast.LENGTH_LONG).show();

                            new CountDownTimer(30000, 1000) {
                                @Override
                                public void onTick(long millisUntilFinished) {
                                    resetButton.setText("RESEND (" + (millisUntilFinished / 1000) + "s)");
                                }

                                @Override
                                public void onFinish() {
                                    resetButton.setBackgroundResource(R.drawable.button_reset);
                                    resetButton.setText("SEND RESET LINK");
                                    isResetSent = false;
                                }
                            }.start();
                        }
                    }.start();
                }
            }
        });

        backToLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(ForgotPasswordActivity.this, LoginActivity.class);
                startActivity(intent);
                finish();
            }
        });
    }
}