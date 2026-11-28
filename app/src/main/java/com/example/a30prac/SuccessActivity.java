package com.example.a30prac;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

/**
 * Назначение: Экран успешного создания игры
 * Дата создания: 26-11-2026
 * Автор: участник №1
 */
public class SuccessActivity extends BaseActivity { // <--- ЗАМЕНИЛИ НА BaseActivity
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_success);

        Button btnBack = findViewById(R.id.btnBackToLanding);
        btnBack.setOnClickListener(v -> {
            Intent intent = new Intent(SuccessActivity.this, LandingActivity.class);
            // Очищаем стек, чтобы при возврате на главную, кнопка "Назад" закрывала приложение, а не вела на экран успеха
            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(intent);
            finish();
        });
    }
}