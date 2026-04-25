package com.example.appprincipal;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class AgendaActivity extends AppCompatActivity {

    Button bnuevo, btnGustos, btnPreferencias;
    EditText edtNombre, edtApellido, edtCedula, edtTelefono;
    EditText edtEmail, edtDireccion, edtFechaNacimiento;
    RadioGroup radioGroupSexo;
    RadioButton rbFemenino, rbMasculino;

    public static ArrayList<Usuario>      listaUsuarios     = new ArrayList<>();
    public static ArrayList<Gustos>       listaGustos       = new ArrayList<>();
    public static ArrayList<Preferencias> listaPreferencias = new ArrayList<>();

    public static String cedulaTemp = "";

    // Delegamos guardar a DataManager
    public static void guardarUsuarios(Context context)     { DataManager.guardarUsuarios(context); }
    public static void guardarGustos(Context context)       { DataManager.guardarGustos(context); }
    public static void guardarPreferencias(Context context) { DataManager.guardarPreferencias(context); }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_agenda);

        bnuevo          = findViewById(R.id.bnuevo);
        btnGustos       = findViewById(R.id.btnGustos);
        btnPreferencias = findViewById(R.id.btnPreferencias);
        edtNombre       = findViewById(R.id.edtNombre);
        edtApellido     = findViewById(R.id.edtApellido);
        edtCedula       = findViewById(R.id.edtCedula);
        edtTelefono     = findViewById(R.id.edtTelefono);
        edtEmail        = findViewById(R.id.edtEmail);
        edtDireccion    = findViewById(R.id.edtDireccion);
        edtFechaNacimiento = findViewById(R.id.edtFechaNacimiento);
        radioGroupSexo  = findViewById(R.id.radioGroupSexo);
        rbFemenino      = findViewById(R.id.rbFemenino);
        rbMasculino     = findViewById(R.id.rbMasculino);

        // Cargar datos al abrir
        DataManager.cargarTodo(this);

        btnGustos.setOnClickListener(v -> {
            String cedula = edtCedula.getText().toString().trim();
            if (cedula.isEmpty()) {
                Toast.makeText(this, "Ingresa la cédula primero", Toast.LENGTH_SHORT).show();
                return;
            }
            cedulaTemp = cedula;
            startActivity(new Intent(this, GustosActivity.class));
        });

        btnPreferencias.setOnClickListener(v -> {
            String cedula = edtCedula.getText().toString().trim();
            if (cedula.isEmpty()) {
                Toast.makeText(this, "Ingresa la cédula primero", Toast.LENGTH_SHORT).show();
                return;
            }
            cedulaTemp = cedula;
            startActivity(new Intent(this, PreferenciasActivity.class));
        });
    }

    public void nuevo(View v) {
        String nombre   = edtNombre.getText().toString().trim();
        String apellido = edtApellido.getText().toString().trim();
        String cedula   = edtCedula.getText().toString().trim();

        if (nombre.isEmpty() || apellido.isEmpty() || cedula.isEmpty()) {
            Toast.makeText(this, "Por favor llena los campos obligatorios", Toast.LENGTH_SHORT).show();
            return;
        }

        for (Usuario u : listaUsuarios) {
            if (u.getCedula().equals(cedula)) {
                Toast.makeText(this, "Ya existe un usuario con esa cédula", Toast.LENGTH_SHORT).show();
                return;
            }
        }

        String sexo = "";
        if (rbFemenino.isChecked())   sexo = "Femenino";
        else if (rbMasculino.isChecked()) sexo = "Masculino";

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
        DataManager.guardarUsuarios(this);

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

    public void regresar(View v) { finish(); }
}