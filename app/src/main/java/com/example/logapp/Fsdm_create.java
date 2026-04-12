package com.example.logapp;

import static android.view.View.GONE;
import static android.view.View.VISIBLE;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Calendar;

public class Fsdm_create extends AppCompatActivity {


    EditText etBirthDate, email, cne_code, cne_code_conf;
    Button btn_inscrire;
    TextView text_afficher;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_fsdm_create);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        email = findViewById(R.id.et_email_create);
        cne_code = findViewById(R.id.et_code_create);
        cne_code_conf = findViewById(R.id.et_code_create_conf);
        etBirthDate = findViewById(R.id.et_birth_date);
        btn_inscrire = findViewById(R.id.btn_inscrire);
        text_afficher = findViewById(R.id.afficher_message);

        etBirthDate.setOnClickListener(v -> {


            Calendar calendar = Calendar.getInstance();
            int year = calendar.get(Calendar.YEAR);
            int month = calendar.get(Calendar.MONTH);
            int day = calendar.get(Calendar.DAY_OF_MONTH);

            DatePickerDialog datePickerDialog = new DatePickerDialog(
                    this,
                    (view, selectedYear, selectedMonth, selectedDay) -> {
                        String date = String.format("%02d/%02d/%04d", selectedDay, selectedMonth + 1, selectedYear);
                        etBirthDate.setText(date);
                    },
                    year, month, day
            );

            datePickerDialog.show();
        });
        btn_inscrire.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String eml = email.getText().toString();
                String cne_create = cne_code.getText().toString();
                String cne_conf = cne_code_conf.getText().toString();

                if(!eml.isEmpty() && !cne_create.isEmpty() && !cne_conf.isEmpty()) {
                    if(eml.endsWith("@usmba.ac.ma") && cne_create.matches("[A-Z]{2}[0-9]{6}") && (cne_create.equals(cne_conf))) {
                        btn_inscrire.setVisibility(GONE);
                        text_afficher.setText("Votre demande a été envoyée avec succès. Veuillez contacter l'administration pour activer votre compte.");
                        text_afficher.setVisibility(VISIBLE);
                        etBirthDate.setText("");
                        cne_code.setText("");
                        cne_code_conf.setText("");
                        email.setText("");
                        Toast.makeText(getBaseContext(), "Compte créé avec succès !", Toast.LENGTH_LONG).show();
                    } else {
                        Toast.makeText(getBaseContext(), "E-mail invalide ou CNE  identique.", Toast.LENGTH_LONG).show();
                    }
                } else {
                    Toast.makeText(getBaseContext(), "Veuillez remplir tous les champs.\"", Toast.LENGTH_LONG).show();
                }
            }
        });
    }
}