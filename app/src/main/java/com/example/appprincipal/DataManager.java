package com.example.appprincipal;

import android.content.Context;
import java.io.*;
import java.util.ArrayList;

public class DataManager {

    private static final String ARCHIVO_USUARIOS     = "usuarios.dat";
    private static final String ARCHIVO_GUSTOS       = "gustos.dat";
    private static final String ARCHIVO_PREFERENCIAS = "preferencias.dat";

    public static void cargarTodo(Context context) {
        ArrayList<Usuario>     u = cargarArchivo(context, ARCHIVO_USUARIOS);
        ArrayList<Gustos>      g = cargarArchivo(context, ARCHIVO_GUSTOS);
        ArrayList<Preferencias> p = cargarArchivo(context, ARCHIVO_PREFERENCIAS);

        if (u != null) AgendaActivity.listaUsuarios     = u;
        if (g != null) AgendaActivity.listaGustos       = g;
        if (p != null) AgendaActivity.listaPreferencias = p;
    }

    public static void guardarUsuarios(Context context) {
        guardarArchivo(context, ARCHIVO_USUARIOS, AgendaActivity.listaUsuarios);
    }

    public static void guardarGustos(Context context) {
        guardarArchivo(context, ARCHIVO_GUSTOS, AgendaActivity.listaGustos);
    }

    public static void guardarPreferencias(Context context) {
        guardarArchivo(context, ARCHIVO_PREFERENCIAS, AgendaActivity.listaPreferencias);
    }

    private static void guardarArchivo(Context context, String nombre, Object objeto) {
        try {
            FileOutputStream fos = context.openFileOutput(nombre, Context.MODE_PRIVATE);
            ObjectOutputStream oos = new ObjectOutputStream(fos);
            oos.writeObject(objeto);
            oos.close();
            fos.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @SuppressWarnings("unchecked")
    private static <T> T cargarArchivo(Context context, String nombre) {
        try {
            FileInputStream fis = context.openFileInput(nombre);
            ObjectInputStream ois = new ObjectInputStream(fis);
            T objeto = (T) ois.readObject();
            ois.close();
            fis.close();
            return objeto;
        } catch (Exception e) {
            return null;
        }
    }
}