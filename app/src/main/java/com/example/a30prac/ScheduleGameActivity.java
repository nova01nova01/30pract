package com.example.a30prac;

import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import java.util.Calendar;

/**
 * Назначение: Экран создания игры (ScheduleGame)
 * Дата создания: 26-11-2026
 * Автор: участник №1
 */
public class ScheduleGameActivity extends BaseActivity { // <--- ЗАМЕНИЛИ НА BaseActivity

    private TextView tvSelectedDate, tvSelectedTime;
    private String chosenDate = "", chosenTime = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_schedule_game);

        Button btnSelectDate = findViewById(R.id.btnSelectDate);
        Button btnSelectTime = findViewById(R.id.btnSelectTime);
        Button btnPublish = findViewById(R.id.btnPublish);
        tvSelectedDate = findViewById(R.id.tvSelectedDate);
        tvSelectedTime = findViewById(R.id.tvSelectedTime);

        // Получаем текущую дату для календаря
        Calendar calendar = Calendar.getInstance();

        // Обработка выбора ДАТЫ
        btnSelectDate.setOnClickListener(v -> {
            int year = calendar.get(Calendar.YEAR);
            int month = calendar.get(Calendar.MONTH);
            int day = calendar.get(Calendar.DAY_OF_MONTH);

            DatePickerDialog datePicker = new DatePickerDialog(this, (view, y, m, d) -> {
                chosenDate = String.format("%02d.%02d.%d", d, m + 1, y);
                tvSelectedDate.setText(chosenDate);
                tvSelectedDate.setTextColor(getResources().getColor(android.R.color.black)); // Возвращаем черный цвет
            }, year, month, day);
            datePicker.show();
        });

        // Обработка выбора ВРЕМЕНИ
        btnSelectTime.setOnClickListener(v -> {
            int hour = calendar.get(Calendar.HOUR_OF_DAY);
            int minute = calendar.get(Calendar.MINUTE);

            TimePickerDialog timePicker = new TimePickerDialog(this, (view, h, min) -> {
                chosenTime = String.format("%02d:%02d", h, min);
                tvSelectedTime.setText(chosenTime);
                tvSelectedTime.setTextColor(getResources().getColor(android.R.color.black)); // Возвращаем черный цвет
            }, hour, minute, true);
            timePicker.show();
        });

        // Обработка кнопки Publish
        btnPublish.setOnClickListener(v -> {
            if (chosenDate.isEmpty() || chosenTime.isEmpty()) {
                if (chosenDate.isEmpty()) {
                    tvSelectedDate.setText("Выберите дату!");
                    tvSelectedDate.setTextColor(getResources().getColor(android.R.color.holo_red_dark));
                }
                if (chosenTime.isEmpty()) {
                    tvSelectedTime.setText("Выберите время!");
                    tvSelectedTime.setTextColor(getResources().getColor(android.R.color.holo_red_dark));
                }
            } else {
                startActivity(new Intent(ScheduleGameActivity.this, SuccessActivity.class));
                finish();
            }
        });
    }
}