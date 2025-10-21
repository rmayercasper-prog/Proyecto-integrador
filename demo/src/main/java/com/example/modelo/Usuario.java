package com.example.modelo;


import java.io.Serializable;
import java.util.Objects;

public class Usuario implements Serializable {
    public enum Rol { ADMIN, PROFESOR, ALUMNO }

    private static int contador = 1;
    private final int id;
    private String nombre;
    private String email;
    private String password;
    private Rol rol;

    public Usuario(String nombre, String email, String password, Rol rol) {
        this.id = contador++;
        this.nombre = nombre;
        this.email = email;
        this.password = password;
        this.rol = rol;
    }

    public int getId() {
         return id; }

    public String getNombre() { 
        return nombre; }

    public void setNombre(String nombre) {
         this.nombre = nombre; }

    public String getEmail() {
         return email; }

    public void setEmail(String email) { 
        this.email = email; }

    public String getPassword() { 
        return password; }

    public void setPassword(String password) { 
        this.password = password; }

    public Rol getRol() {
         return rol; }

    public void setRol(Rol rol) { 
        this.rol = rol; }

    @Override
    public String toString() {
        return "[" + id + "] " + nombre + " <" + email + "> - " + rol;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        Usuario usuario = (Usuario) o;
        return id == usuario.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}

