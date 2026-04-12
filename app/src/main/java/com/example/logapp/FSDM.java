package com.example.logapp;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class FSDM extends AppCompatActivity {


    EditText email, cne;
    Button enter_btn, create_btn;
    CheckBox cb_enrg;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_fsdm);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        email = findViewById(R.id.et_email);
        cne = findViewById(R.id.et_code);
        cb_enrg = findViewById(R.id.cb_enregistrement);
        enter_btn = findViewById(R.id.btn_enter);
        create_btn = findViewById(R.id.btn_create);


        enter_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String eml = email.getText().toString();
                String cne_code = cne.getText().toString();

                if(!eml.isEmpty() && !cne_code.isEmpty() && eml.endsWith("@usmba.ac.ma") && cne_code.matches("[A-Z]{2}[0-9]{6}")) {
                    Intent intent = new Intent(Intent.ACTION_VIEW);
                    if(cb_enrg.isChecked()) {
                        Toast.makeText(getBaseContext(), "Informations enregistrées ✅", Toast.LENGTH_LONG).show();
                    }
                    intent.setData(Uri.parse("https://www.fsdm.usmba.ac.ma/"));
                    startActivity(intent);
                } else {
                    Toast.makeText(getBaseContext(), "Vérifiez vos informations", Toast.LENGTH_LONG).show();
                }
            }
        });

        create_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(FSDM.this, Fsdm_create.class);
                startActivity(intent);
            }
        });
    }
}