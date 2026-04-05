package com.example.logapp;


import static android.view.View.INVISIBLE;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Tp_1 extends AppCompatActivity {

    EditText etNom;
    EditText etAge;
    Button btnAfficher;
    Button btnEffacer;
    TextView tvResult;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_tp1);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        etNom = findViewById(R.id.etNom);
        etAge = findViewById(R.id.etAge);
        btnAfficher = findViewById(R.id.btnAfficher);
        btnEffacer = findViewById(R.id.btnEffacer);
        tvResult = findViewById(R.id.tvResult);

        btnAfficher.setOnClickListener(V -> {
            String nom = etNom.getText().toString();
            String age = etAge.getText().toString();
            if(!nom.isEmpty() && !age.isEmpty())
                tvResult.setText("Nom : " + nom + "\nAge : " + age);
        });

        btnEffacer.setOnClickListener(v -> {
            etNom.setText("");
            etAge.setText("");
            tvResult.setText("");
        });
        btnEffacer.setOnLongClickListener(v -> {
            etNom.setVisibility(INVISIBLE);
            etAge.setVisibility(INVISIBLE);
            btnAfficher.setVisibility(INVISIBLE);
            btnEffacer.setVisibility(INVISIBLE);
            tvResult.setText("Réinitialisation complète effectuée");
            return true;
        });
    }
}