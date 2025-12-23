package com.example.prac81_3;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        EditText etA = findViewById(R.id.etA);
        EditText etB = findViewById(R.id.etB);
        EditText etC = findViewById(R.id.etC);
        Button btnSolve = findViewById(R.id.btnSolve);

        btnSolve.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String sA = etA.getText().toString();
                String sB = etB.getText().toString();
                String sC = etC.getText().toString();

                if (!sA.isEmpty() && !sB.isEmpty() && !sC.isEmpty()) {
                    double a = Double.parseDouble(sA);
                    double b = Double.parseDouble(sB);
                    double c = Double.parseDouble(sC);

                    Intent intent = new Intent(MainActivity.this, ResultActivity.class);

                    intent.putExtra("key_a", a);
                    intent.putExtra("key_b", b);
                    intent.putExtra("key_c", c);

                    startActivity(intent);
                }
            }
        });
    }
}