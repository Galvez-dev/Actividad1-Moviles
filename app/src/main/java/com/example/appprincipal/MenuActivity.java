package com.example.appprincipal;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class MenuActivity extends AppCompatActivity {

    Button btnCalculadora, btnAgenda;
    Button btnRegresarMenu;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_menu);

        btnCalculadora = findViewById(R.id.btnCalculadora);
        btnAgenda = findViewById(R.id.btnAgenda);
        btnRegresarMenu = findViewById(R.id.btnRegresarMenu);

        btnCalculadora.setOnClickListener(v -> {
            Intent intent = new Intent(MenuActivity.this, CalculadoraActivity.class);
            startActivity(intent);
        });

        btnAgenda.setOnClickListener(v -> {
            Intent intent = new Intent(MenuActivity.this, AgendaMenuActivity.class);
            startActivity(intent);
        });

        btnRegresarMenu.setOnClickListener(v -> {
            Intent intent = new Intent(MenuActivity.this, MainActivity.class);
            startActivity(intent);
        });
    }
}