package com.example.appprincipal;

import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class GustosActivity extends AppCompatActivity {

    CheckBox checkCine, checkDeportes, checkMusica, checkViajes;
    CheckBox checkLectura, checkCocina, checkFotografia;
    CheckBox checkVideojuegos, checkTeatro, checkBaile;
    Button btnGuardarGustos, btnRegresarGustos;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_gustos);

        checkCine = findViewById(R.id.checkCine);
        checkDeportes = findViewById(R.id.checkDeportes);
        checkMusica = findViewById(R.id.checkMusica);
        checkViajes = findViewById(R.id.checkViajes);
        checkLectura = findViewById(R.id.checkLectura);
        checkCocina = findViewById(R.id.checkCocina);
        checkFotografia = findViewById(R.id.checkFotografia);
        checkVideojuegos = findViewById(R.id.checkVideojuegos);
        checkTeatro = findViewById(R.id.checkTeatro);
        checkBaile = findViewById(R.id.checkBaile);
        btnGuardarGustos = findViewById(R.id.btnGuardarGustos);
        btnRegresarGustos = findViewById(R.id.btnRegresarGustos);

        // Cargar gustos existentes si ya fueron guardados antes
        for (Gustos g : AgendaActivity.listaGustos) {
            if (g.getCedula().equals(AgendaActivity.cedulaTemp)) {
                checkCine.setChecked(g.isCine());
                checkDeportes.setChecked(g.isDeportes());
                checkMusica.setChecked(g.isMusica());
                checkViajes.setChecked(g.isViajes());
                checkLectura.setChecked(g.isLectura());
                checkCocina.setChecked(g.isCocina());
                checkFotografia.setChecked(g.isFotografia());
                checkVideojuegos.setChecked(g.isVideojuegos());
                checkTeatro.setChecked(g.isTeatro());
                checkBaile.setChecked(g.isBaile());
                break;
            }
        }

        btnGuardarGustos.setOnClickListener(v -> {
            // Buscar si ya existe un objeto Gustos para esta cedula
            Gustos gustoExistente = null;
            for (Gustos g : AgendaActivity.listaGustos) {
                if (g.getCedula().equals(AgendaActivity.cedulaTemp)) {
                    gustoExistente = g;
                    break;
                }
            }

            // Si no existe crear uno nuevo
            if (gustoExistente == null) {
                gustoExistente = new Gustos();
                gustoExistente.setCedula(AgendaActivity.cedulaTemp);
                AgendaActivity.listaGustos.add(gustoExistente);
            }

            gustoExistente.setCine(checkCine.isChecked());
            gustoExistente.setDeportes(checkDeportes.isChecked());
            gustoExistente.setMusica(checkMusica.isChecked());
            gustoExistente.setViajes(checkViajes.isChecked());
            gustoExistente.setLectura(checkLectura.isChecked());
            gustoExistente.setCocina(checkCocina.isChecked());
            gustoExistente.setFotografia(checkFotografia.isChecked());
            gustoExistente.setVideojuegos(checkVideojuegos.isChecked());
            gustoExistente.setTeatro(checkTeatro.isChecked());
            gustoExistente.setBaile(checkBaile.isChecked());

            Toast.makeText(this, "Gustos guardados correctamente", Toast.LENGTH_SHORT).show();
            finish();
        });

        btnRegresarGustos.setOnClickListener(v -> finish());
    }
}