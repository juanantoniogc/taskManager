package com.example.taskmanager.entidades;
public class Asignatura {
    private int idAsignatura;
    private String nombre;
    private String descripcion;
    private String color;
    public Asignatura(int idAsignatura, String nombre, String descripcion, String color) {
        this.idAsignatura = idAsignatura;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.color = color;
    }
    public Asignatura() {}
    public int getId() {
        return idAsignatura;
    }
    public void setId(int idAsignatura) {
        this.idAsignatura = idAsignatura;
    }
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public String getDescripcion() {
        return descripcion;
    }
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
    public String getColor() {
        return color;
    }
    public void setColor(String color) {
        this.color = color;
    }
}