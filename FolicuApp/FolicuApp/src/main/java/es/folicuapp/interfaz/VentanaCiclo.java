package es.folicuapp.interfaz;

import es.folicuapp.datos.CicloDAO;
import es.folicuapp.datos.FoliculoDAO;
import es.folicuapp.datos.PacienteDAO;
import es.folicuapp.datos.VisitaDAO;
import es.folicuapp.modelo.Ciclo;
import es.folicuapp.modelo.Foliculo;
import es.folicuapp.modelo.Paciente;
import es.folicuapp.modelo.Visita;
import es.folicuapp.util.GeneradorInformePDF;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class VentanaCiclo extends JFrame {

    private JTextField txtDniBuscar;
    private JButton btnBuscar;

    private JLabel lblNHC;
    private JLabel lblNombre;
    private JLabel lblFechaNac;
    private JLabel lblAltura;
    private JLabel lblPeso;

    private JTextField txtFechaInicio;
    private JButton btnCrearCiclo;

    private JButton btnNuevaVisita;

    private JLabel lblCicloActivo;
    private JTextField txtFechaFin;
    private JLabel lblFechaPuncion;
    private JButton btnFinalizar;

    private JButton btnInformePdf;

    private Paciente pacienteEncontrado;

    private final DateTimeFormatter formatoFecha = DateTimeFormatter.ofPattern("dd-MM-yyyy");

    private int idCicloActivo = 0;
    private int diaSugerido = 1;

    public VentanaCiclo() {
        setTitle("FolicuApp - Ciclo de estimulación");
        setSize(920, 540);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        crearInterfaz();
        setVisible(true);
    }

    private void crearInterfaz() {

        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        setContentPane(panel);

        JPanel panelBuscar = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        panelBuscar.setBorder(BorderFactory.createTitledBorder("Buscar paciente"));

        txtDniBuscar = new JTextField(12);
        btnBuscar = new JButton("Buscar");

        panelBuscar.add(new JLabel("DNI:"));
        panelBuscar.add(txtDniBuscar);
        panelBuscar.add(btnBuscar);

        panel.add(panelBuscar, BorderLayout.NORTH);

        JPanel panelDatos = new JPanel(new GridLayout(5, 2, 8, 8));
        panelDatos.setBorder(BorderFactory.createTitledBorder("Datos del paciente"));

        lblNHC = new JLabel("-");
        lblNombre = new JLabel("-");
        lblFechaNac = new JLabel("-");
        lblAltura = new JLabel("-");
        lblPeso = new JLabel("-");

        panelDatos.add(new JLabel("NHC:"));
        panelDatos.add(lblNHC);

        panelDatos.add(new JLabel("Nombre completo:"));
        panelDatos.add(lblNombre);

        panelDatos.add(new JLabel("Fecha nacimiento:"));
        panelDatos.add(lblFechaNac);

        panelDatos.add(new JLabel("Altura (cm):"));
        panelDatos.add(lblAltura);

        panelDatos.add(new JLabel("Peso (kg):"));
        panelDatos.add(lblPeso);

        panel.add(panelDatos, BorderLayout.CENTER);

        JPanel panelAbajo = new JPanel(new GridLayout(4, 1, 10, 10));

        JPanel panelCrear = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        panelCrear.setBorder(BorderFactory.createTitledBorder("Crear ciclo"));

        txtFechaInicio = new JTextField(10);
        btnCrearCiclo = new JButton("Crear ciclo");

        panelCrear.add(new JLabel("Fecha inicio (dd-MM-yyyy):"));
        panelCrear.add(txtFechaInicio);
        panelCrear.add(btnCrearCiclo);

        JPanel panelVisitas = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        panelVisitas.setBorder(BorderFactory.createTitledBorder("Visitas"));

        btnNuevaVisita = new JButton("Nueva visita");
        btnNuevaVisita.setEnabled(false);

        panelVisitas.add(btnNuevaVisita);

        JPanel panelFinalizar = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        panelFinalizar.setBorder(BorderFactory.createTitledBorder("Finalizar estimulación"));

        lblCicloActivo = new JLabel("Siguiente visita: -");
        txtFechaFin = new JTextField(10);
        lblFechaPuncion = new JLabel("Fecha prevista punción: -");
        btnFinalizar = new JButton("Finalizar");

        txtFechaFin.setEnabled(false);
        btnFinalizar.setEnabled(false);

        panelFinalizar.add(lblCicloActivo);
        panelFinalizar.add(new JLabel("Fecha fin (dd-MM-yyyy):"));
        panelFinalizar.add(txtFechaFin);
        panelFinalizar.add(btnFinalizar);
        panelFinalizar.add(lblFechaPuncion);

        JPanel panelPdf = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        panelPdf.setBorder(BorderFactory.createTitledBorder("Informe"));

        btnInformePdf = new JButton("Generar informe PDF");
        btnInformePdf.setEnabled(false);

        panelPdf.add(btnInformePdf);

        panelAbajo.add(panelCrear);
        panelAbajo.add(panelVisitas);
        panelAbajo.add(panelFinalizar);
        panelAbajo.add(panelPdf);

        panel.add(panelAbajo, BorderLayout.SOUTH);

        btnBuscar.addActionListener(e -> buscarPaciente());
        btnCrearCiclo.addActionListener(e -> crearCiclo());
        btnNuevaVisita.addActionListener(e -> abrirNuevaVisita());
        btnFinalizar.addActionListener(e -> finalizarCiclo());
        btnInformePdf.addActionListener(e -> generarInforme());
    }

    private int calcularSiguienteDia(int idCiclo) {
        try {
            List<Visita> visitas = VisitaDAO.listarPorCiclo(idCiclo);
            if (visitas == null || visitas.isEmpty()) return 1;
            Visita ultima = visitas.get(visitas.size() - 1);
            int siguiente = ultima.getDia() + 2;
            if (siguiente < 1) siguiente = 1;
            if (siguiente > 20) siguiente = 20;
            return siguiente;
        } catch (Exception e) {
            return 1;
        }
    }

    private void buscarPaciente() {
        try {
            String dni = txtDniBuscar.getText().trim();
            if (dni.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Introduce un DNI.", "Aviso", JOptionPane.WARNING_MESSAGE);
                return;
            }

            pacienteEncontrado = PacienteDAO.buscarPorDni(dni);

            if (pacienteEncontrado == null) {
                limpiarDatosPaciente();
                JOptionPane.showMessageDialog(this, "No se ha encontrado ningún paciente con ese DNI.", "No encontrado", JOptionPane.INFORMATION_MESSAGE);
                return;
            }

            lblNHC.setText(pacienteEncontrado.getNhc());
            lblNombre.setText(pacienteEncontrado.getNombreCompleto());
            lblFechaNac.setText(pacienteEncontrado.getFechaNacimiento());
            lblAltura.setText(String.valueOf(pacienteEncontrado.getAlturaCm()));
            lblPeso.setText(String.valueOf(pacienteEncontrado.getPesoKg()));

            Ciclo activo = CicloDAO.obtenerCicloActivoPorPaciente(pacienteEncontrado.getId());

            if (activo != null) {
                idCicloActivo = activo.getId();
                diaSugerido = calcularSiguienteDia(idCicloActivo);

                lblCicloActivo.setText("Siguiente visita: D" + diaSugerido);

                txtFechaFin.setEnabled(true);
                btnFinalizar.setEnabled(true);
                btnInformePdf.setEnabled(true);
                btnNuevaVisita.setEnabled(true);

                if (activo.getFechaPrevistaPuncion() == null || activo.getFechaPrevistaPuncion().trim().isEmpty()) {
                    lblFechaPuncion.setText("Fecha prevista punción: -");
                } else {
                    lblFechaPuncion.setText("Fecha prevista punción: " + activo.getFechaPrevistaPuncion());
                }

            } else {
                idCicloActivo = 0;
                diaSugerido = 1;

                lblCicloActivo.setText("Siguiente visita: D1");
                lblFechaPuncion.setText("Fecha prevista punción: -");

                txtFechaFin.setEnabled(false);
                btnFinalizar.setEnabled(false);
                btnInformePdf.setEnabled(false);
                btnNuevaVisita.setEnabled(false);
                txtFechaFin.setText("");
            }

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al buscar paciente.\n" + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        }
    }

    private void crearCiclo() {
        try {
            if (pacienteEncontrado == null) {
                JOptionPane.showMessageDialog(this, "Primero busca un paciente por DNI.", "Aviso", JOptionPane.WARNING_MESSAGE);
                return;
            }

            String fechaInicio = txtFechaInicio.getText().trim();
            if (fechaInicio.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Introduce la fecha de inicio.", "Aviso", JOptionPane.WARNING_MESSAGE);
                return;
            }

            LocalDate.parse(fechaInicio, formatoFecha);

            Ciclo c = new Ciclo();
            c.setIdPaciente(pacienteEncontrado.getId());
            c.setFechaInicio(fechaInicio);
            c.setFechaFin(null);
            c.setFechaPrevistaPuncion(null);
            c.setEstradiol(null);
            c.setProgesterona(null);

            idCicloActivo = CicloDAO.insertarYDevolverId(c);
            diaSugerido = 1;

            lblCicloActivo.setText("Siguiente visita: D1");
            lblFechaPuncion.setText("Fecha prevista punción: -");

            txtFechaFin.setEnabled(true);
            btnFinalizar.setEnabled(true);
            btnInformePdf.setEnabled(true);
            btnNuevaVisita.setEnabled(true);

            JOptionPane.showMessageDialog(this, "Ciclo creado correctamente ✅", "OK", JOptionPane.INFORMATION_MESSAGE);

            txtFechaInicio.setText("");

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al crear ciclo.\nRevisa la fecha (dd-MM-yyyy).\n" + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        }
    }

    private void abrirNuevaVisita() {
        try {
            if (idCicloActivo <= 0) {
                JOptionPane.showMessageDialog(this, "No hay ciclo activo.", "Aviso", JOptionPane.WARNING_MESSAGE);
                return;
            }
            setVisible(false);
            new VentanaVisita(idCicloActivo, this, diaSugerido);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al abrir visita.\n" + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void finalizarCiclo() {
        try {
            if (idCicloActivo == 0) {
                JOptionPane.showMessageDialog(this, "No hay ciclo activo.", "Aviso", JOptionPane.WARNING_MESSAGE);
                return;
            }

            String fechaFin = txtFechaFin.getText().trim();
            if (fechaFin.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Introduce la fecha de fin.", "Aviso", JOptionPane.WARNING_MESSAGE);
                return;
            }

            LocalDate.parse(fechaFin, formatoFecha);

            String fechaPrevistaPuncion = JOptionPane.showInputDialog(this, "Introduce la fecha prevista de punción (dd-MM-yyyy):");
            if (fechaPrevistaPuncion == null) return;

            fechaPrevistaPuncion = fechaPrevistaPuncion.trim();
            if (fechaPrevistaPuncion.isEmpty()) {
                fechaPrevistaPuncion = null;
            } else {
                LocalDate.parse(fechaPrevistaPuncion, formatoFecha);
            }

            String estradiolTxt = JOptionPane.showInputDialog(this, "Estradiol (pg/mL) (opcional):");
            if (estradiolTxt == null) return;

            String progesteronaTxt = JOptionPane.showInputDialog(this, "Progesterona (ng/mL) (opcional):");
            if (progesteronaTxt == null) return;

            Double estradiol = null;
            Double progesterona = null;

            estradiolTxt = estradiolTxt.trim();
            progesteronaTxt = progesteronaTxt.trim();

            if (!estradiolTxt.isEmpty()) estradiol = Double.parseDouble(estradiolTxt.replace(",", "."));
            if (!progesteronaTxt.isEmpty()) progesterona = Double.parseDouble(progesteronaTxt.replace(",", "."));

            CicloDAO.actualizarFinPuncionYHormonas(idCicloActivo, fechaFin, fechaPrevistaPuncion, estradiol, progesterona);

            if (fechaPrevistaPuncion == null) lblFechaPuncion.setText("Fecha prevista punción: -");
            else lblFechaPuncion.setText("Fecha prevista punción: " + fechaPrevistaPuncion);

            JOptionPane.showMessageDialog(this, "Ciclo finalizado correctamente ✅", "OK", JOptionPane.INFORMATION_MESSAGE);

            idCicloActivo = 0;
            diaSugerido = 1;

            lblCicloActivo.setText("Siguiente visita: -");

            btnFinalizar.setEnabled(false);
            txtFechaFin.setEnabled(false);
            btnNuevaVisita.setEnabled(false);
            btnInformePdf.setEnabled(true);

            txtFechaFin.setText("");

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al finalizar ciclo.\nRevisa datos y fechas.\n" + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        }
    }

    private void generarInforme() {
        try {
            if (pacienteEncontrado == null) {
                JOptionPane.showMessageDialog(this, "Primero busca un paciente.", "Aviso", JOptionPane.WARNING_MESSAGE);
                return;
            }

            Ciclo ciclo;

            if (idCicloActivo != 0) {
                ciclo = CicloDAO.obtenerPorId(idCicloActivo);
            } else {
                ciclo = CicloDAO.obtenerUltimoCicloPorPaciente(pacienteEncontrado.getId());
            }

            if (ciclo == null) {
                JOptionPane.showMessageDialog(this, "El paciente no tiene ciclos registrados.", "Aviso", JOptionPane.WARNING_MESSAGE);
                return;
            }

            JFileChooser fileChooser = new JFileChooser();
            fileChooser.setDialogTitle("Guardar informe PDF");
            fileChooser.setSelectedFile(
                    new java.io.File("Informe_Foliculometria_" + pacienteEncontrado.getDni() + ".pdf")
            );

            int userSelection = fileChooser.showSaveDialog(this);
            if (userSelection != JFileChooser.APPROVE_OPTION) return;

            String ruta = fileChooser.getSelectedFile().getAbsolutePath();
            if (!ruta.toLowerCase().endsWith(".pdf")) ruta += ".pdf";

            List<Visita> visitas = VisitaDAO.listarPorCiclo(ciclo.getId());
            List<Foliculo> foliculos = FoliculoDAO.listarPorCiclo(ciclo.getId());

            GeneradorInformePDF.generarInforme(
                    pacienteEncontrado,
                    ciclo,
                    visitas,
                    foliculos,
                    ruta
            );

            Desktop.getDesktop().open(new java.io.File(ruta));

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al generar informe.\n" + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        }
    }

    private void limpiarDatosPaciente() {
        lblNHC.setText("-");
        lblNombre.setText("-");
        lblFechaNac.setText("-");
        lblAltura.setText("-");
        lblPeso.setText("-");

        pacienteEncontrado = null;

        idCicloActivo = 0;
        diaSugerido = 1;

        lblCicloActivo.setText("Siguiente visita: -");
        lblFechaPuncion.setText("Fecha prevista punción: -");

        txtFechaFin.setEnabled(false);
        btnFinalizar.setEnabled(false);
        btnInformePdf.setEnabled(false);
        btnNuevaVisita.setEnabled(false);

        txtFechaInicio.setText("");
        txtFechaFin.setText("");
    }
}