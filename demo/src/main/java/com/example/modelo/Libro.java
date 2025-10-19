package com.example.modelo;

import java.io.Serializable;
import java.util.Objects;

public class Libro implements Serializable {
    private static int contador = 1;
    private final int id;
    private String titulo;
    private String autor;
    private String categoria;
    private boolean prestado;

    public Libro(String titulo, String autor, String categoria) {
        this.id = contador++;
        this.titulo = titulo;
        this.autor = autor;
        this.categoria = categoria;
        this.prestado = false;
    }

    public int getId() { return id; }
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    public String getAutor() { return autor; }
    public void setAutor(String autor) { this.autor = autor; }
    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }
    public boolean isPrestado() { return prestado; }
    public void setPrestado(boolean prestado) { this.prestado = prestado; }

    @Override
    public String toString() {
        return "[" + id + "] " + titulo + " - " + autor + " (" + categoria + ") " + (prestado ? "[PRESTADO]" : "[DISPONIBLE]");
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        Libro libro = (Libro) o;
        return id == libro.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
