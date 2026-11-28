package com.example.a30prac;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.Button;
import android.widget.Toast;

import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

import java.util.regex.Pattern;

/**
 * Назначение: Экран регистрации с валидацией email и паролем
 * Дата создания: 26-11-2026
 * Автор: участник №1
 */
public class RegisterActivity extends BaseActivity { // <--- ЗАМЕНИЛИ НА BaseActivity

    // Объявляем переменные для наших элементов на экране
    private TextInputLayout tilEmail;
    private TextInputEditText etEmail;
    private Button btnRegister;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        // Находим элементы по их ID (тем, что мы задали в XML через @+id/...)
        tilEmail = findViewById(R.id.tilEmail);
        etEmail = findViewById(R.id.etEmail);
        btnRegister = findViewById(R.id.btnRegister);

        // TextWatcher — это "слушатель", который срабатывает каждый раз, когда пользователь меняет текст в поле.
        // Мы используем его, чтобы убирать красную ошибку, как только пользователь начал исправлять email.
        etEmail.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                tilEmail.setError(null); // Убираем ошибку при вводе
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });

        btnRegister.setOnClickListener(v -> {
            String email = etEmail.getText().toString().trim(); // Получаем текст и убираем пробелы по краям

            // ВЫЗЫВАЕМ НАШУ ФУНКЦИЮ ПРОВЕРКИ EMAIL
            if (!isValidEmail(email)) {
                // Если email не прошел проверку, показываем ошибку прямо под полем (красным текстом)
                tilEmail.setError("Email должен быть в формате name@domen.ru (только строчные буквы и цифры)");
            } else {
                // Если всё хорошо — показываем всплывающее сообщение (Toast) и возвращаемся на экран логина
                Toast.makeText(this, "Успешная регистрация!", Toast.LENGTH_SHORT).show();
                finish(); // Закрываем экран регистрации
            }
        });
    }

    /**
     * Проверяет email на соответствие строгому паттерну из задания.
     * Имя и домен только из маленьких букв и цифр.
     * @param email строка для проверки
     * @return true, если email валиден
     */
    private boolean isValidEmail(String email) {
        // Это регулярное выражение (Regex).
        // ^[a-z0-9]+ — начало строки, одна или более маленьких букв или цифр
        // @ — символ собаки
        // [a-z0-9]+ — снова буквы/цифры (домен)
        // \\.ru$ — точка и .ru в самом конце строки
        String emailRegex = "^[a-z0-9]+@[a-z0-9]+\\.ru$";
        Pattern pattern = Pattern.compile(emailRegex);
        return pattern.matcher(email).matches();
    }
}