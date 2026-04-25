package com.example.appprincipal;

import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class PreferenciasActivity extends AppCompatActivity {

    CheckBox checkMusicaRock, checkMusicaPop, checkComidaItaliana;
    CheckBox checkComidaJaponesa, checkDeporteFutbol, checkDeporteNatacion;
    CheckBox checkPeliculaAccion, checkPeliculaComedia;
    CheckBox checkViajePlaya, checkViajeMontana;
    Button btnGuardarPreferencias, btnRegresarPreferencias;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_preferencias);

        checkMusicaRock      = findViewById(R.id.checkMusicaRock);
        checkMusicaPop       = findViewById(R.id.checkMusicaPop);
        checkComidaItaliana  = findViewById(R.id.checkComidaItaliana);
        checkComidaJaponesa  = findViewById(R.id.checkComidaJaponesa);
        checkDeporteFutbol   = findViewById(R.id.checkDeporteFutbol);
        checkDeporteNatacion = findViewById(R.id.checkDeporteNatacion);
        checkPeliculaAccion  = findViewById(R.id.checkPeliculaAccion);
        checkPeliculaComedia = findViewById(R.id.checkPeliculaComedia);
        checkViajePlaya      = findViewById(R.id.checkViajePlaya);
        checkViajeMontana    = findViewById(R.id.checkViajeMontana);
        btnGuardarPreferencias  = findViewById(R.id.btnGuardarPreferencias);
        btnRegresarPreferencias = findViewById(R.id.btnRegresarPreferencias);

        // Cargar preferencias existentes
        for (Preferencias p : AgendaActivity.listaPreferencias) {
            if (p.getCedula().equals(AgendaActivity.cedulaTemp)) {
                checkMusicaRock.setChecked(p.isMusicaRock());
                checkMusicaPop.setChecked(p.isMusicaPop());
                checkComidaItaliana.setChecked(p.isComidaItaliana());
                checkComidaJaponesa.setChecked(p.isComidaJaponesa());
                checkDeporteFutbol.setChecked(p.isDeporteFutbol());
                checkDeporteNatacion.setChecked(p.isDeporteNatacion());
                checkPeliculaAccion.setChecked(p.isPeliculaAccion());
                checkPeliculaComedia.setChecked(p.isPeliculaComedia());
                checkViajePlaya.setChecked(p.isViajePlaya());
                checkViajeMontana.setChecked(p.isViajeMontana());
                break;
            }
        }

        btnGuardarPreferencias.setOnClickListener(v -> {
            Preferencias prefExistente = null;
            for (Preferencias p : AgendaActivity.listaPreferencias) {
                if (p.getCedula().equals(AgendaActivity.cedulaTemp)) {
                    prefExistente = p;
                    break;
                }
            }
            if (prefExistente == null) {
                prefExistente = new Preferencias();
                prefExistente.setCedula(AgendaActivity.cedulaTemp);
                AgendaActivity.listaPreferencias.add(prefExistente);
            }

            prefExistente.setMusicaRock(checkMusicaRock.isChecked());
            prefExistente.setMusicaPop(checkMusicaPop.isChecked());
            prefExistente.setComidaItaliana(checkComidaItaliana.isChecked());
            prefExistente.setComidaJaponesa(checkComidaJaponesa.isChecked());
            prefExistente.setDeporteFutbol(checkDeporteFutbol.isChecked());
            prefExistente.setDeporteNatacion(checkDeporteNatacion.isChecked());
            prefExistente.setPeliculaAccion(checkPeliculaAccion.isChecked());
            prefExistente.setPeliculaComedia(checkPeliculaComedia.isChecked());
            prefExistente.setViajePlaya(checkViajePlaya.isChecked());
            prefExistente.setViajeMontana(checkViajeMontana.isChecked());

            DataManager.guardarPreferencias(this);

            Toast.makeText(this, "Preferencias guardadas correctamente", Toast.LENGTH_SHORT).show();
            finish();
        });

        btnRegresarPreferencias.setOnClickListener(v -> finish());
    }
}