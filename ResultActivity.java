package com.example.sincalculator;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class ResultActivity extends AppCompatActivity {

    private TextView textInput, textResult;
    private Button btnBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result);

        textInput = findViewById(R.id.textInput);
        textResult = findViewById(R.id.textResult);
        btnBack = findViewById(R.id.btnBack);

        // Получаем данные из Intent
        String angle = getIntent().getStringExtra("angle");
        String result = getIntent().getStringExtra("result");

        textInput.setText("Угол: " + angle);
        textResult.setText("sin = " + result);

        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish(); // Возврат на предыдущую Activity
            }
        });
    }
}