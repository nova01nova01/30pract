package com.example.a30prac;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.OnBackPressedCallback;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;

import com.google.android.material.bottomnavigation.BottomNavigationView;

/**
 * Назначение: Главный экран с боковым меню и нижней навигацией
 * Дата создания: 26-11-2026
 * Автор: участник №1
 */
public class LandingActivity extends BaseActivity { // <--- ВОТ ЗДЕСЬ ИЗМЕНЕНИЕ

    private DrawerLayout drawerLayout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_landing);

        drawerLayout = findViewById(R.id.drawerLayout);
        ImageView ivHamburger = findViewById(R.id.ivHamburger);
        ImageView ivCloseMenu = findViewById(R.id.ivCloseMenu);
        BottomNavigationView bottomNav = findViewById(R.id.bottomNav);

        // Находим новые кнопки в меню
        TextView tvPrivacyPolicy = findViewById(R.id.tvPrivacyPolicy);
        TextView tvTermsOfUse = findViewById(R.id.tvTermsOfUse);

        // Открываем меню при клике на гамбургер
        ivHamburger.setOnClickListener(v -> drawerLayout.openDrawer(GravityCompat.START));

        // Закрываем меню при клике на крестик
        ivCloseMenu.setOnClickListener(v -> drawerLayout.closeDrawer(GravityCompat.START));

        // Клик по Политике конфиденциальности (открывает PDF)
        tvPrivacyPolicy.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_VIEW);
            Uri uri = Uri.parse("android.resource://" + getPackageName() + "/" + R.raw.privacy_policy);
            intent.setDataAndType(uri, "application/pdf");
            intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
            intent.addFlags(Intent.FLAG_ACTIVITY_NO_HISTORY);
            try {
                startActivity(intent);
            } catch (ActivityNotFoundException e) {
                Toast.makeText(this, "Установите приложение для просмотра PDF", Toast.LENGTH_SHORT).show();
            }
        });

        // Клик по Пользовательскому соглашению (пока просто Toast)
        tvTermsOfUse.setOnClickListener(v -> {
            Toast.makeText(this, "Здесь будет пользовательское соглашение", Toast.LENGTH_SHORT).show();
        });

        // Обработка нажатий на нижнюю панель
        bottomNav.setOnItemSelectedListener(item -> {
            int itemId = item.getItemId();
            if (itemId == R.id.nav_add) {
                startActivity(new Intent(LandingActivity.this, ScheduleGameActivity.class));
                return true;
            } else if (itemId == R.id.nav_home) {
                return true;
            } else if (itemId == R.id.nav_profile) {
                return true;
            }
            return false;
        });

        // НОВЫЙ СПОСОБ ОБРАБОТКИ КНОПКИ "НАЗАД" (вместо старого onBackPressed)
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                if (drawerLayout.isDrawerOpen(GravityCompat.START)) {
                    drawerLayout.closeDrawer(GravityCompat.START); // Если меню открыто - закрываем его
                } else {
                    finish(); // Иначе закрываем приложение
                }
            }
        });
    }
}