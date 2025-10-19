package com.example.vista;

import com.example.controlador.GestorDatos;
import com.example.modelo.Usuario;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

/**
 * Ventana simple de inicio de sesión.
 */
public class VentanaDeInicio extends JFrame {
    private final JTextField txtEmail = new JTextField(20);
    private final JPasswordField txtPassword = new JPasswordField(20);

    public VentanaDeInicio() {
        setTitle("Biblioteca - Iniciar sesión");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(420, 220);
        setLocationRelativeTo(null);
        initUI();
    }

    private void initUI() {
        JPanel main = new JPanel(new BorderLayout(10,10));
        JPanel form = new JPanel(new GridLayout(3,2,6,6));
        form.setBorder(BorderFactory.createEmptyBorder(12,12,12,12));

        form.add(new JLabel("Email:"));
        form.add(txtEmail);
        form.add(new JLabel("Contraseña:"));
        form.add(txtPassword);

        JButton btnLogin = new JButton("Entrar");
        JButton btnSalir = new JButton("Salir");

        JPanel buttons = new JPanel();
        buttons.add(btnLogin);
        buttons.add(btnSalir);

        main.add(form, BorderLayout.CENTER);
        main.add(buttons, BorderLayout.SOUTH);
        add(main);

        btnLogin.addActionListener(this::onLogin);
        btnSalir.addActionListener(e -> System.exit(0));
    }

    private void onLogin(ActionEvent e) {
        String email = txtEmail.getText().trim();
        String pass = new String(txtPassword.getPassword());

        GestorDatos gestor = GestorDatos.getInstance();
        java.util.Optional<Usuario> opt = gestor.login(email, pass);

        if (opt.isPresent()) {
            Usuario u = opt.get();
            SwingUtilities.invokeLater(() -> {
                VentanaPrincipal vp = new VentanaPrincipal(u);
                vp.setVisible(true);
                this.dispose();
            });
        } else {
            JOptionPane.showMessageDialog(this, "Credenciales inválidas.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}

