package com.example.prac81_4;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText etFirstMember, etDifference, etCount;
    private Button btnCalculate;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etFirstMember = findViewById(R.id.etFirstMember);
        etDifference = findViewById(R.id.etDifference);
        etCount = findViewById(R.id.etCount);
        btnCalculate = findViewById(R.id.btnCalculate);

        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String strA1 = etFirstMember.getText().toString();
                String strD = etDifference.getText().toString();
                String strN = etCount.getText().toString();

                if (strA1.isEmpty() || strD.isEmpty() || strN.isEmpty()) {
                    Toast.makeText(MainActivity.this, "Заполните все поля", Toast.LENGTH_SHORT).show();
                    return;
                }

                double a1 = Double.parseDouble(strA1);
                double d = Double.parseDouble(strD);
                int n = Integer.parseInt(strN);

                Intent intent = new Intent(MainActivity.this, ResultActivity.class);

                intent.putExtra("KEY_A1", a1);
                intent.putExtra("KEY_D", d);
                intent.putExtra("KEY_N", n);

                startActivity(intent);
            }
        });
    }
}