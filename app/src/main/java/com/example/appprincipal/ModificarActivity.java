package com.example.appprincipal;

import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class ModificarActivity extends AppCompatActivity {

    EditText edtBuscarModificar, edtNombreM, edtApellidoM;
    EditText edtTelefonoM, edtEmailM, edtDireccionM, edtFechaNacimientoM;
    RadioGroup radioGroupSexoM;
    RadioButton rbFemeninoM, rbMasculinoM;

    CheckBox checkCineM, checkDeportesM, checkMusicaM, checkViajesM;
    CheckBox checkLecturaM, checkCocinaM, checkFotografiaM;
    CheckBox checkVideojuegosM, checkTeatroM, checkBaileM;

    CheckBox checkMusicaRockM, checkMusicaPopM, checkComidaItalianaM;
    CheckBox checkComidaJaponesaM, checkDeporteFutbolM, checkDeporteNatacionM;
    CheckBox checkPeliculaAccionM, checkPeliculaComediaM;
    CheckBox checkViajePLayaM, checkViajeMontanaM;

    Button btnBuscarModificar, btnGuardarModificacion, btnRegresarModificar;

    Usuario usuarioEncontrado = null;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_modificar);

        edtBuscarModificar   = findViewById(R.id.edtBuscarModificar);
        edtNombreM           = findViewById(R.id.edtNombreM);
        edtApellidoM         = findViewById(R.id.edtApellidoM);
        edtTelefonoM         = findViewById(R.id.edtTelefonoM);
        edtEmailM            = findViewById(R.id.edtEmailM);
        edtDireccionM        = findViewById(R.id.edtDireccionM);
        edtFechaNacimientoM  = findViewById(R.id.edtFechaNacimientoM);
        radioGroupSexoM      = findViewById(R.id.radioGroupSexoM);
        rbFemeninoM          = findViewById(R.id.rbFemeninoM);
        rbMasculinoM         = findViewById(R.id.rbMasculinoM);

        checkCineM          = findViewById(R.id.checkCineM);
        checkDeportesM      = findViewById(R.id.checkDeportesM);
        checkMusicaM        = findViewById(R.id.checkMusicaM);
        checkViajesM        = findViewById(R.id.checkViajesM);
        checkLecturaM       = findViewById(R.id.checkLecturaM);
        checkCocinaM        = findViewById(R.id.checkCocinaM);
        checkFotografiaM    = findViewById(R.id.checkFotografiaM);
        checkVideojuegosM   = findViewById(R.id.checkVideojuegosM);
        checkTeatroM        = findViewById(R.id.checkTeatroM);
        checkBaileM         = findViewById(R.id.checkBaileM);

        checkMusicaRockM      = findViewById(R.id.checkMusicaRockM);
        checkMusicaPopM       = findViewById(R.id.checkMusicaPopM);
        checkComidaItalianaM  = findViewById(R.id.checkComidaItalianaM);
        checkComidaJaponesaM  = findViewById(R.id.checkComidaJaponesaM);
        checkDeporteFutbolM   = findViewById(R.id.checkDeporteFutbolM);
        checkDeporteNatacionM = findViewById(R.id.checkDeporteNatacionM);
        checkPeliculaAccionM  = findViewById(R.id.checkPeliculaAccionM);
        checkPeliculaComediaM = findViewById(R.id.checkPeliculaComediaM);
        checkViajePLayaM      = findViewById(R.id.checkViajePLayaM);
        checkViajeMontanaM    = findViewById(R.id.checkViajeMontanaM);

        btnBuscarModificar     = findViewById(R.id.btnBuscarModificar);
        btnGuardarModificacion = findViewById(R.id.btnGuardarModificacion);
        btnRegresarModificar   = findViewById(R.id.btnRegresarModificar);

        // *** CLAVE: cargar datos desde disco al abrir esta pantalla ***
        DataManager.cargarTodo(this);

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

            if (usuarioEncontrado == null) {
                Toast.makeText(this, "Usuario no encontrado", Toast.LENGTH_SHORT).show();
                return;
            }

            edtNombreM.setText(usuarioEncontrado.getNombre());
            edtApellidoM.setText(usuarioEncontrado.getApellido());
            edtTelefonoM.setText(usuarioEncontrado.getTelefono());
            edtEmailM.setText(usuarioEncontrado.getEmail());
            edtDireccionM.setText(usuarioEncontrado.getDireccion());
            edtFechaNacimientoM.setText(usuarioEncontrado.getFechaNacimiento());
            if ("Femenino".equals(usuarioEncontrado.getSexo())) rbFemeninoM.setChecked(true);
            else rbMasculinoM.setChecked(true);

            for (Gustos g : AgendaActivity.listaGustos) {
                if (g.getCedula().equals(cedula)) {
                    checkCineM.setChecked(g.isCine());
                    checkDeportesM.setChecked(g.isDeportes());
                    checkMusicaM.setChecked(g.isMusica());
                    checkViajesM.setChecked(g.isViajes());
                    checkLecturaM.setChecked(g.isLectura());
                    checkCocinaM.setChecked(g.isCocina());
                    checkFotografiaM.setChecked(g.isFotografia());
                    checkVideojuegosM.setChecked(g.isVideojuegos());
                    checkTeatroM.setChecked(g.isTeatro());
                    checkBaileM.setChecked(g.isBaile());
                    break;
                }
            }

            for (Preferencias p : AgendaActivity.listaPreferencias) {
                if (p.getCedula().equals(cedula)) {
                    checkMusicaRockM.setChecked(p.isMusicaRock());
                    checkMusicaPopM.setChecked(p.isMusicaPop());
                    checkComidaItalianaM.setChecked(p.isComidaItaliana());
                    checkComidaJaponesaM.setChecked(p.isComidaJaponesa());
                    checkDeporteFutbolM.setChecked(p.isDeporteFutbol());
                    checkDeporteNatacionM.setChecked(p.isDeporteNatacion());
                    checkPeliculaAccionM.setChecked(p.isPeliculaAccion());
                    checkPeliculaComediaM.setChecked(p.isPeliculaComedia());
                    checkViajePLayaM.setChecked(p.isViajePlaya());
                    checkViajeMontanaM.setChecked(p.isViajeMontana());
                    break;
                }
            }

            Toast.makeText(this, "Usuario encontrado", Toast.LENGTH_SHORT).show();
        });

        btnGuardarModificacion.setOnClickListener(v -> {
            if (usuarioEncontrado == null) {
                Toast.makeText(this, "Primero busca un usuario", Toast.LENGTH_SHORT).show();
                return;
            }

            String nombre   = edtNombreM.getText().toString().trim();
            String apellido = edtApellidoM.getText().toString().trim();
            if (nombre.isEmpty() || apellido.isEmpty()) {
                Toast.makeText(this, "Nombre y apellido son obligatorios", Toast.LENGTH_SHORT).show();
                return;
            }

            usuarioEncontrado.setNombre(nombre);
            usuarioEncontrado.setApellido(apellido);
            usuarioEncontrado.setTelefono(edtTelefonoM.getText().toString().trim());
            usuarioEncontrado.setEmail(edtEmailM.getText().toString().trim());
            usuarioEncontrado.setDireccion(edtDireccionM.getText().toString().trim());
            usuarioEncontrado.setFechaNacimiento(edtFechaNacimientoM.getText().toString().trim());
            usuarioEncontrado.setSexo(rbFemeninoM.isChecked() ? "Femenino" : "Masculino");

            String cedula = usuarioEncontrado.getCedula();

            Gustos gustoExistente = null;
            for (Gustos g : AgendaActivity.listaGustos) {
                if (g.getCedula().equals(cedula)) { gustoExistente = g; break; }
            }
            if (gustoExistente == null) {
                gustoExistente = new Gustos();
                gustoExistente.setCedula(cedula);
                AgendaActivity.listaGustos.add(gustoExistente);
            }
            gustoExistente.setCine(checkCineM.isChecked());
            gustoExistente.setDeportes(checkDeportesM.isChecked());
            gustoExistente.setMusica(checkMusicaM.isChecked());
            gustoExistente.setViajes(checkViajesM.isChecked());
            gustoExistente.setLectura(checkLecturaM.isChecked());
            gustoExistente.setCocina(checkCocinaM.isChecked());
            gustoExistente.setFotografia(checkFotografiaM.isChecked());
            gustoExistente.setVideojuegos(checkVideojuegosM.isChecked());
            gustoExistente.setTeatro(checkTeatroM.isChecked());
            gustoExistente.setBaile(checkBaileM.isChecked());

            Preferencias prefExistente = null;
            for (Preferencias p : AgendaActivity.listaPreferencias) {
                if (p.getCedula().equals(cedula)) { prefExistente = p; break; }
            }
            if (prefExistente == null) {
                prefExistente = new Preferencias();
                prefExistente.setCedula(cedula);
                AgendaActivity.listaPreferencias.add(prefExistente);
            }
            prefExistente.setMusicaRock(checkMusicaRockM.isChecked());
            prefExistente.setMusicaPop(checkMusicaPopM.isChecked());
            prefExistente.setComidaItaliana(checkComidaItalianaM.isChecked());
            prefExistente.setComidaJaponesa(checkComidaJaponesaM.isChecked());
            prefExistente.setDeporteFutbol(checkDeporteFutbolM.isChecked());
            prefExistente.setDeporteNatacion(checkDeporteNatacionM.isChecked());
            prefExistente.setPeliculaAccion(checkPeliculaAccionM.isChecked());
            prefExistente.setPeliculaComedia(checkPeliculaComediaM.isChecked());
            prefExistente.setViajePlaya(checkViajePLayaM.isChecked());
            prefExistente.setViajeMontana(checkViajeMontanaM.isChecked());

            DataManager.guardarUsuarios(this);
            DataManager.guardarGustos(this);
            DataManager.guardarPreferencias(this);

            Toast.makeText(this, "Usuario modificado correctamente", Toast.LENGTH_SHORT).show();
            finish();
        });

        btnRegresarModificar.setOnClickListener(v -> finish());
    }
}