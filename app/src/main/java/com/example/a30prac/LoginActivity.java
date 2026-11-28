package com.example.a30prac;

import android.app.Dialog;
import android.content.Intent;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.Window;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

/**
 * Назначение: Экран авторизации с обработкой ошибок сети
 * Дата создания: 26-11-2026
 * Автор: участник №1
 */
public class LoginActivity extends BaseActivity { // <--- ЗАМЕНИЛИ НА BaseActivity

    private Dialog errorDialog;
    private CountDownTimer errorTimer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        Button btnLogin = findViewById(R.id.btnLogin);
        TextView tvGoToRegister = findViewById(R.id.tvGoToRegister);

        // Находим поля ввода, чтобы проверить, заполнены ли они
        TextView etLoginEmail = findViewById(R.id.etLoginEmail);
        TextView etLoginPassword = findViewById(R.id.etLoginPassword);

        btnLogin.setOnClickListener(v -> {
            String email = etLoginEmail.getText().toString().trim();
            String password = etLoginPassword.getText().toString().trim();

            // Если поля пустые — имитируем ошибку сети (как требует задание)
            if (email.isEmpty() || password.isEmpty()) {
                showNetworkError("Нет подключения к интернету. Проверьте сеть.");
            } else {
                // Если поля заполнены — пускаем на главный экран
                startActivity(new Intent(LoginActivity.this, LandingActivity.class));
                finish();
            }
        });

        tvGoToRegister.setOnClickListener(v -> {
            Intent intent = new Intent(LoginActivity.this, RegisterActivity.class);
            startActivity(intent);
        });
    }

    /**
     * Показывает всплывающее окно с ошибкой на 5 секунд
     */
    private void showNetworkError(String message) {
        errorDialog = new Dialog(this);
        errorDialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        errorDialog.setContentView(R.layout.dialog_error);

        if (errorDialog.getWindow() != null) {
            errorDialog.getWindow().setBackgroundDrawableResource(android.R.color.transparent);
        }
        errorDialog.setCancelable(false);

        TextView tvError = errorDialog.findViewById(R.id.tvErrorMessage);
        ImageView ivClose = errorDialog.findViewById(R.id.ivCloseError);
        tvError.setText(message);

        ivClose.setOnClickListener(v -> {
            if (errorTimer != null) errorTimer.cancel();
            errorDialog.dismiss();
        });

        errorDialog.show();

        errorTimer = new CountDownTimer(5000, 1000) {
            @Override
            public void onTick(long millisUntilFinished) {}

            @Override
            public void onFinish() {
                if (errorDialog != null && errorDialog.isShowing()) {
                    errorDialog.dismiss();
                }
            }
        }.start();
    }
}