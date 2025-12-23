package com.example.prac81_1;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class ResultActivity extends AppCompatActivity {

    private TextView tvEquation, tvResult;
    private Button btnBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result);

        tvEquation = findViewById(R.id.tv_equation);
        tvResult = findViewById(R.id.tv_result);
        btnBack = findViewById(R.id.btn_back);

        double a = getIntent().getDoubleExtra("key_a", 0);
        double b = getIntent().getDoubleExtra("key_b", 0);

        tvEquation.setText(String.format("Уравнение: %.1fx + %.1f = 0", a, b));

        if (a == 0) {
            if (b == 0) {
                tvResult.setText("Решение: x — любое число (бесконечно много решений)");
            } else {
                tvResult.setText("Решение: Нет решений (противоречие)");
            }
        } else {
            double x = -b / a;
            tvResult.setText(String.format("Ответ: x = %.2f", x));
        }

        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }
}