package com.example.a30prac;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;

import androidx.appcompat.app.AppCompatActivity;

/**
 * Назначение: стартовый экран (Splash), проверяет первый запуск и делает переадресацию
 * Дата создания: 26-11-2026
 * Автор: участник №1
 */
public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Задержка 1.5 секунды (1500 мс), чтобы пользователь увидел сплэш
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() {
            @Override
            public void run() {
                checkFirstLaunch();
            }
        }, 1500);
    }

    private void checkFirstLaunch() {
        SharedPreferences prefs = getSharedPreferences("AppPrefs", MODE_PRIVATE);
        boolean isOnboardingDone = prefs.getBoolean("onboarding_done", false);

        Intent intent;
        if (isOnboardingDone) {
            intent = new Intent(MainActivity.this, LoginActivity.class);
        } else {
            intent = new Intent(MainActivity.this, OnboardingActivity.class);
        }
        startActivity(intent);
        finish(); // Закрываем MainActivity, чтобы при нажатии "Назад" приложение закрывалось
    }
}