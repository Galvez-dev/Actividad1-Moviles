package com.example.appprincipal;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class AgendaActivity2 extends AppCompatActivity {

    EditText edtBuscar;
    EditText edtCedula2;
    EditText edtNombre2;
    EditText edtApellido2;
    EditText edtTelefono2;
    EditText edtEmail2;
    EditText edtDireccion2;
    EditText edtFechaNacimiento2;
    EditText edtSexo2;
    EditText edtGustos2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_agenda2);

        edtBuscar = findViewById(R.id.edtBuscar);
        edtCedula2 = findViewById(R.id.edtCedula2);
        edtNombre2 = findViewById(R.id.edtNombre2);
        edtApellido2 = findViewById(R.id.edtApellido2);
        edtTelefono2 = findViewById(R.id.edtTelefono2);
        edtEmail2 = findViewById(R.id.edtEmail2);
        edtDireccion2 = findViewById(R.id.edtDireccion2);
        edtFechaNacimiento2 = findViewById(R.id.edtFechaNacimiento2);
        edtSexo2 = findViewById(R.id.edtSexo2);
        edtGustos2 = findViewById(R.id.edtGustos2);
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
            if (encontrado.isGustoCine()) gustos.append("Cine");
            if (encontrado.isGustoDeportes()) gustos.append("Deportes ");
            if (encontrado.isGustoMusica()) gustos.append("Música ");
            if (encontrado.isGustoViajes()) gustos.append("Viajes ");

            edtGustos2.setText(gustos.toString().trim());
            Toast.makeText(this, "Usuario encontrado", Toast.LENGTH_SHORT).show();

        } else {
            Toast.makeText(this, "Usuario no encontrado", Toast.LENGTH_SHORT).show();
        }
    }

    public void regresar(View v) {
        finish();
    }
}