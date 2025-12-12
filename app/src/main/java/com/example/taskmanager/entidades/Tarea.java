package com.example.taskmanager.entidades;

public class Tarea {
    private int idTarea;
    private String titulo;
    private String estado;
    private String fechaLimite;
    private int idAsignatura;
    private int idUsuario;

    public Tarea(int idTarea, String titulo, String estado, String fechaLimite, int idAsignatura, int idUsuario) {
        this.idTarea = idTarea;
        this.titulo = titulo;
        this.estado = estado;
        this.fechaLimite = fechaLimite;
        this.idAsignatura = idAsignatura;
        this.idUsuario = idUsuario;
    }

    public int getIdTarea() {
        return idTarea;
    }

    public void setIdTarea(int idTarea) {
        this.idTarea = idTarea;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getFechaLimite() {
        return fechaLimite;
    }

    public void setFechaLimite(String fechaLimite) {
        this.fechaLimite = fechaLimite;
    }

    public int getIdAsignatura() {
        return idAsignatura;
    }

    public void setIdAsignatura(int idAsignatura) {
        this.idAsignatura = idAsignatura;
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }
}
