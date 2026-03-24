package com.example.appprincipal;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class ModificarActivity extends AppCompatActivity {

    EditText edtBuscarModificar, edtNombreM, edtApellidoM;
    EditText edtTelefonoM, edtEmailM, edtDireccionM, edtFechaNacimientoM;
    RadioGroup radioGroupSexoM;
    RadioButton rbFemeninoM, rbMasculinoM;
    Button btnBuscarModificar, btnGuardarModificacion, btnRegresarModificar;
    Usuario usuarioEncontrado = null;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_modificar);

        edtBuscarModificar = findViewById(R.id.edtBuscarModificar);
        edtNombreM = findViewById(R.id.edtNombreM);
        edtApellidoM = findViewById(R.id.edtApellidoM);
        edtTelefonoM = findViewById(R.id.edtTelefonoM);
        edtEmailM = findViewById(R.id.edtEmailM);
        edtDireccionM = findViewById(R.id.edtDireccionM);
        edtFechaNacimientoM = findViewById(R.id.edtFechaNacimientoM);
        radioGroupSexoM = findViewById(R.id.radioGroupSexoM);
        rbFemeninoM = findViewById(R.id.rbFemeninoM);
        rbMasculinoM = findViewById(R.id.rbMasculinoM);
        btnBuscarModificar = findViewById(R.id.btnBuscarModificar);
        btnGuardarModificacion = findViewById(R.id.btnGuardarModificacion);
        btnRegresarModificar = findViewById(R.id.btnRegresarModificar);

        btnBuscarModificar.setOnClickListener(v -> {
            String cedula = edtBuscarModificar.getText().toString().trim();
            if (cedula.isEmpty()) {
                Toast.makeText(this, "Ingresa una cédula para buscar", Toast.LENGTH_SHORT).show();
                return;
            }

            usuarioEncontrado = null;
            for (Usuario u : AgendaActivity.listaUsuarios) {
                if (u.getCedula().equals(cedula)) {
                    usuarioEncontrado = u;
                    break;
                }
            }

            if (usuarioEncontrado != null) {
                edtNombreM.setText(usuarioEncontrado.getNombre());
                edtApellidoM.setText(usuarioEncontrado.getApellido());
                edtTelefonoM.setText(usuarioEncontrado.getTelefono());
                edtEmailM.setText(usuarioEncontrado.getEmail());
                edtDireccionM.setText(usuarioEncontrado.getDireccion());
                edtFechaNacimientoM.setText(usuarioEncontrado.getFechaNacimiento());
                if (usuarioEncontrado.getSexo().equals("Femenino")) {
                    rbFemeninoM.setChecked(true);
                } else {
                    rbMasculinoM.setChecked(true);
                }
                Toast.makeText(this, "Usuario encontrado", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Usuario no encontrado", Toast.LENGTH_SHORT).show();
            }
        });

        btnGuardarModificacion.setOnClickListener(v -> {
            if (usuarioEncontrado == null) {
                Toast.makeText(this, "Primero busca un usuario", Toast.LENGTH_SHORT).show();
                return;
            }

            usuarioEncontrado.setNombre(edtNombreM.getText().toString().trim());
            usuarioEncontrado.setApellido(edtApellidoM.getText().toString().trim());
            usuarioEncontrado.setTelefono(edtTelefonoM.getText().toString().trim());
            usuarioEncontrado.setEmail(edtEmailM.getText().toString().trim());
            usuarioEncontrado.setDireccion(edtDireccionM.getText().toString().trim());
            usuarioEncontrado.setFechaNacimiento(edtFechaNacimientoM.getText().toString().trim());

            if (rbFemeninoM.isChecked()) {
                usuarioEncontrado.setSexo("Femenino");
            } else {
                usuarioEncontrado.setSexo("Masculino");
            }

            Toast.makeText(this, "Usuario modificado correctamente", Toast.LENGTH_SHORT).show();
            finish();
        });

        btnRegresarModificar.setOnClickListener(v -> finish());
    }
}