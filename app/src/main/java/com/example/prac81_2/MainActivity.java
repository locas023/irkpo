package com.example.prac81_2;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText etRubAmount, etUsdRate, etEurRate;
    private Button btnConvert;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etRubAmount = findViewById(R.id.etRubAmount);
        etUsdRate = findViewById(R.id.etUsdRate);
        etEurRate = findViewById(R.id.etEurRate);
        btnConvert = findViewById(R.id.btnConvert);

        btnConvert.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String rubStr = etRubAmount.getText().toString();
                String usdStr = etUsdRate.getText().toString();
                String eurStr = etEurRate.getText().toString();

                if (rubStr.isEmpty() || usdStr.isEmpty() || eurStr.isEmpty()) {
                    Toast.makeText(MainActivity.this, "Заполните все поля", Toast.LENGTH_SHORT).show();
                    return;
                }

                double rubAmount = Double.parseDouble(rubStr);
                double usdRate = Double.parseDouble(usdStr);
                double eurRate = Double.parseDouble(eurStr);

                Intent intent = new Intent(MainActivity.this, SecondActivity.class);

                intent.putExtra("RUB_AMOUNT", rubAmount);
                intent.putExtra("USD_RATE", usdRate);
                intent.putExtra("EUR_RATE", eurRate);

                startActivity(intent);
            }
        });
    }
}