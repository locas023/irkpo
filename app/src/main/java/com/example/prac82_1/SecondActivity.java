package com.example.prac82_1;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import java.util.Locale;

public class SecondActivity extends AppCompatActivity {

    private double v0;
    private int pointsCount;

    private final double G = -9.81;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        v0 = getIntent().getDoubleExtra("V0", 0.0);
        pointsCount = getIntent().getIntExtra("POINTS", 0);

        EditText etInterval = findViewById(R.id.etTimeInterval);
        Button btnCalc = findViewById(R.id.btnCalculate);
        TextView tvResult = findViewById(R.id.tvResult);

        btnCalc.setOnClickListener(v -> {
            String intervalStr = etInterval.getText().toString();

            if (intervalStr.isEmpty()) {
                Toast.makeText(this, "Введите интервал времени", Toast.LENGTH_SHORT).show();
                return;
            }

            double dt = Double.parseDouble(intervalStr);
            calculateAndDisplay(dt, tvResult);
        });
    }

    private void calculateAndDisplay(double dt, TextView textView) {
        StringBuilder sb = new StringBuilder();

        sb.append(String.format(Locale.getDefault(), "V0: %.2f м/с, Точек: %d\n\n", v0, pointsCount));

        for (int i = 0; i < pointsCount; i++) {
            double currentTime = i * dt;

            double currentV = v0 + (G * currentTime);

            String status;
            if (Math.abs(currentV) < 0.01) {
                status = "высшая точка (0)";
            } else if (currentV > 0) {
                status = "вверх";
            } else {
                status = "вниз";
            }

            sb.append(String.format(Locale.getDefault(),
                    "t=%.2fс: V=%.2f м/с (%s)\n",
                    currentTime, currentV, status));
        }

        textView.setText(sb.toString());
    }
}