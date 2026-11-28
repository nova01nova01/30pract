package com.example.a30prac;

import android.content.SharedPreferences;
import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

/**
 * Назначение: Базовый класс для всех экранов. Автоматически сохраняет имя текущего экрана.
 * Дата создания: 26-11-2026
 * Автор: участник №1
 */
public class BaseActivity extends AppCompatActivity {
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // При открытии любого экрана сохраняем его имя в память телефона (SharedPreferences)
        SharedPreferences prefs = getSharedPreferences("AppPrefs", MODE_PRIVATE);
        prefs.edit().putString("last_screen", this.getClass().getSimpleName()).apply();
    }
}