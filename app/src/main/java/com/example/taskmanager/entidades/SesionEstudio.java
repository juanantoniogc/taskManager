package com.example.taskmanager.entidades;
public class SesionEstudio {
    private int idSesion;
    private String fecha;
    private String resumen;
    private int duracion;
    public SesionEstudio(int idSesion, String fecha, String resumen, int duracion) {
        this.idSesion = idSesion;
        this.fecha = fecha;
        this.resumen = resumen;
        this.duracion = duracion;
    }
    public SesionEstudio() {}
    public int getId() {
        return idSesion;
    }
    public void setId(int idSesion) {
        this.idSesion = idSesion;
    }
    public String getFecha() {
        return fecha;
    }
    public void setFecha(String fecha) {
        this.fecha = fecha;
    }
    public String getResumen() {
        return resumen;
    }
    public void setResumen(String resumen) {
        this.resumen = resumen;
    }
    public int getDuracion() {
        return duracion;
    }
    public void setDuracion(int duracion) {
        this.duracion = duracion;
    }
}