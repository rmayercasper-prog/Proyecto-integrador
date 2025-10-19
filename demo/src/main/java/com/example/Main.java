package com.example;

import javax.swing.SwingUtilities;
import com.example.vista.VentanaDeInicio;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            VentanaDeInicio vi = new VentanaDeInicio();
            vi.setVisible(true);
        });
    }
}
