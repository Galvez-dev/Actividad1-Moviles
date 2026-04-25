package com.example.appprincipal;

import android.os.Bundle;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class AgendaActivity2 extends AppCompatActivity {

    EditText edtBuscar, edtCedula2, edtNombre2, edtApellido2;
    EditText edtTelefono2, edtEmail2, edtDireccion2;
    EditText edtFechaNacimiento2, edtSexo2, edtGustos2, edtPreferencias2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_agenda2);

        edtBuscar          = findViewById(R.id.edtBuscar);
        edtCedula2         = findViewById(R.id.edtCedula2);
        edtNombre2         = findViewById(R.id.edtNombre2);
        edtApellido2       = findViewById(R.id.edtApellido2);
        edtTelefono2       = findViewById(R.id.edtTelefono2);
        edtEmail2          = findViewById(R.id.edtEmail2);
        edtDireccion2      = findViewById(R.id.edtDireccion2);
        edtFechaNacimiento2 = findViewById(R.id.edtFechaNacimiento2);
        edtSexo2           = findViewById(R.id.edtSexo2);
        edtGustos2         = findViewById(R.id.edtGustos2);
        edtPreferencias2   = findViewById(R.id.edtPreferencias2);

        // *** CLAVE: cargar datos desde disco al abrir esta pantalla ***
        DataManager.cargarTodo(this);
    }

    public void buscar(View v) {
        String idBuscar = edtBuscar.getText().toString().trim();

        if (idBuscar.isEmpty()) {
            Toast.makeText(this, "Ingresa un ID para buscar", Toast.LENGTH_SHORT).show();
            return;
        }

        Usuario encontrado = null;
        for (Usuario u : AgendaActivity.listaUsuarios) {
            if (u.getCedula().equals(idBuscar)) {
                encontrado = u;
                break;
            }
        }

        if (encontrado != null) {
            edtCedula2.setText(encontrado.getCedula());
            edtNombre2.setText(encontrado.getNombre());
            edtApellido2.setText(encontrado.getApellido());
            edtTelefono2.setText(encontrado.getTelefono());
            edtEmail2.setText(encontrado.getEmail());
            edtDireccion2.setText(encontrado.getDireccion());
            edtFechaNacimiento2.setText(encontrado.getFechaNacimiento());
            edtSexo2.setText(encontrado.getSexo());

            StringBuilder gustos = new StringBuilder();
            for (Gustos g : AgendaActivity.listaGustos) {
                if (g.getCedula().equals(idBuscar)) {
                    if (g.isCine())        gustos.append("Cine ");
                    if (g.isDeportes())    gustos.append("Deportes ");
                    if (g.isMusica())      gustos.append("Música ");
                    if (g.isViajes())      gustos.append("Viajes ");
                    if (g.isLectura())     gustos.append("Lectura ");
                    if (g.isCocina())      gustos.append("Cocina ");
                    if (g.isFotografia())  gustos.append("Fotografía ");
                    if (g.isVideojuegos()) gustos.append("Videojuegos ");
                    if (g.isTeatro())      gustos.append("Teatro ");
                    if (g.isBaile())       gustos.append("Baile ");
                    break;
                }
            }
            edtGustos2.setText(gustos.toString().trim().isEmpty()
                    ? "Sin gustos registrados" : gustos.toString().trim());

            StringBuilder preferencias = new StringBuilder();
            for (Preferencias p : AgendaActivity.listaPreferencias) {
                if (p.getCedula().equals(idBuscar)) {
                    if (p.isMusicaRock())      preferencias.append("Rock ");
                    if (p.isMusicaPop())       preferencias.append("Pop ");
                    if (p.isComidaItaliana())  preferencias.append("Italiana ");
                    if (p.isComidaJaponesa())  preferencias.append("Japonesa ");
                    if (p.isDeporteFutbol())   preferencias.append("Fútbol ");
                    if (p.isDeporteNatacion()) preferencias.append("Natación ");
                    if (p.isPeliculaAccion())  preferencias.append("Acción ");
                    if (p.isPeliculaComedia()) preferencias.append("Comedia ");
                    if (p.isViajePlaya())      preferencias.append("Playa ");
                    if (p.isViajeMontana())    preferencias.append("Montaña ");
                    break;
                }
            }
            edtPreferencias2.setText(preferencias.toString().trim().isEmpty()
                    ? "Sin preferencias registradas" : preferencias.toString().trim());

            Toast.makeText(this, "Usuario encontrado", Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(this, "Usuario no encontrado", Toast.LENGTH_SHORT).show();
        }
    }

    public void regresar(View v) { finish(); }
}