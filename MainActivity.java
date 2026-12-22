package com.example.sincalculator;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText editAngle;
    private RadioGroup radioGroup;
    private RadioButton radioDegrees, radioRadians;
    private Button btnCalculate;
    private TextView textError;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editAngle = findViewById(R.id.editAngle);
        radioGroup = findViewById(R.id.radioGroup);
        radioDegrees = findViewById(R.id.radioDegrees);
        radioRadians = findViewById(R.id.radioRadians);
        btnCalculate = findViewById(R.id.btnCalculate);
        textError = findViewById(R.id.textError);

        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateSin();
            }
        });
    }

    private void calculateSin() {
        String input = editAngle.getText().toString().trim();

        // Проверка на пустой ввод
        if (input.isEmpty()) {
            textError.setText("Ошибка: введите значение угла!");
            return;
        }

        double angle;
        try {
            angle = Double.parseDouble(input);
        } catch (NumberFormatException e) {
            textError.setText("Ошибка: некорректный ввод данных!");
            return;
        }

        // Проверка: если введено 0 — sin(0) = 0, это допустимо,
        // но покажем информационное сообщение
        if (angle == 0) {
            Toast.makeText(this, "sin(0) = 0", Toast.LENGTH_SHORT).show();
        }

        // Определяем единицы измерения
        boolean isDegrees = radioDegrees.isChecked();

        double result;
        if (isDegrees) {
            result = Math.sin(Math.toRadians(angle));
        } else {
            result = Math.sin(angle);
        }

        // Формируем строку результата
        String angleStr = angle + (isDegrees ? "°" : " рад");
        String resultStr = String.format("%.6f", result);

        // Переход на вторую Activity
        Intent intent = new Intent(MainActivity.this, ResultActivity.class);
        intent.putExtra("angle", angleStr);
        intent.putExtra("result", resultStr);
        startActivity(intent);
    }
}