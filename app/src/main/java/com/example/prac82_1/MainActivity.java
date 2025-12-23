package com.example.prac82_1;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        EditText etSpeed = findViewById(R.id.etInitialSpeed);
        EditText etCount = findViewById(R.id.etPointCount);
        Button btnNext = findViewById(R.id.btnNext);

        btnNext.setOnClickListener(v -> {
            String speedStr = etSpeed.getText().toString();
            String countStr = etCount.getText().toString();

            if (speedStr.isEmpty() || countStr.isEmpty()) {
                Toast.makeText(this, "Заполните все поля", Toast.LENGTH_SHORT).show();
                return;
            }

            double v0 = Double.parseDouble(speedStr);
            int points = Integer.parseInt(countStr);

            Intent intent = new Intent(MainActivity.this, SecondActivity.class);
            intent.putExtra("V0", v0);
            intent.putExtra("POINTS", points);
            startActivity(intent);
        });
    }
}