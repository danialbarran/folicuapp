package es.folicuapp.interfaz;

import es.folicuapp.datos.CicloDAO;
import es.folicuapp.datos.FoliculoDAO;
import es.folicuapp.datos.VisitaDAO;
import es.folicuapp.modelo.Ciclo;
import es.folicuapp.modelo.Foliculo;
import es.folicuapp.modelo.Visita;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class VentanaVisita extends JFrame {

    private JComboBox<String> comboDia;
    private JTextField txtFecha;

    private JTextArea txtMedicacion;
    private JTextArea txtObservaciones;

    private JTextField txtMedida1;
    private JTextField txtMedida2;

    private JComboBox<String> comboLado;

    private DefaultListModel<String> modeloLista;
    private JList<String> listaFoliculos;

    private List<Foliculo> foliculos;

    private JButton btnAñadirFoliculo;
    private JButton btnBorrarFoliculo;
    private JButton btnGuardarVisita;

    private int idCiclo;
    private int diaSugerido;

    private DateTimeFormatter formatoFecha = DateTimeFormatter.ofPattern("dd-MM-yyyy");

    private VentanaCiclo ventanaCiclo;

    public VentanaVisita(int idCiclo, VentanaCiclo ventanaCiclo, int diaSugerido) {
        this.idCiclo = idCiclo;
        this.ventanaCiclo = ventanaCiclo;
        this.diaSugerido = diaSugerido;

        setTitle("FolicuApp - Nueva visita");
        setSize(820, 520);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        foliculos = new ArrayList<>();

        crearInterfaz();

        setVisible(true);
    }

    private void crearInterfaz() {

        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        setContentPane(panel);

        JPanel panelArriba = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        panelArriba.setBorder(BorderFactory.createTitledBorder("Datos de la visita"));

        comboDia = new JComboBox<>();
        for (int i = 1; i <= 20; i++) {
            comboDia.addItem("D" + i);
        }

        if (diaSugerido < 1) diaSugerido = 1;
        if (diaSugerido > 20) diaSugerido = 20;
        comboDia.setSelectedItem("D" + diaSugerido);

        txtFecha = new JTextField(10);
        txtFecha.setText(LocalDate.now().format(formatoFecha));

        panelArriba.add(new JLabel("Día:"));
        panelArriba.add(comboDia);
        panelArriba.add(new JLabel("Fecha (dd-MM-yyyy):"));
        panelArriba.add(txtFecha);

        panel.add(panelArriba, BorderLayout.NORTH);

        JPanel panelCentro = new JPanel(new GridLayout(1, 2, 10, 10));

        JPanel panelTexto = new JPanel(new GridLayout(2, 1, 10, 10));
        panelTexto.setBorder(BorderFactory.createTitledBorder("Tratamiento"));

        JPanel panelMedicacion = new JPanel(new BorderLayout());
        panelMedicacion.setBorder(BorderFactory.createTitledBorder("Medicación"));
        txtMedicacion = new JTextArea(4, 20);
        panelMedicacion.add(new JScrollPane(txtMedicacion), BorderLayout.CENTER);

        JPanel panelObservaciones = new JPanel(new BorderLayout());
        panelObservaciones.setBorder(BorderFactory.createTitledBorder("Observaciones"));
        txtObservaciones = new JTextArea(4, 20);
        panelObservaciones.add(new JScrollPane(txtObservaciones), BorderLayout.CENTER);

        panelTexto.add(panelMedicacion);
        panelTexto.add(panelObservaciones);

        panelCentro.add(panelTexto);

        JPanel panelFoliculos = new JPanel(new BorderLayout(10, 10));
        panelFoliculos.setBorder(BorderFactory.createTitledBorder("Folículos"));

        JPanel panelForm = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));

        comboLado = new JComboBox<>(new String[]{"I", "D"});
        txtMedida1 = new JTextField(5);
        txtMedida2 = new JTextField(5);

        panelForm.add(new JLabel("Lado:"));
        panelForm.add(comboLado);
        panelForm.add(new JLabel("Medida 1:"));
        panelForm.add(txtMedida1);
        panelForm.add(new JLabel("Medida 2:"));
        panelForm.add(txtMedida2);

        btnAñadirFoliculo = new JButton("Añadir");
        btnBorrarFoliculo = new JButton("Borrar");

        panelForm.add(btnAñadirFoliculo);
        panelForm.add(btnBorrarFoliculo);

        panelFoliculos.add(panelForm, BorderLayout.NORTH);

        modeloLista = new DefaultListModel<>();
        listaFoliculos = new JList<>(modeloLista);

        panelFoliculos.add(new JScrollPane(listaFoliculos), BorderLayout.CENTER);

        panelCentro.add(panelFoliculos);

        panel.add(panelCentro, BorderLayout.CENTER);

        JPanel panelAbajo = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 5));
        btnGuardarVisita = new JButton("Guardar visita");
        panelAbajo.add(btnGuardarVisita);

        panel.add(panelAbajo, BorderLayout.SOUTH);

        btnAñadirFoliculo.addActionListener(e -> añadirFoliculo());
        btnBorrarFoliculo.addActionListener(e -> borrarFoliculo());
        btnGuardarVisita.addActionListener(e -> guardarVisita());
    }

    private void añadirFoliculo() {
        try {
            String lado = comboLado.getSelectedItem().toString();
            double m1 = Double.parseDouble(txtMedida1.getText().trim().replace(",", "."));
            double m2 = Double.parseDouble(txtMedida2.getText().trim().replace(",", "."));

            double media = (m1 + m2) / 2;

            Foliculo f = new Foliculo();
            f.setLado(lado);
            f.setMedida1(m1);
            f.setMedida2(m2);
            f.setMedia(media);

            foliculos.add(f);

            modeloLista.addElement(lado + " | " + m1 + " | " + m2 + " | " + String.format("%.2f", media));

            txtMedida1.setText("");
            txtMedida2.setText("");

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Revisa las medidas.", "Aviso", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void borrarFoliculo() {
        int idx = listaFoliculos.getSelectedIndex();
        if (idx >= 0) {
            foliculos.remove(idx);
            modeloLista.remove(idx);
        }
    }

    private void guardarVisita() {
        try {
            String fecha = txtFecha.getText().trim();
            if (fecha.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Introduce la fecha de la visita.", "Aviso", JOptionPane.WARNING_MESSAGE);
                return;
            }
            LocalDate.parse(fecha, formatoFecha);

            Visita v = new Visita();
            v.setIdCiclo(idCiclo);

            String diaTxt = comboDia.getSelectedItem().toString();
            v.setDia(Integer.parseInt(diaTxt.substring(1)));

            v.setFecha(fecha);
            v.setMedicacion(txtMedicacion.getText().trim());
            v.setObservaciones(txtObservaciones.getText().trim());

            int idVisita = VisitaDAO.insertar(v);

            for (Foliculo f : foliculos) {
                f.setIdVisita(idVisita);
                FoliculoDAO.insertar(f);
            }

            JOptionPane.showMessageDialog(this, "Visita guardada correctamente ✅", "OK", JOptionPane.INFORMATION_MESSAGE);

            if (ventanaCiclo != null) {
                ventanaCiclo.setVisible(true);
            }

            dispose();

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al guardar visita.\nRevisa la fecha (dd-MM-yyyy).", "Error", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        }
    }
}