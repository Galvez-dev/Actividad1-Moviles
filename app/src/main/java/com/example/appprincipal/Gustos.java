package com.example.appprincipal;

import java.io.Serializable;

public class Gustos implements Serializable {
    private String cedula;
    private boolean cine;
    private boolean deportes;
    private boolean musica;
    private boolean viajes;
    private boolean lectura;
    private boolean cocina;
    private boolean fotografia;
    private boolean videojuegos;
    private boolean teatro;
    private boolean baile;

    public String getCedula() { return cedula; }
    public void setCedula(String cedula) { this.cedula = cedula; }

    public boolean isCine() { return cine; }
    public void setCine(boolean cine) { this.cine = cine; }

    public boolean isDeportes() { return deportes; }
    public void setDeportes(boolean deportes) { this.deportes = deportes; }

    public boolean isMusica() { return musica; }
    public void setMusica(boolean musica) { this.musica = musica; }

    public boolean isViajes() { return viajes; }
    public void setViajes(boolean viajes) { this.viajes = viajes; }

    public boolean isLectura() { return lectura; }
    public void setLectura(boolean lectura) { this.lectura = lectura; }

    public boolean isCocina() { return cocina; }
    public void setCocina(boolean cocina) { this.cocina = cocina; }

    public boolean isFotografia() { return fotografia; }
    public void setFotografia(boolean fotografia) { this.fotografia = fotografia; }

    public boolean isVideojuegos() { return videojuegos; }
    public void setVideojuegos(boolean videojuegos) { this.videojuegos = videojuegos; }

    public boolean isTeatro() { return teatro; }
    public void setTeatro(boolean teatro) { this.teatro = teatro; }

    public boolean isBaile() { return baile; }
    public void setBaile(boolean baile) { this.baile = baile; }
}