package com.ganan.taller.Model;

import com.ganan.taller.Model.Costo;

public class Artista {

    private int identificacion;
    private String nombres;
    private String apellidos;
    private String generoArtistico;
    private Costo costos;

    public Artista(int identificacion, String nombres,
                   String apellidos, String generoArtistico) {

        this.identificacion = identificacion;
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.generoArtistico = generoArtistico;
        this.costos = new Costo();
    }

    public int getIdentificacion() {
        return identificacion;
    }

    public void setIdentificacion(int identificacion) {
        this.identificacion = identificacion;
    }

    public String getNombres() {
        return nombres;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public String getGeneroArtistico() {
        return generoArtistico;
    }

    public void setGeneroArtistico(String generoArtistico) {
        this.generoArtistico = generoArtistico;
    }

    public Costo getCostos() {
        return costos;
    }

    public void setCostos(Costo costos) {
        this.costos = costos;
    }

    
}