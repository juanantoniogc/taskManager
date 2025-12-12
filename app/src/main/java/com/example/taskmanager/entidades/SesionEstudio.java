package com.example.taskmanager.entidades;

public class SesionEstudio {
    private int idSesion;
    private String fecha;
    private String resumen;
    private int duracion;
    private int idUsuario;
    private int idTarea;

    public SesionEstudio(int idSesion, String fecha, String resumen, int duracion, int idUsuario, int idTarea) {
        this.idSesion = idSesion;
        this.fecha = fecha;
        this.resumen = resumen;
        this.duracion = duracion;
        this.idUsuario = idUsuario;
        this.idTarea = idTarea;
    }

    public int getIdSesion() {
        return idSesion;
    }

    public void setIdSesion(int idSesion) {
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

    public int getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }

    public int getIdTarea() {
        return idTarea;
    }

    public void setIdTarea(int idTarea) {
        this.idTarea = idTarea;
    }
}
