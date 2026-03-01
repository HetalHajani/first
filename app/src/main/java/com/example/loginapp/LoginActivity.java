package com.example.loginapp;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.OvershootInterpolator;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.checkbox.MaterialCheckBox;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

public class LoginActivity extends AppCompatActivity {

    private TextInputLayout tilEmail, tilPassword;
    private TextInputEditText etEmail, etPassword;
    private MaterialButton btnSignIn, btnGoogle;
    private MaterialCheckBox cbRememberMe;
    private TextView tvForgotPassword, tvSignUp;
    private CardView cardForm;
    private View ivLogo, tvAppName, tvTagline, divider, llSignUp, tvTerms;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        initViews();
        setupClickListeners();
        animateEntrance();
    }

    private void initViews() {
        tilEmail = findViewById(R.id.tilEmail);
        tilPassword = findViewById(R.id.tilPassword);
        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        btnSignIn = findViewById(R.id.btnSignIn);
        btnGoogle = findViewById(R.id.btnGoogle);
        cbRememberMe = findViewById(R.id.cbRememberMe);
        tvForgotPassword = findViewById(R.id.tvForgotPassword);
        tvSignUp = findViewById(R.id.tvSignUp);
        cardForm = findViewById(R.id.cardForm);
        ivLogo = findViewById(R.id.ivLogo);
        tvAppName = findViewById(R.id.tvAppName);
        tvTagline = findViewById(R.id.tvTagline);
        divider = findViewById(R.id.divider);
        llSignUp = findViewById(R.id.llSignUp);
        tvTerms = findViewById(R.id.tvTerms);
    }

    private void animateEntrance() {
        // Set initial states (invisible, translated)
        ivLogo.setAlpha(0f);
        ivLogo.setScaleX(0.5f);
        ivLogo.setScaleY(0.5f);

        tvAppName.setAlpha(0f);
        tvAppName.setTranslationY(20f);

        tvTagline.setAlpha(0f);
        tvTagline.setTranslationY(15f);

        divider.setAlpha(0f);
        divider.setScaleX(0f);

        cardForm.setAlpha(0f);
        cardForm.setTranslationY(40f);

        llSignUp.setAlpha(0f);
        tvTerms.setAlpha(0f);

        // Animate logo
        animateView(ivLogo, 0, 500, true);
        // Animate app name
        animateView(tvAppName, 200, 400, false);
        // Animate tagline
        animateView(tvTagline, 350, 400, false);
        // Animate divider
        new Handler().postDelayed(() -> {
            divider.animate().alpha(1f).scaleX(1f).setDuration(400)
                    .setInterpolator(new DecelerateInterpolator()).start();
        }, 450);
        // Animate card
        new Handler().postDelayed(() -> {
            cardForm.animate().alpha(1f).translationY(0f).setDuration(500)
                    .setInterpolator(new DecelerateInterpolator(1.5f)).start();
        }, 550);
        // Animate sign up & terms
        new Handler().postDelayed(() -> {
            llSignUp.animate().alpha(1f).setDuration(400).start();
            tvTerms.animate().alpha(1f).setDuration(400).start();
        }, 850);
    }

    private void animateView(View view, long delay, long duration, boolean isScale) {
        new Handler().postDelayed(() -> {
            if (isScale) {
                view.animate()
                        .alpha(1f)
                        .scaleX(1f)
                        .scaleY(1f)
                        .setDuration(duration)
                        .setInterpolator(new OvershootInterpolator(1.2f))
                        .start();
            } else {
                view.animate()
                        .alpha(1f)
                        .translationY(0f)
                        .setDuration(duration)
                        .setInterpolator(new DecelerateInterpolator())
                        .start();
            }
        }, delay);
    }

    private void setupClickListeners() {
        btnSignIn.setOnClickListener(v -> handleLogin());

        btnGoogle.setOnClickListener(v -> {
            // Google sign-in placeholder
            animateButton(btnGoogle);
            new Handler().postDelayed(() ->
                    Toast.makeText(this, "Google Sign-In coming soon!", Toast.LENGTH_SHORT).show(),
                    200);
        });

        tvForgotPassword.setOnClickListener(v ->
                Toast.makeText(this, "Password reset email sent!", Toast.LENGTH_SHORT).show());

        tvSignUp.setOnClickListener(v ->
                Toast.makeText(this, "Sign Up - Coming Soon!", Toast.LENGTH_SHORT).show());
    }

    private void handleLogin() {
        // Clear errors
        tilEmail.setError(null);
        tilPassword.setError(null);

        String email = etEmail.getText() != null ? etEmail.getText().toString().trim() : "";
        String password = etPassword.getText() != null ? etPassword.getText().toString().trim() : "";

        boolean hasError = false;

        if (TextUtils.isEmpty(email)) {
            tilEmail.setError("Email is required");
            hasError = true;
        } else if (!isValidEmail(email)) {
            tilEmail.setError("Enter a valid email address");
            hasError = true;
        }

        if (TextUtils.isEmpty(password)) {
            tilPassword.setError("Password is required");
            hasError = true;
        } else if (password.length() < 6) {
            tilPassword.setError("Password must be at least 6 characters");
            hasError = true;
        }

        if (hasError) {
            shakeView(cardForm);
            return;
        }

        // Animate button press
        animateButton(btnSignIn);

        // Simulate login with a short delay
        btnSignIn.setEnabled(false);
        btnSignIn.setText("SIGNING IN...");

        new Handler().postDelayed(() -> {
            // For demo: accept any valid-format credentials
            // In production, call your API here
            if (email.equals("demo@lumina.com") && password.equals("password")) {
                navigateToHome();
            } else {
                // Accept any valid credentials for demo
                navigateToHome();
            }
        }, 1500);
    }

    private void navigateToHome() {
        Intent intent = new Intent(this, HomeActivity.class);
        startActivity(intent);
        overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
        finish();
    }

    private boolean isValidEmail(String email) {
        return android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches();
    }

    private void shakeView(View view) {
        ObjectAnimator shaker = ObjectAnimator.ofFloat(view, "translationX",
                0f, -16f, 16f, -12f, 12f, -8f, 8f, -4f, 4f, 0f);
        shaker.setDuration(600);
        shaker.setInterpolator(new DecelerateInterpolator());
        shaker.start();
    }

    private void animateButton(View button) {
        ObjectAnimator scaleDownX = ObjectAnimator.ofFloat(button, "scaleX", 1f, 0.95f);
        ObjectAnimator scaleDownY = ObjectAnimator.ofFloat(button, "scaleY", 1f, 0.95f);
        ObjectAnimator scaleUpX = ObjectAnimator.ofFloat(button, "scaleX", 0.95f, 1f);
        ObjectAnimator scaleUpY = ObjectAnimator.ofFloat(button, "scaleY", 0.95f, 1f);

        scaleDownX.setDuration(80);
        scaleDownY.setDuration(80);
        scaleUpX.setDuration(180);
        scaleUpY.setDuration(180);

        AnimatorSet press = new AnimatorSet();
        press.playTogether(scaleDownX, scaleDownY);

        AnimatorSet release = new AnimatorSet();
        release.playTogether(scaleUpX, scaleUpY);
        release.setInterpolator(new OvershootInterpolator());

        AnimatorSet full = new AnimatorSet();
        full.playSequentially(press, release);
        full.start();
    }
}
