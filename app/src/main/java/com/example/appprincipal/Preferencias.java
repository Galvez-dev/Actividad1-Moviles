package com.example.appprincipal;

import java.io.Serializable;

public class Preferencias implements Serializable {
    private String cedula;
    private boolean musica_rock;
    private boolean musica_pop;
    private boolean comida_italiana;
    private boolean comida_japonesa;
    private boolean deporte_futbol;
    private boolean deporte_natacion;
    private boolean pelicula_accion;
    private boolean pelicula_comedia;
    private boolean viaje_playa;
    private boolean viaje_montana;

    public String getCedula() { return cedula; }
    public void setCedula(String cedula) { this.cedula = cedula; }

    public boolean isMusicaRock() { return musica_rock; }
    public void setMusicaRock(boolean musica_rock) { this.musica_rock = musica_rock; }

    public boolean isMusicaPop() { return musica_pop; }
    public void setMusicaPop(boolean musica_pop) { this.musica_pop = musica_pop; }

    public boolean isComidaItaliana() { return comida_italiana; }
    public void setComidaItaliana(boolean comida_italiana) { this.comida_italiana = comida_italiana; }

    public boolean isComidaJaponesa() { return comida_japonesa; }
    public void setComidaJaponesa(boolean comida_japonesa) { this.comida_japonesa = comida_japonesa; }

    public boolean isDeporteFutbol() { return deporte_futbol; }
    public void setDeporteFutbol(boolean deporte_futbol) { this.deporte_futbol = deporte_futbol; }

    public boolean isDeporteNatacion() { return deporte_natacion; }
    public void setDeporteNatacion(boolean deporte_natacion) { this.deporte_natacion = deporte_natacion; }

    public boolean isPeliculaAccion() { return pelicula_accion; }
    public void setPeliculaAccion(boolean pelicula_accion) { this.pelicula_accion = pelicula_accion; }

    public boolean isPeliculaComedia() { return pelicula_comedia; }
    public void setPeliculaComedia(boolean pelicula_comedia) { this.pelicula_comedia = pelicula_comedia; }

    public boolean isViajePlaya() { return viaje_playa; }
    public void setViajePlaya(boolean viaje_playa) { this.viaje_playa = viaje_playa; }

    public boolean isViajeMontana() { return viaje_montana; }
    public void setViajeMontana(boolean viaje_montana) { this.viaje_montana = viaje_montana; }
}