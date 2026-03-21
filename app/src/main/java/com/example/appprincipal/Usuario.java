package com.example.appprincipal;

import java.io.Serializable;

public class Usuario implements Serializable {

    private String nombre;
    private String apellido;
    private String cedula;
    private String telefono;
    private String email;
    private String direccion;
    private String fechaNacimiento;
    private String sexo;
    private boolean gustoCine;
    private boolean gustoDeportes;
    private boolean gustoMusica;
    private boolean gustoViajes;

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getCedula() {
        return cedula;
    }

    public void setCedula(String cedula) {
        this.cedula = cedula;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(String fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public String getSexo() {
        return sexo;
    }

    public void setSexo(String sexo) {
        this.sexo = sexo;
    }

    public boolean isGustoCine() {
        return gustoCine;
    }

    public void setGustoCine(boolean gustoCine) {
        this.gustoCine = gustoCine;
    }

    public boolean isGustoDeportes() {
        return gustoDeportes;
    }

    public void setGustoDeportes(boolean gustoDeportes) {
        this.gustoDeportes = gustoDeportes;
    }

    public boolean isGustoMusica() {
        return gustoMusica;
    }

    public void setGustoMusica(boolean gustoMusica) {
        this.gustoMusica = gustoMusica;
    }

    public boolean isGustoViajes() {
        return gustoViajes;
    }

    public void setGustoViajes(boolean gustoViajes) {
        this.gustoViajes = gustoViajes;
    }
}