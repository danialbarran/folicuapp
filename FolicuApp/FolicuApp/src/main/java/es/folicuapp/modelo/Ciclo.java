package es.folicuapp.modelo;

/**
 * Entidad que representa un ciclo de estimulación ovárica en FolicuApp.
 *
 * <p>Un ciclo agrupa todas las visitas de seguimiento folicular realizadas
 * durante un tratamiento de estimulación. Cada ciclo pertenece a una
 * {@link Paciente} y puede estar activo (sin fecha de fin) o finalizado.</p>
 *
 * <p>Al finalizar el ciclo se registran la fecha de fin, la fecha prevista
 * de punción folicular y los valores hormonales de estradiol y progesterona.</p>
 *
 * <p>Corresponde a la tabla {@code ciclo} de la base de datos.</p>
 *
 * @author DAM
 * @version 1.0.0
 * @see es.folicuapp.datos.CicloDAO
 * @see Paciente
 * @see Visita
 */
public class Ciclo {

    /** Identificador interno autoincremental de la base de datos. */
    private int id;

    /** Identificador de la {@link Paciente} a la que pertenece este ciclo. */
    private int idPaciente;

    /**
     * Fecha de inicio de la estimulación en formato {@code dd-MM-yyyy}.
     * Campo obligatorio.
     */
    private String fechaInicio;

    /**
     * Fecha de fin de la estimulación en formato {@code dd-MM-yyyy}.
     * Es {@code null} mientras el ciclo está activo.
     */
    private String fechaFin;

    /**
     * Fecha prevista de punción folicular en formato {@code dd-MM-yyyy}.
     * Puede ser {@code null} si aún no se ha determinado.
     */
    private String fechaPrevistaPuncion;

    /**
     * Nivel de estradiol al finalizar el ciclo, expresado en pg/mL.
     * Puede ser {@code null} si no se ha registrado.
     */
    private Double estradiol;

    /**
     * Nivel de progesterona al finalizar el ciclo, expresado en ng/mL.
     * Puede ser {@code null} si no se ha registrado.
     */
    private Double progesterona;

    /**
     * Constructor por defecto.
     * Crea una instancia de {@code Ciclo} sin inicializar ningún campo.
     */
    public Ciclo() {
    }

    // -------------------------------------------------------------------------
    // Getters y setters
    // -------------------------------------------------------------------------

    /**
     * Devuelve el identificador interno del ciclo.
     *
     * @return el id del ciclo en la base de datos
     */
    public int getId() {
        return id;
    }

    /**
     * Establece el identificador interno del ciclo.
     *
     * @param id el id asignado por la base de datos
     */
    public void setId(int id) {
        this.id = id;
    }

    /**
     * Devuelve el identificador de la paciente asociada a este ciclo.
     *
     * @return el id de la paciente
     */
    public int getIdPaciente() {
        return idPaciente;
    }

    /**
     * Establece el identificador de la paciente asociada a este ciclo.
     *
     * @param idPaciente el id de la paciente
     */
    public void setIdPaciente(int idPaciente) {
        this.idPaciente = idPaciente;
    }

    /**
     * Devuelve la fecha de inicio de la estimulación.
     *
     * @return la fecha de inicio en formato {@code dd-MM-yyyy}
     */
    public String getFechaInicio() {
        return fechaInicio;
    }

    /**
     * Establece la fecha de inicio de la estimulación.
     *
     * @param fechaInicio la fecha en formato {@code dd-MM-yyyy}
     */
    public void setFechaInicio(String fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    /**
     * Devuelve la fecha de fin de la estimulación.
     *
     * @return la fecha de fin en formato {@code dd-MM-yyyy}, o {@code null} si el ciclo está activo
     */
    public String getFechaFin() {
        return fechaFin;
    }

    /**
     * Establece la fecha de fin de la estimulación.
     *
     * @param fechaFin la fecha en formato {@code dd-MM-yyyy}, o {@code null} para ciclo activo
     */
    public void setFechaFin(String fechaFin) {
        this.fechaFin = fechaFin;
    }

    /**
     * Devuelve la fecha prevista de punción folicular.
     *
     * @return la fecha prevista en formato {@code dd-MM-yyyy}, o {@code null} si no se ha fijado
     */
    public String getFechaPrevistaPuncion() {
        return fechaPrevistaPuncion;
    }

    /**
     * Establece la fecha prevista de punción folicular.
     *
     * @param fechaPrevistaPuncion la fecha en formato {@code dd-MM-yyyy}
     */
    public void setFechaPrevistaPuncion(String fechaPrevistaPuncion) {
        this.fechaPrevistaPuncion = fechaPrevistaPuncion;
    }

    /**
     * Devuelve el nivel de estradiol al finalizar el ciclo.
     *
     * @return el estradiol en pg/mL, o {@code null} si no se ha registrado
     */
    public Double getEstradiol() {
        return estradiol;
    }

    /**
     * Establece el nivel de estradiol al finalizar el ciclo.
     *
     * @param estradiol el estradiol en pg/mL, o {@code null}
     */
    public void setEstradiol(Double estradiol) {
        this.estradiol = estradiol;
    }

    /**
     * Devuelve el nivel de progesterona al finalizar el ciclo.
     *
     * @return la progesterona en ng/mL, o {@code null} si no se ha registrado
     */
    public Double getProgesterona() {
        return progesterona;
    }

    /**
     * Establece el nivel de progesterona al finalizar el ciclo.
     *
     * @param progesterona la progesterona en ng/mL, o {@code null}
     */
    public void setProgesterona(Double progesterona) {
        this.progesterona = progesterona;
    }
}
