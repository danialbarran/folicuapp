package es.folicuapp.modelo;

/**
 * Entidad que representa a un paciente en el sistema FolicuApp.
 *
 * <p>Almacena los datos demográficos, de identificación y antropométricos
 * de la paciente. Cada paciente se identifica de forma única mediante su
 * {@code DNI} y su {@code NHC} (Número de Historia Clínica), generado
 * automáticamente por la aplicación.</p>
 *
 * <p>Corresponde a la tabla {@code paciente} de la base de datos.</p>
 *
 * @author DAM
 * @version 1.0.0
 * @see es.folicuapp.datos.PacienteDAO
 */
public class Paciente {

    /** Identificador interno autoincremental de la base de datos. */
    private int id;

    /** Número de Historia Clínica, generado automáticamente (p. ej. {@code MAG0001}). */
    private String nhc;

    /** Nombre de pila de la paciente. */
    private String nombre;

    /** Primer apellido de la paciente. */
    private String apellido1;

    /** Segundo apellido de la paciente. */
    private String apellido2;

    /** Documento Nacional de Identidad (único en el sistema). */
    private String dni;

    /**
     * Fecha de nacimiento en formato {@code dd-MM-yyyy}.
     * Se almacena como cadena de texto para facilitar la persistencia en SQLite.
     */
    private String fechaNacimiento;

    /** Altura de la paciente expresada en centímetros. */
    private double alturaCm;

    /** Peso de la paciente expresado en kilogramos. */
    private double pesoKg;

    /** Medicación habitual de la paciente (campo informativo, puede ser {@code null}). */
    private String medicacion;

    /** Observaciones clínicas generales (campo informativo, puede ser {@code null}). */
    private String observaciones;

    /**
     * Constructor por defecto.
     * Crea una instancia de {@code Paciente} sin inicializar ningún campo.
     */
    public Paciente() {
    }

    // -------------------------------------------------------------------------
    // Getters y setters
    // -------------------------------------------------------------------------

    /**
     * Devuelve el identificador interno de la paciente.
     *
     * @return el id de la paciente en la base de datos
     */
    public int getId() {
        return id;
    }

    /**
     * Establece el identificador interno de la paciente.
     *
     * @param id el id asignado por la base de datos
     */
    public void setId(int id) {
        this.id = id;
    }

    /**
     * Devuelve el Número de Historia Clínica de la paciente.
     *
     * @return el NHC (p. ej. {@code MAG0001})
     */
    public String getNhc() {
        return nhc;
    }

    /**
     * Establece el Número de Historia Clínica de la paciente.
     *
     * @param nhc el NHC generado por {@link es.folicuapp.datos.GeneradorNHC}
     */
    public void setNhc(String nhc) {
        this.nhc = nhc;
    }

    /**
     * Devuelve el nombre de pila de la paciente.
     *
     * @return el nombre
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Establece el nombre de pila de la paciente.
     *
     * @param nombre el nombre
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Devuelve el primer apellido de la paciente.
     *
     * @return el primer apellido
     */
    public String getApellido1() {
        return apellido1;
    }

    /**
     * Establece el primer apellido de la paciente.
     *
     * @param apellido1 el primer apellido
     */
    public void setApellido1(String apellido1) {
        this.apellido1 = apellido1;
    }

    /**
     * Devuelve el segundo apellido de la paciente.
     *
     * @return el segundo apellido
     */
    public String getApellido2() {
        return apellido2;
    }

    /**
     * Establece el segundo apellido de la paciente.
     *
     * @param apellido2 el segundo apellido
     */
    public void setApellido2(String apellido2) {
        this.apellido2 = apellido2;
    }

    /**
     * Devuelve el DNI de la paciente.
     *
     * @return el DNI
     */
    public String getDni() {
        return dni;
    }

    /**
     * Establece el DNI de la paciente.
     *
     * @param dni el DNI (debe ser único en el sistema)
     */
    public void setDni(String dni) {
        this.dni = dni;
    }

    /**
     * Devuelve la fecha de nacimiento de la paciente.
     *
     * @return la fecha de nacimiento en formato {@code dd-MM-yyyy}
     */
    public String getFechaNacimiento() {
        return fechaNacimiento;
    }

    /**
     * Establece la fecha de nacimiento de la paciente.
     *
     * @param fechaNacimiento la fecha en formato {@code dd-MM-yyyy}
     */
    public void setFechaNacimiento(String fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    /**
     * Devuelve la altura de la paciente en centímetros.
     *
     * @return la altura en cm
     */
    public double getAlturaCm() {
        return alturaCm;
    }

    /**
     * Establece la altura de la paciente en centímetros.
     *
     * @param alturaCm la altura en cm (debe ser mayor que 0)
     */
    public void setAlturaCm(double alturaCm) {
        this.alturaCm = alturaCm;
    }

    /**
     * Devuelve el peso de la paciente en kilogramos.
     *
     * @return el peso en kg
     */
    public double getPesoKg() {
        return pesoKg;
    }

    /**
     * Establece el peso de la paciente en kilogramos.
     *
     * @param pesoKg el peso en kg (debe ser mayor que 0)
     */
    public void setPesoKg(double pesoKg) {
        this.pesoKg = pesoKg;
    }

    /**
     * Devuelve la medicación habitual de la paciente.
     *
     * @return la medicación, o {@code null} si no se ha registrado
     */
    public String getMedicacion() {
        return medicacion;
    }

    /**
     * Devuelve las observaciones clínicas generales de la paciente.
     *
     * @return las observaciones, o {@code null} si no se han registrado
     */
    public String getObservaciones() {
        return observaciones;
    }

    // -------------------------------------------------------------------------
    // Métodos de negocio
    // -------------------------------------------------------------------------

    /**
     * Devuelve el nombre completo de la paciente en formato
     * {@code nombre apellido1 apellido2}.
     *
     * @return el nombre completo concatenado
     */
    public String getNombreCompleto() {
        return nombre + " " + apellido1 + " " + apellido2;
    }

    /**
     * Calcula el Índice de Masa Corporal (IMC) de la paciente.
     *
     * <p>Fórmula: {@code IMC = peso(kg) / altura(m)²}</p>
     *
     * @return el IMC calculado, o {@code 0} si la altura es inválida (≤ 0)
     */
    public double calcularImc() {
        double alturaMetros = alturaCm / 100.0;
        if (alturaMetros <= 0) return 0;
        return pesoKg / (alturaMetros * alturaMetros);
    }
}
