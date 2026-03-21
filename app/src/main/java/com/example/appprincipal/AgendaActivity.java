package com.example.appprincipal;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class AgendaActivity extends AppCompatActivity {

    Button bnuevo;
    Button btnVerContactos;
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
    CheckBox checkCine;
    CheckBox checkDeportes;
    CheckBox checkMusica;
    CheckBox checkViajes;

    static ArrayList<Usuario> listaUsuarios = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_agenda);

        bnuevo = findViewById(R.id.bnuevo);
        btnVerContactos = findViewById(R.id.btnVerContactos);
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
        checkCine = findViewById(R.id.checkCine);
        checkDeportes = findViewById(R.id.checkDeportes);
        checkMusica = findViewById(R.id.checkMusica);
        checkViajes = findViewById(R.id.checkViajes);
    }

    public void nuevo(View v) {

        String nombre = edtNombre.getText().toString().trim();
        String apellido = edtApellido.getText().toString().trim();
        String cedula = edtCedula.getText().toString().trim();

        if (nombre.isEmpty() || apellido.isEmpty() || cedula.isEmpty()) {
            Toast.makeText(this, "Por favor llena todos los campos", Toast.LENGTH_SHORT).show();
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
        u.setGustoCine(checkCine.isChecked());
        u.setGustoDeportes(checkDeportes.isChecked());
        u.setGustoMusica(checkMusica.isChecked());
        u.setGustoViajes(checkViajes.isChecked());

        listaUsuarios.add(u);

        Toast.makeText(this, "Usuario guardado correctamente", Toast.LENGTH_SHORT).show();
    }

    public void verAgenda(View v) {

        edtNombre.setText("");
        edtApellido.setText("");
        edtCedula.setText("");
        edtTelefono.setText("");
        edtEmail.setText("");
        edtDireccion.setText("");
        edtFechaNacimiento.setText("");
        radioGroupSexo.clearCheck();
        checkCine.setChecked(false);
        checkDeportes.setChecked(false);
        checkMusica.setChecked(false);
        checkViajes.setChecked(false);

        Intent i = new Intent(this, AgendaActivity2.class);
        startActivity(i);
    }

    public void regresar(View v) {
        finish();
    }
}