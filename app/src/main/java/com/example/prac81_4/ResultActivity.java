package com.example.prac81_4;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class ResultActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result);

        TextView tvResult = findViewById(R.id.tvResult);

        Intent intent = getIntent();

        if (intent != null) {
            double a1 = intent.getDoubleExtra("KEY_A1", 0);
            double d = intent.getDoubleExtra("KEY_D", 0);
            int n = intent.getIntExtra("KEY_N", 0);

            double sum = (n / 2.0) * (2 * a1 + (n - 1) * d);

            tvResult.setText(String.valueOf(sum));
        }
    }
}