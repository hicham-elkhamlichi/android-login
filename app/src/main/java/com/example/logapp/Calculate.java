package com.example.logapp;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Calculate extends AppCompatActivity {


    // Start 89
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_calculate);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        EditText first_num = findViewById(R.id.calculate_first_num);
        //first_num.setText("The code");
        EditText second_num = findViewById(R.id.calculate_second_num);
        TextView tv_result = findViewById(R.id.calculate_tv_result);
        Button btn_sum = findViewById(R.id.calculate_btn_sum);

        btn_sum.setOnClickListener(new View.OnClickListener() {   // chof ajmi OnClickListener hada interface kayn f View class
            @Override
            public void onClick(View v) {
                String num1 = first_num.getText().toString();
                String num2 = second_num.getText().toString();

                int number1 = Integer.parseInt(num1);
                int number2 = Integer.parseInt(num2);

                int result = number1 + number2;
                tv_result.setText("The Result is : " + result);
            }
        });
    }
}