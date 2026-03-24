package com.example.appprincipal;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class AgendaActivity extends AppCompatActivity {

    Button bnuevo;
    Button btnBuscarUsuario;
    Button btnGustos;
    Button btnPreferencias;
    Button btnModificar;
    EditText edtNombre;
    EditText edtApellido;
    EditText edtCedula;
    EditText edtTelefono;
    EditText edtEmail;
    EditText edtDireccion;
    EditText edtFechaNacimiento;
    RadioGroup radioGroupSexo;
    RadioButton rbFemenino;
    RadioButton rbMasculino;

    // ArrayLists
    public static java.util.ArrayList<Usuario> listaUsuarios = new java.util.ArrayList<>();
    public static java.util.ArrayList<Gustos> listaGustos = new java.util.ArrayList<>();
    public static java.util.ArrayList<Preferencias> listaPreferencias = new java.util.ArrayList<>();

    public static String cedulaTemp = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_agenda);

        bnuevo = findViewById(R.id.bnuevo);
        btnBuscarUsuario = findViewById(R.id.btnBuscarUsuario);
        btnGustos = findViewById(R.id.btnGustos);
        btnPreferencias = findViewById(R.id.btnPreferencias);
        btnModificar = findViewById(R.id.btnModificar);
        edtNombre = findViewById(R.id.edtNombre);
        edtApellido = findViewById(R.id.edtApellido);
        edtCedula = findViewById(R.id.edtCedula);
        edtTelefono = findViewById(R.id.edtTelefono);
        edtEmail = findViewById(R.id.edtEmail);
        edtDireccion = findViewById(R.id.edtDireccion);
        edtFechaNacimiento = findViewById(R.id.edtFechaNacimiento);
        radioGroupSexo = findViewById(R.id.radioGroupSexo);
        rbFemenino = findViewById(R.id.rbFemenino);
        rbMasculino = findViewById(R.id.rbMasculino);

        btnGustos.setOnClickListener(v -> {
            String cedula = edtCedula.getText().toString().trim();
            if (cedula.isEmpty()) {
                Toast.makeText(this, "Ingresa la cédula primero", Toast.LENGTH_SHORT).show();
                return;
            }
            cedulaTemp = cedula;
            Intent i = new Intent(this, GustosActivity.class);
            startActivity(i);
        });

        btnPreferencias.setOnClickListener(v -> {
            String cedula = edtCedula.getText().toString().trim();
            if (cedula.isEmpty()) {
                Toast.makeText(this, "Ingresa la cédula primero", Toast.LENGTH_SHORT).show();
                return;
            }
            cedulaTemp = cedula;
            Intent i = new Intent(this, PreferenciasActivity.class);
            startActivity(i);
        });

        btnBuscarUsuario.setOnClickListener(v -> {
            limpiarCampos();
            Intent i = new Intent(this, AgendaActivity2.class);
            startActivity(i);
        });

        btnModificar.setOnClickListener(v -> {
            Intent i = new Intent(this, ModificarActivity.class);
            startActivity(i);
        });
    }

    public void nuevo(View v) {
        String nombre = edtNombre.getText().toString().trim();
        String apellido = edtApellido.getText().toString().trim();
        String cedula = edtCedula.getText().toString().trim();

        if (nombre.isEmpty() || apellido.isEmpty() || cedula.isEmpty()) {
            Toast.makeText(this, "Por favor llena los campos obligatorios", Toast.LENGTH_SHORT).show();
            return;
        }

        String sexo = "";
        if (rbFemenino.isChecked()) {
            sexo = "Femenino";
        } else if (rbMasculino.isChecked()) {
            sexo = "Masculino";
        }

        Usuario u = new Usuario();
        u.setNombre(nombre);
        u.setApellido(apellido);
        u.setCedula(cedula);
        u.setTelefono(edtTelefono.getText().toString().trim());
        u.setEmail(edtEmail.getText().toString().trim());
        u.setDireccion(edtDireccion.getText().toString().trim());
        u.setFechaNacimiento(edtFechaNacimiento.getText().toString().trim());
        u.setSexo(sexo);

        listaUsuarios.add(u);

        limpiarCampos();
        Toast.makeText(this, "Usuario guardado correctamente", Toast.LENGTH_SHORT).show();
    }

    private void limpiarCampos() {
        edtNombre.setText("");
        edtApellido.setText("");
        edtCedula.setText("");
        edtTelefono.setText("");
        edtEmail.setText("");
        edtDireccion.setText("");
        edtFechaNacimiento.setText("");
        radioGroupSexo.clearCheck();
    }

    public void verAgenda(View v) {
        limpiarCampos();
        Intent i = new Intent(this, AgendaActivity2.class);
        startActivity(i);
    }

    public void regresar(View v) {
        finish();
    }
}