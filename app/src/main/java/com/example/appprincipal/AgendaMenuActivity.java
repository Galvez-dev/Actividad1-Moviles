package com.example.appprincipal;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class AgendaMenuActivity extends AppCompatActivity {

    Button btnNuevoUsuario, btnBuscarUsuario, btnModificarUsuario, btnRegresarAgendaMenu;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_agenda_menu);

        btnNuevoUsuario       = findViewById(R.id.btnNuevoUsuario);
        btnBuscarUsuario      = findViewById(R.id.btnBuscarUsuario);
        btnModificarUsuario   = findViewById(R.id.btnModificarUsuario);
        btnRegresarAgendaMenu = findViewById(R.id.btnRegresarAgendaMenu);

        btnNuevoUsuario.setOnClickListener(v -> {
            Intent intent = new Intent(AgendaMenuActivity.this, AgendaActivity.class);
            startActivity(intent);
        });

        btnBuscarUsuario.setOnClickListener(v -> {
            Intent intent = new Intent(AgendaMenuActivity.this, AgendaActivity2.class);
            startActivity(intent);
        });

        btnModificarUsuario.setOnClickListener(v -> {
            Intent intent = new Intent(AgendaMenuActivity.this, ModificarActivity.class);
            startActivity(intent);
        });

        btnRegresarAgendaMenu.setOnClickListener(v -> finish());
    }
}