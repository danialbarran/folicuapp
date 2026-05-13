package es.folicuapp.interfaz;

import es.folicuapp.datos.GeneradorNHC;
import es.folicuapp.datos.PacienteDAO;
import es.folicuapp.modelo.Paciente;

import javax.swing.*;
import java.awt.*;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;

public class VentanaAltaPaciente extends JFrame {


    private JTextField txtNombre;
    private JTextField txtApellido1;
    private JTextField txtApellido2;
    private JTextField txtDni;
    private JTextField txtFechaNac;
    private JTextField txtAltura;
    private JTextField txtPeso;


    private JLabel lblEdadValor;
    private JLabel lblImcValor;


    private JButton btnGuardar;


    private DateTimeFormatter formatoFecha = DateTimeFormatter.ofPattern("dd-MM-yyyy");

    public VentanaAltaPaciente() {
        setTitle("FolicuApp - Alta de paciente");
        setSize(820, 420);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        crearInterfaz();
        setVisible(true);
    }

    private void crearInterfaz() {

        JPanel panelPrincipal = new JPanel(new BorderLayout(12, 12));
        panelPrincipal.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));


        JPanel panelCentro = new JPanel(new GridLayout(1, 2, 12, 12));

        JPanel panelFormulario = crearPanelFormulario();
        JPanel panelCalculos = crearPanelCalculos();

        panelCentro.add(panelFormulario);
        panelCentro.add(panelCalculos);

        panelPrincipal.add(panelCentro, BorderLayout.CENTER);


        btnGuardar = new JButton("Guardar paciente");
        panelPrincipal.add(btnGuardar, BorderLayout.SOUTH);

        setContentPane(panelPrincipal);


        txtFechaNac.addFocusListener(new FocusAdapter() {
            @Override
            public void focusLost(FocusEvent e) {
                actualizarEdad();
            }
        });

        txtAltura.addFocusListener(new FocusAdapter() {
            @Override
            public void focusLost(FocusEvent e) {
                actualizarImc();
            }
        });

        txtPeso.addFocusListener(new FocusAdapter() {
            @Override
            public void focusLost(FocusEvent e) {
                actualizarImc();
            }
        });


        btnGuardar.addActionListener(e -> guardarPaciente());
    }

    private JPanel crearPanelFormulario() {
        JPanel p = new JPanel(new GridBagLayout());
        p.setBorder(BorderFactory.createTitledBorder("Datos de paciente"));

        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(6, 6, 6, 6);
        c.fill = GridBagConstraints.HORIZONTAL;

        txtNombre = new JTextField();
        txtApellido1 = new JTextField();
        txtApellido2 = new JTextField();
        txtDni = new JTextField();
        txtFechaNac = new JTextField();
        txtAltura = new JTextField();
        txtPeso = new JTextField();

        int y = 0;

        addFila(p, c, y++, "Nombre:", txtNombre);
        addFila(p, c, y++, "Primer apellido:", txtApellido1);
        addFila(p, c, y++, "Segundo apellido:", txtApellido2);
        addFila(p, c, y++, "DNI:", txtDni);
        addFila(p, c, y++, "Fecha nacimiento (dd-MM-yyyy):", txtFechaNac);
        addFila(p, c, y++, "Altura (cm):", txtAltura);
        addFila(p, c, y++, "Peso (kg):", txtPeso);

        return p;
    }

    private void addFila(JPanel p, GridBagConstraints c, int y, String etiqueta, JComponent campo) {
        c.gridx = 0;
        c.gridy = y;
        c.weightx = 0.35;
        p.add(new JLabel(etiqueta), c);

        c.gridx = 1;
        c.gridy = y;
        c.weightx = 0.65;
        p.add(campo, c);
    }

    private JPanel crearPanelCalculos() {
        JPanel p = new JPanel(new GridBagLayout());
        p.setBorder(BorderFactory.createTitledBorder("Cálculos"));

        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(10, 10, 10, 10);
        c.anchor = GridBagConstraints.WEST;

        lblEdadValor = new JLabel("-");
        lblImcValor = new JLabel("-");


        Font f = lblEdadValor.getFont().deriveFont(Font.BOLD, 18f);
        lblEdadValor.setFont(f);
        lblImcValor.setFont(f);


        c.gridx = 0; c.gridy = 0;
        p.add(new JLabel("Edad:"), c);

        c.gridx = 1; c.gridy = 0;
        p.add(lblEdadValor, c);


        c.gridx = 0; c.gridy = 1;
        p.add(new JLabel("IMC:"), c);

        c.gridx = 1; c.gridy = 1;
        p.add(lblImcValor, c);


        c.gridx = 0; c.gridy = 2;
        c.weighty = 1;
        p.add(new JLabel(""), c);

        return p;
    }

    private void actualizarEdad() {
        try {
            String fecha = txtFechaNac.getText().trim();
            if (fecha.length() == 0) {
                lblEdadValor.setText("-");
                return;
            }


            LocalDate nac = LocalDate.parse(fecha, formatoFecha);
            int edad = Period.between(nac, LocalDate.now()).getYears();
            if (edad < 0) edad = 0;

            lblEdadValor.setText(String.valueOf(edad));
        } catch (Exception ex) {
            lblEdadValor.setText("Error");
        }
    }

    private void actualizarImc() {
        try {
            String alturaTxt = txtAltura.getText().trim();
            String pesoTxt = txtPeso.getText().trim();

            if (alturaTxt.length() == 0 || pesoTxt.length() == 0) {
                lblImcValor.setText("-");
                return;
            }

            double alturaCm = Double.parseDouble(alturaTxt.replace(",", "."));
            double pesoKg = Double.parseDouble(pesoTxt.replace(",", "."));

            double alturaM = alturaCm / 100.0;
            if (alturaM <= 0) {
                lblImcValor.setText("Error");
                return;
            }

            double imc = pesoKg / (alturaM * alturaM);


            lblImcValor.setText(String.format("%.2f", imc).replace(".", ","));

        } catch (Exception ex) {
            lblImcValor.setText("Error");
        }
    }

    private void guardarPaciente() {
        try {

            if (txtNombre.getText().trim().isEmpty() ||
                    txtApellido1.getText().trim().isEmpty() ||
                    txtApellido2.getText().trim().isEmpty() ||
                    txtDni.getText().trim().isEmpty() ||
                    txtFechaNac.getText().trim().isEmpty() ||
                    txtAltura.getText().trim().isEmpty() ||
                    txtPeso.getText().trim().isEmpty()) {

                JOptionPane.showMessageDialog(this,
                        "Rellena todos los campos obligatorios.",
                        "Aviso",
                        JOptionPane.WARNING_MESSAGE);
                return;
            }


            LocalDate.parse(txtFechaNac.getText().trim(), formatoFecha);

            Paciente p = new Paciente();
            p.setNombre(txtNombre.getText().trim());
            p.setApellido1(txtApellido1.getText().trim());
            p.setApellido2(txtApellido2.getText().trim());
            p.setDni(txtDni.getText().trim());


            p.setFechaNacimiento(txtFechaNac.getText().trim());

            p.setAlturaCm(Double.parseDouble(txtAltura.getText().trim().replace(",", ".")));
            p.setPesoKg(Double.parseDouble(txtPeso.getText().trim().replace(",", ".")));


            String nhc = GeneradorNHC.generar(p.getNombre(), p.getApellido1(), p.getApellido2());
            p.setNhc(nhc);


            PacienteDAO.insertar(p);

            JOptionPane.showMessageDialog(this,
                    "Paciente guardado correctamente.\nNHC: " + nhc,
                    "OK",
                    JOptionPane.INFORMATION_MESSAGE);

            limpiarFormulario();

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                    "Error al guardar paciente.\nRevisa la fecha (dd-MM-yyyy) y los números.\n" + ex.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        }
    }

    private void limpiarFormulario() {
        txtNombre.setText("");
        txtApellido1.setText("");
        txtApellido2.setText("");
        txtDni.setText("");
        txtFechaNac.setText("");
        txtAltura.setText("");
        txtPeso.setText("");

        lblEdadValor.setText("-");
        lblImcValor.setText("-");
    }
}
