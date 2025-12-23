package com.example.prac81_3;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class ResultActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result);

        TextView tvResult = findViewById(R.id.tvResult);
        ImageView ivGraph = findViewById(R.id.ivGraph);

        double a = getIntent().getDoubleExtra("key_a", 0);
        double b = getIntent().getDoubleExtra("key_b", 0);
        double c = getIntent().getDoubleExtra("key_c", 0);

        if (a == 0) {
            if (b != 0) {
                double x = -c / b;
                tvResult.setText("Это линейное уравнение (a=0).\nОдин корень: " + x);
                ivGraph.setImageResource(R.drawable.img_one_root);
            } else {
                tvResult.setText(c == 0 ? "Бесконечное множество решений" : "Нет решений");
                ivGraph.setImageResource(R.drawable.img_no_roots);
            }
            return;
        }

        double d = b * b - 4 * a * c;

        if (d > 0) {
            double x1 = (-b + Math.sqrt(d)) / (2 * a);
            double x2 = (-b - Math.sqrt(d)) / (2 * a);

            String resultText = String.format("Дискриминант: %.2f\nДва корня:\nx1 = %.2f\nx2 = %.2f", d, x1, x2);
            tvResult.setText(resultText);

            ivGraph.setImageResource(R.drawable.img_two_roots);

        } else if (d == 0) {
            double x = -b / (2 * a);

            String resultText = String.format("Дискриминант: 0\nОдин корень:\nx = %.2f", x);
            tvResult.setText(resultText);

            ivGraph.setImageResource(R.drawable.img_one_root);

        } else {
            String resultText = String.format("Дискриминант: %.2f\nНет действительных корней", d);
            tvResult.setText(resultText);

            ivGraph.setImageResource(R.drawable.img_no_roots);
        }
    }
}