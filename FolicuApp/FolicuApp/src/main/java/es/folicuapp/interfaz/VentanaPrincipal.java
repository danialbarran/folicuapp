package es.folicuapp.interfaz;

import javax.swing.*;
import java.awt.*;

public class VentanaPrincipal extends JFrame {

    public VentanaPrincipal() {
        setTitle("FolicuApp - Menú principal");
        setSize(520, 220);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        crearInterfaz();
        setVisible(true);
    }

    private void crearInterfaz() {

        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JLabel titulo = new JLabel("FolicuApp", SwingConstants.CENTER);
        titulo.setFont(new Font("SansSerif", Font.BOLD, 20));
        panel.add(titulo, BorderLayout.NORTH);

        JPanel panelBotones = new JPanel(new GridLayout(2, 1, 10, 10));

        JButton btnAltaPaciente = new JButton("Alta de paciente");
        JButton btnCiclo = new JButton("Ciclo / Visitas / Informe");

        panelBotones.add(btnAltaPaciente);
        panelBotones.add(btnCiclo);

        panel.add(panelBotones, BorderLayout.CENTER);

        setContentPane(panel);

        btnAltaPaciente.addActionListener(e -> {
            VentanaAltaPaciente vap = new VentanaAltaPaciente();
            vap.setVisible(true);
        });

        btnCiclo.addActionListener(e -> {
            VentanaCiclo vc = new VentanaCiclo();
            vc.setVisible(true);
        });
    }
}