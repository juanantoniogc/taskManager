package com.example.taskmanager.entidades;
public class Tarea {
    private int idTarea;
    private String titulo;
    private String estado;
    private String fechaLimite;
    public Tarea(int idTarea, String titulo, String estado, String fechaLimite) {
        this.idTarea = idTarea;
        this.titulo = titulo;
        this.estado = estado;
        this.fechaLimite = fechaLimite;
    }
    public Tarea() {}
    public int getId() {
        return idTarea;
    }
    public void setId(int idTarea) {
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
}