package com.example.logapp;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Areas extends AppCompatActivity {

    double area = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_areas);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });


        Toast.makeText(getBaseContext(), "Hello To My App", Toast.LENGTH_LONG).show();

        Spinner sp_shapes = findViewById(R.id.area_sp_shapes);
        EditText et_rec_width = findViewById(R.id.areas_et_rectangle_width);
        EditText et_rec_height = findViewById(R.id.areas_et_rectangle_height);
        EditText et_tri_width = findViewById(R.id.areas_et_triangle_width);
        EditText et_tri_height = findViewById(R.id.areas_et_triangle_height);
        EditText et_circle_rad = findViewById(R.id.areas_et_circle_raduis);
        TextView tv_result = findViewById(R.id.areas_tv_result);
        Button btn_cal = findViewById(R.id.btn_calculate);

        //  Circle -> pi * r^2
        //  Rectangle -> w * h
        // Triangle -> 0.5 * base * h

        sp_shapes.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                //Toast.makeText(getBaseContext(), "Hi Hicham " + position, Toast.LENGTH_LONG).show();
                switch (position) {

                    case 0:
                        et_rec_height.setVisibility(View.VISIBLE);
                        et_rec_width.setVisibility(View.VISIBLE);
                        et_circle_rad.setVisibility(View.GONE);
                        et_tri_height.setVisibility(View.GONE);
                        et_tri_width.setVisibility(View.GONE);
                        break;
                    case 1:
                        et_rec_height.setVisibility(View.GONE);
                        et_rec_width.setVisibility(View.GONE);
                        et_circle_rad.setVisibility(View.VISIBLE);
                        et_tri_height.setVisibility(View.GONE);
                        et_tri_width.setVisibility(View.GONE);
                        break;
                    case 2:
                        et_rec_height.setVisibility(View.GONE);
                        et_rec_width.setVisibility(View.GONE);
                        et_circle_rad.setVisibility(View.GONE);
                        et_tri_height.setVisibility(View.VISIBLE);
                        et_tri_width.setVisibility(View.VISIBLE);
                        break;
                }
            }
            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });

        btn_cal.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int index = sp_shapes.getSelectedItemPosition();
                switch (index) {
                    case 0:
                        // Rectangle
                        double rec_width = Double.parseDouble(et_rec_width.getText().toString());
                        double rec_height = Double.parseDouble(et_rec_height.getText().toString());
                        area = rec_width * rec_height;
                        break;
                    case 1:
                        // Circle
                        double cir_rad = Double.parseDouble(et_circle_rad.getText().toString());
                        area = Math.PI * Math.pow(cir_rad, 2);
                        break;
                    case 2:
                        // Triangle
                        double tri_base = Double.parseDouble(et_tri_width.getText().toString());
                        double tri_height = Double.parseDouble(et_tri_height.getText().toString());
                        area = 0.5 * tri_base * tri_height;
                        break;
                }
                tv_result.setText(area+"");
            }
        });
    }

    @Override
    protected void onPause() {
        super.onPause();
        Toast.makeText(getBaseContext(), "Area is : " + area, Toast.LENGTH_LONG).show();
    }

//    // Choof ajmi db fach kat9lb tele rah kay3awd yssawb l'activity mn jdid ==> gahadi nst3mlo had 2 method li lte7t bash n7lo had l problem
//
//    @Override
//    protected void onSaveInstanceState(@NonNull Bundle outState) {
//        super.onSaveInstanceState(outState);
//        Toast.makeText(getBaseContext(), "On save instance state", Toast.LENGTH_LONG).show();
//    }
//
//    @Override
//    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
//        super.onRestoreInstanceState(savedInstanceState);
//        Toast.makeText(getBaseContext(), "On restore instance state", Toast.LENGTH_LONG).show();
//    }
}