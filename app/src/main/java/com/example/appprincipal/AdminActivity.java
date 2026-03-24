package com.example.appprincipal;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

public class AdminActivity extends AppCompatActivity {

    EditText edtNuevoUsuario, edtNuevoPassword;
    Button btnCrearUsuario;
    Button btnRegresarAdmin;
    LinearLayout contenedorUsuarios;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin);

        edtNuevoUsuario = findViewById(R.id.edtNuevoUsuario);
        edtNuevoPassword = findViewById(R.id.edtNuevoPassword);
        btnCrearUsuario = findViewById(R.id.btnCrearUsuario);
        contenedorUsuarios = findViewById(R.id.contenedorUsuarios);

        btnCrearUsuario.setOnClickListener(v -> {
            String usuario = edtNuevoUsuario.getText().toString().trim();
            String password = edtNuevoPassword.getText().toString().trim();

            if (usuario.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Por favor llena todos los campos", Toast.LENGTH_SHORT).show();
                return;
            }

            // Guardar en la lista estática
            UsuarioLogin u = new UsuarioLogin(usuario, password);
            ListaUsuario.usuarios.add(u);

            // Crear tarjeta y agregarla al contenedor
            agregarTarjeta(usuario);

            // Limpiar campos
            edtNuevoUsuario.setText("");
            edtNuevoPassword.setText("");

            Toast.makeText(this, "Usuario creado correctamente", Toast.LENGTH_SHORT).show();
        });
        btnRegresarAdmin = findViewById(R.id.btnRegresarAdmin);
        btnRegresarAdmin.setOnClickListener(v -> {
            finish();
        });
    }

    private void agregarTarjeta(String nombreUsuario) {
        CardView card = new CardView(this);
        LinearLayout.LayoutParams cardParams = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        );
        cardParams.setMargins(0, 0, 0, 16);
        card.setLayoutParams(cardParams);
        card.setCardBackgroundColor(0xFFFFFFFF);
        card.setRadius(16f);
        card.setCardElevation(4f);

        TextView tv = new TextView(this);
        LinearLayout.LayoutParams tvParams = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        );
        tv.setLayoutParams(tvParams);
        tv.setText("👤 " + nombreUsuario);
        tv.setTextColor(0xFF9177F2);
        tv.setTextSize(16f);
        tv.setPadding(32, 32, 32, 32);

        card.addView(tv);
        contenedorUsuarios.addView(card);
    }
}