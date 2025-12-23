package com.example.prac81_2;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class SecondActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        TextView tvResultUsd = findViewById(R.id.tvResultUsd);
        TextView tvResultEur = findViewById(R.id.tvResultEur);
        Button btnBack = findViewById(R.id.btnBack);

        Intent intent = getIntent();

        if (intent != null) {
            double rubAmount = intent.getDoubleExtra("RUB_AMOUNT", 0.0);
            double usdRate = intent.getDoubleExtra("USD_RATE", 1.0);
            double eurRate = intent.getDoubleExtra("EUR_RATE", 1.0);

            double resultUsd = 0;
            double resultEur = 0;

            if (usdRate != 0) resultUsd = rubAmount / usdRate;
            if (eurRate != 0) resultEur = rubAmount / eurRate;

            tvResultUsd.setText(String.format("Сумма в долларах: %.2f $", resultUsd));
            tvResultEur.setText(String.format("Сумма в евро: %.2f €", resultEur));
        }

        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }
}