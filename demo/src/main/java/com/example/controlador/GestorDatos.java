package com.example.controlador;

import com.example.modelo.Libro;
import com.example.modelo.Usuario;
import com.example.modelo.Prestamo;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * GestorDatos: singleton que almacena en memoria listas de libros, usuarios y prestamos.
 * En futuras versiones se puede reemplazar por persistencia en base de datos.
 */
public class GestorDatos {
    private static GestorDatos instance;

    private final List<Libro> libros;
    private final List<Usuario> usuarios;
    private final List<Prestamo> prestamos;

    private GestorDatos() {
        this.libros = new ArrayList<>();
        this.usuarios = new ArrayList<>();
        this.prestamos = new ArrayList<>();
        cargarDatosDemo();
    }

    public static synchronized GestorDatos getInstance() {
        if (instance == null) instance = new GestorDatos();
        return instance;
    }

    private void cargarDatosDemo() {
        // usuarios de ejemplo
        usuarios.add(new Usuario("Admin Principal", "admin@colegio.edu", "admin", Usuario.Rol.ADMIN));
        usuarios.add(new Usuario("Profesor Juan", "juan@colegio.edu", "prof", Usuario.Rol.PROFESOR));
        usuarios.add(new Usuario("Estudiante Ana", "ana@colegio.edu", "alumno", Usuario.Rol.ALUMNO));

        // libros de ejemplo
        libros.add(new Libro("Programación en Java", "Autor A", "Informática"));
        libros.add(new Libro("Matemáticas Básicas", "Autor B", "Matemáticas"));
        libros.add(new Libro("Historia de Colombia", "Autor C", "Historia"));
    }

    // ---------- LIBROS ----------
    public List<Libro> getLibros() {
        return new ArrayList<>(libros);
    }

    public void agregarLibro(Libro libro) {
        libros.add(libro);
    }

    public Optional<Libro> obtenerLibroPorId(int id) {
        return libros.stream().filter(l -> l.getId() == id).findFirst();
    }

    public List<Libro> buscarLibros(String texto) {
        String q = texto == null ? "" : texto.toLowerCase();
        return libros.stream()
                .filter(l -> l.getTitulo().toLowerCase().contains(q)
                          || l.getAutor().toLowerCase().contains(q)
                          || l.getCategoria().toLowerCase().contains(q))
                .collect(Collectors.toList());
    }

    // ---------- USUARIOS ----------
    public List<Usuario> getUsuarios() {
        return new ArrayList<>(usuarios);
    }

    public void agregarUsuario(Usuario u) {
        usuarios.add(u);
    }

    public Optional<Usuario> login(String email, String password) {
        return usuarios.stream()
                .filter(u -> u.getEmail().equalsIgnoreCase(email) && u.getPassword().equals(password))
                .findFirst();
    }

    // ---------- PRESTAMOS ----------
    public List<Prestamo> getPrestamos() { return new ArrayList<>(prestamos); }

    public boolean prestarLibro(Usuario usuario, Libro libro) {
        if (libro.isPrestado()) return false;
        libro.setPrestado(true);
        Prestamo p = new Prestamo(usuario, libro);
        prestamos.add(p);
        return true;
    }

    public boolean devolverLibro(Prestamo prestamo) {
        if (prestamo.getFechaDevolucion() != null) return false;
        prestamo.setFechaDevolucion(java.time.LocalDate.now());
        prestamo.getLibro().setPrestado(false);
        return true;
    }

    public List<Prestamo> prestamosActivos() {
        return prestamos.stream().filter(p -> p.getFechaDevolucion() == null).collect(Collectors.toList());
    }
}
