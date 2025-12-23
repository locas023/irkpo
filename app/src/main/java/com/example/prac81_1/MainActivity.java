package com.example.prac81_1;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText etA, etB;
    private Button btnSolve;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);


        etA = findViewById(R.id.et_a);
        etB = findViewById(R.id.et_b);
        btnSolve = findViewById(R.id.btn_solve);

        btnSolve.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String strA = etA.getText().toString();
                String strB = etB.getText().toString();


                if (strA.isEmpty() || strB.isEmpty()) {
                    Toast.makeText(MainActivity.this, "Пожалуйста, заполните оба поля", Toast.LENGTH_SHORT).show();
                    return;
                }


                try {
                    double a = Double.parseDouble(strA);
                    double b = Double.parseDouble(strB);


                    Intent intent = new Intent(MainActivity.this, ResultActivity.class);

                    intent.putExtra("key_a", a);
                    intent.putExtra("key_b", b);
                    startActivity(intent);

                } catch (NumberFormatException e) {
                    Toast.makeText(MainActivity.this, "Введите корректные числа", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}