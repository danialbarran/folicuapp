package es.folicuapp.modelo;

/**
 * Entidad que representa una visita de seguimiento folicular en FolicuApp.
 *
 * <p>Cada visita pertenece a un {@link Ciclo} y registra el día del protocolo
 * de estimulación (D1, D3, D5…), la fecha de la visita, la medicación
 * administrada y las observaciones clínicas. A cada visita se le pueden
 * asociar una o varias mediciones de {@link Foliculo}.</p>
 *
 * <p>Corresponde a la tabla {@code visita} de la base de datos.</p>
 *
 * @author DAM
 * @version 1.0.0
 * @see es.folicuapp.datos.VisitaDAO
 * @see Ciclo
 * @see Foliculo
 */
public class Visita {

    /** Identificador interno autoincremental de la base de datos. */
    private int id;

    /** Identificador del {@link Ciclo} al que pertenece esta visita. */
    private int idCiclo;

    /**
     * Día del protocolo de estimulación (p. ej. 1 para D1, 3 para D3).
     * Rango habitual: 1–20.
     */
    private int dia;

    /**
     * Fecha de la visita en formato {@code dd-MM-yyyy}.
     * Campo obligatorio.
     */
    private String fecha;

    /**
     * Medicación administrada en esta visita.
     * Puede ser {@code null} o vacío si no se registra medicación.
     */
    private String medicacion;

    /**
     * Observaciones clínicas de la visita.
     * Puede ser {@code null} o vacío si no hay observaciones.
     */
    private String observaciones;

    /**
     * Constructor por defecto.
     * Crea una instancia de {@code Visita} sin inicializar ningún campo.
     */
    public Visita() {
    }

    // -------------------------------------------------------------------------
    // Getters y setters
    // -------------------------------------------------------------------------

    /**
     * Devuelve el identificador interno de la visita.
     *
     * @return el id de la visita en la base de datos
     */
    public int getId() {
        return id;
    }

    /**
     * Establece el identificador interno de la visita.
     *
     * @param id el id asignado por la base de datos
     */
    public void setId(int id) {
        this.id = id;
    }

    /**
     * Devuelve el identificador del ciclo al que pertenece esta visita.
     *
     * @return el id del ciclo
     */
    public int getIdCiclo() {
        return idCiclo;
    }

    /**
     * Establece el identificador del ciclo al que pertenece esta visita.
     *
     * @param idCiclo el id del ciclo
     */
    public void setIdCiclo(int idCiclo) {
        this.idCiclo = idCiclo;
    }

    /**
     * Devuelve el día del protocolo de estimulación correspondiente a esta visita.
     *
     * @return el número de día (p. ej. {@code 1} para D1)
     */
    public int getDia() {
        return dia;
    }

    /**
     * Establece el día del protocolo de estimulación.
     *
     * @param dia el número de día (rango habitual: 1–20)
     */
    public void setDia(int dia) {
        this.dia = dia;
    }

    /**
     * Devuelve la fecha de la visita.
     *
     * @return la fecha en formato {@code dd-MM-yyyy}
     */
    public String getFecha() {
        return fecha;
    }

    /**
     * Establece la fecha de la visita.
     *
     * @param fecha la fecha en formato {@code dd-MM-yyyy}
     */
    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    /**
     * Devuelve la medicación administrada en esta visita.
     *
     * @return la medicación, o {@code null} si no se ha registrado
     */
    public String getMedicacion() {
        return medicacion;
    }

    /**
     * Establece la medicación administrada en esta visita.
     *
     * @param medicacion la medicación (puede ser {@code null})
     */
    public void setMedicacion(String medicacion) {
        this.medicacion = medicacion;
    }

    /**
     * Devuelve las observaciones clínicas de la visita.
     *
     * @return las observaciones, o {@code null} si no se han registrado
     */
    public String getObservaciones() {
        return observaciones;
    }

    /**
     * Establece las observaciones clínicas de la visita.
     *
     * @param observaciones las observaciones (puede ser {@code null})
     */
    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }
}
