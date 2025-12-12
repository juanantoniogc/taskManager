package com.example.taskmanager.entidades;

public class Usuario {
    private int idUsuario;
    private String nombre;
    private String email;
    private int imagen;

    public Usuario(int idUsuario, String nombre, String email, int imagen) {
        this.idUsuario = idUsuario;
        this.nombre = nombre;
        this.email = email;
        this.imagen = imagen;
    }

    public Usuario() {

    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getImagen() {
        return imagen;
    }

    public void setImagen(int imagen) {
        this.imagen = imagen;
    }
}
