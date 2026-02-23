/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tecladoqwerty;

/**
 *
 * @author javie
 */
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class TecladoQwerty extends JFrame {

    private JTextArea pantalla;
    private JPanel panelTeclado;

    // Distribución por filas (solo letras y números)
    private final String[][] teclas = {
        {"1", "2", "3", "4", "5", "6", "7", "8", "9", "0"},
        {"Q", "W", "E", "R", "T", "Y", "U", "I", "O", "P"},
        {"A", "S", "D", "F", "G", "H", "J", "K", "L"},
        {"Z", "X", "C", "V", "B", "N", "M"}
    };

    public TecladoQwerty() {
        setTitle("Teclado Virtual QWERTY");
        setSize(800, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        // 1. Pantalla de texto
        pantalla = new JTextArea(5, 20);
        pantalla.setFont(new Font("Monospaced", Font.PLAIN, 18));
        add(new JScrollPane(pantalla), BorderLayout.NORTH);

        // 2. Panel principal del teclado
        panelTeclado = new JPanel();
        panelTeclado.setLayout(new GridLayout(4, 1, 5, 5)); // 4 filas

        for (String[] fila : teclas) {
            JPanel panelFila = new JPanel(new FlowLayout(FlowLayout.CENTER));
            for (String tecla : fila) {
                JButton boton = new JButton(tecla);
                boton.setPreferredSize(new Dimension(60, 50));
                
                // Evento al hacer clic
                boton.addActionListener(e -> {
                    pantalla.append(tecla);
                });
                
                panelFila.add(boton);
            }
            panelTeclado.add(panelFila);
        }

        add(panelTeclado, BorderLayout.CENTER);
        setLocationRelativeTo(null);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new TecladoQwerty().setVisible(true);
        });
    }
}
