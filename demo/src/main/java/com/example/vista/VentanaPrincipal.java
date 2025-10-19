package com.example.vista;
import com.example.controlador.GestorDatos;
import com.example.modelo.Usuario;  
import com.example.modelo.Libro;  
import com.example.modelo.Prestamo;  


import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.format.DateTimeFormatter;
import java.util.List;

/**
 * Ventana principal con pestañas: Libros, Usuarios, Préstamos
 */
public class VentanaPrincipal extends JFrame {
    private final Usuario usuarioLogueado;
    private final GestorDatos gestor = GestorDatos.getInstance();

    private final DefaultTableModel modelLibros = new DefaultTableModel(new Object[]{"ID","Título","Autor","Categoría","Estado"},0) {
        @Override public boolean isCellEditable(int row, int col) { return false; }
    };

    private final DefaultTableModel modelPrestamos = new DefaultTableModel(new Object[]{"ID","Libro","Usuario","Fecha Préstamo","Fecha Devolución"},0) {
        @Override public boolean isCellEditable(int row, int col) { return false; }
    };

    public VentanaPrincipal(Usuario usuario) {
        this.usuarioLogueado = usuario;
        setTitle("Biblioteca - Usuario: " + usuario.getNombre() + " (" + usuario.getRol() + ")");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 520);
        setLocationRelativeTo(null);
        initUI();
        cargarTablas();
    }

    private void initUI() {
        JTabbedPane tabs = new JTabbedPane();

        // --- LIBROS TAB ---
        JPanel panelLibros = new JPanel(new BorderLayout(8,8));
        JTable tablaLibros = new JTable(modelLibros);
        panelLibros.add(new JScrollPane(tablaLibros), BorderLayout.CENTER);

        JPanel controlsLibros = new JPanel();
        JTextField txtBuscar = new JTextField(20);
        JButton btnBuscar = new JButton("Buscar");
        JButton btnAgregarLibro = new JButton("Agregar libro");
        JButton btnPrestar = new JButton("Prestar");
        JButton btnDevolver = new JButton("Devolver");
        controlsLibros.add(new JLabel("Buscar:"));
        controlsLibros.add(txtBuscar);
        controlsLibros.add(btnBuscar);
        controlsLibros.add(btnAgregarLibro);
        controlsLibros.add(btnPrestar);
        controlsLibros.add(btnDevolver);
        panelLibros.add(controlsLibros, BorderLayout.NORTH);

        btnBuscar.addActionListener(e -> {
            String q = txtBuscar.getText().trim();
            List<Libro> encontrados = gestor.buscarLibros(q);
            cargarLibros(encontrados);
        });

        btnAgregarLibro.addActionListener(e -> {
            if (usuarioLogueado.getRol() != Usuario.Rol.ADMIN) {
                JOptionPane.showMessageDialog(this, "Sólo administradores pueden agregar libros.");
                return;
            }
            JTextField titulo = new JTextField();
            JTextField autor = new JTextField();
            JTextField categoria = new JTextField();
            Object[] fields = {"Título:", titulo, "Autor:", autor, "Categoría:", categoria};
            int res = JOptionPane.showConfirmDialog(this, fields, "Agregar libro", JOptionPane.OK_CANCEL_OPTION);
            if (res == JOptionPane.OK_OPTION) {
                Libro l = new Libro(titulo.getText(), autor.getText(), categoria.getText());
                gestor.agregarLibro(l);
                cargarLibros(gestor.getLibros());
            }
        });

        btnPrestar.addActionListener(e -> {
            int row = tablaLibros.getSelectedRow();
            if (row == -1) { JOptionPane.showMessageDialog(this,"Seleccione un libro."); return; }
            int id = (int) modelLibros.getValueAt(row, 0);
            gestor.obtenerLibroPorId(id).ifPresent(libro -> {
                if (libro.isPrestado()) {
                    JOptionPane.showMessageDialog(this, "Libro ya está prestado.");
                } else {
                    boolean ok = gestor.prestarLibro(usuarioLogueado, libro);
                    if (ok) {
                        JOptionPane.showMessageDialog(this, "Préstamo registrado.");
                        cargarTablas();
                    }
                }
            });
        });

        btnDevolver.addActionListener(e -> {
            int row = tablaLibros.getSelectedRow();
            if (row == -1) { JOptionPane.showMessageDialog(this,"Seleccione un libro."); return; }
            int id = (int) modelLibros.getValueAt(row, 0);
            // buscar préstamo activo del libro
            List<Prestamo> activos = gestor.prestamosActivos();
            Prestamo encontrado = activos.stream().filter(p -> p.getLibro().getId() == id).findFirst().orElse(null);
            if (encontrado == null) {
                JOptionPane.showMessageDialog(this, "No hay préstamo activo para ese libro.");
            } else {
                gestor.devolverLibro(encontrado);
                JOptionPane.showMessageDialog(this, "Devolución registrada.");
                cargarTablas();
            }
        });

        // --- USUARIOS TAB ---
        JPanel panelUsuarios = new JPanel(new BorderLayout());
        DefaultListModel<String> listUsersModel = new DefaultListModel<>();
        JList<String> listUsers = new JList<>(listUsersModel);
        panelUsuarios.add(new JScrollPane(listUsers), BorderLayout.CENTER);
        JPanel controlsUsers = new JPanel();
        JButton btnAgregarUsuario = new JButton("Agregar usuario");
        controlsUsers.add(btnAgregarUsuario);
        panelUsuarios.add(controlsUsers, BorderLayout.NORTH);

        btnAgregarUsuario.addActionListener(e -> {
            if (usuarioLogueado.getRol() != Usuario.Rol.ADMIN) {
                JOptionPane.showMessageDialog(this, "Sólo administradores pueden agregar usuarios.");
                return;
            }
            JTextField nombre = new JTextField();
            JTextField email = new JTextField();
            JTextField pass = new JTextField();
            String[] roles = {"ADMIN","PROFESOR","ALUMNO"};
            JComboBox<String> cbRol = new JComboBox<>(roles);
            Object[] fields = {"Nombre:", nombre, "Email:", email, "Contraseña:", pass, "Rol:", cbRol};
            int res = JOptionPane.showConfirmDialog(this, fields, "Agregar usuario", JOptionPane.OK_CANCEL_OPTION);
            if (res == JOptionPane.OK_OPTION) {
                Usuario.Rol rol = Usuario.Rol.valueOf(cbRol.getSelectedItem().toString());
                Usuario u = new Usuario(nombre.getText(), email.getText(), pass.getText(), rol);
                gestor.agregarUsuario(u);
                cargarUsuarios(listUsersModel);
            }
        });

        // --- PRESTAMOS TAB ---
        JPanel panelPrestamos = new JPanel(new BorderLayout());
        JTable tablaPrestamos = new JTable(modelPrestamos);
        panelPrestamos.add(new JScrollPane(tablaPrestamos), BorderLayout.CENTER);
        JPanel pPrestControls = new JPanel();
        JButton btnRefreshPrest = new JButton("Actualizar");
        pPrestControls.add(btnRefreshPrest);
        panelPrestamos.add(pPrestControls, BorderLayout.NORTH);

        btnRefreshPrest.addActionListener(e -> cargarPrestamos());

        // Add tabs
        tabs.addTab("Libros", panelLibros);
        tabs.addTab("Usuarios", panelUsuarios);
        tabs.addTab("Préstamos", panelPrestamos);

        add(tabs, BorderLayout.CENTER);

        // footer
        JButton btnCerrar = new JButton("Cerrar sesión");
        btnCerrar.addActionListener(e -> {
            SwingUtilities.invokeLater(() -> {
                VentanaDeInicio vi = new VentanaDeInicio();
                vi.setVisible(true);
                this.dispose();
            });
        });
        JPanel footer = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        footer.add(new JLabel("Rol: " + usuarioLogueado.getRol()));
        footer.add(btnCerrar);
        add(footer, BorderLayout.SOUTH);

        // inicializaciones de listas
        cargarLibros(gestor.getLibros());
        cargarUsuarios(listUsersModel);
        cargarPrestamos();
    }

    private void cargarLibros(List<Libro> lista) {
        modelLibros.setRowCount(0);
        for (Libro l : lista) {
            modelLibros.addRow(new Object[]{l.getId(), l.getTitulo(), l.getAutor(), l.getCategoria(), l.isPrestado() ? "PRESTADO" : "DISPONIBLE"});
        }
    }

    private void cargarUsuarios(DefaultListModel<String> listModel) {
        listModel.clear();
        for (Usuario u : gestor.getUsuarios()) {
            listModel.addElement(u.toString());
        }
    }

    private void cargarPrestamos() {
        modelPrestamos.setRowCount(0);
        DateTimeFormatter f = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        for (Prestamo p : gestor.getPrestamos()) {
            modelPrestamos.addRow(new Object[]{
                p.getIdPrestamo(),
                p.getLibro().getTitulo(),
                p.getUsuario().getNombre(),
                p.getFechaPrestamo().format(f),
                p.getFechaDevolucion() == null ? "" : p.getFechaDevolucion().format(f)
            });
        }
    }

    private void cargarTablas() {
        cargarLibros(gestor.getLibros());
        cargarPrestamos();
    }
}

