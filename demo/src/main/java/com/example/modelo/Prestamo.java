package com.example.modelo;


import java.time.LocalDate;

public class Prestamo {
    private final int idPrestamo;
    private static int contador = 1;
    private Usuario usuario;
    private Libro libro;
    private LocalDate fechaPrestamo;
    private LocalDate fechaDevolucion; // puede ser null hasta que se devuelva

    public Prestamo(Usuario usuario, Libro libro) {
        this.idPrestamo = contador++;
        this.usuario = usuario;
        this.libro = libro;
        this.fechaPrestamo = LocalDate.now();
        this.fechaDevolucion = null;
    }

    public int getIdPrestamo() { return idPrestamo; }
    public Usuario getUsuario() { return usuario; }
    public Libro getLibro() { return libro; }
    public LocalDate getFechaPrestamo() { return fechaPrestamo; }
    public LocalDate getFechaDevolucion() { return fechaDevolucion; }
    public void setFechaDevolucion(LocalDate fechaDevolucion) { this.fechaDevolucion = fechaDevolucion; }

    @Override
    public String toString() {
        return "Prestamo{" + idPrestamo + ", libro=" + libro.getTitulo() + ", usuario=" + usuario.getNombre() +
                ", fechaPrestamo=" + fechaPrestamo +
                (fechaDevolucion != null ? ", devuelto=" + fechaDevolucion : ", NO DEVUELTO") + "}";
    }
}

