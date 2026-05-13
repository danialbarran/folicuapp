package es.folicuapp.modelo;

/**
 * Entidad que representa la medición de un folículo ovárico en FolicuApp.
 *
 * <p>Cada folículo está asociado a una {@link Visita} y registra el ovario
 * en el que se ha observado (izquierdo {@code "I"} o derecho {@code "D"}),
 * las dos medidas ecográficas tomadas y su media aritmética.</p>
 *
 * <p>La media se calcula como: {@code media = (medida1 + medida2) / 2}</p>
 *
 * <p>Corresponde a la tabla {@code foliculo} de la base de datos.</p>
 *
 * @author DAM
 * @version 1.0.0
 * @see es.folicuapp.datos.FoliculoDAO
 * @see Visita
 */
public class Foliculo {

    /** Identificador interno autoincremental de la base de datos. */
    private int id;

    /** Identificador de la {@link Visita} a la que pertenece este folículo. */
    private int idVisita;

    /**
     * Ovario en el que se ha medido el folículo.
     * Valores posibles: {@code "I"} (izquierdo) o {@code "D"} (derecho).
     */
    private String lado;

    /** Primera medida ecográfica del folículo, expresada en milímetros. */
    private double medida1;

    /** Segunda medida ecográfica del folículo, expresada en milímetros. */
    private double medida2;

    /**
     * Media aritmética de las dos medidas ({@code (medida1 + medida2) / 2}),
     * expresada en milímetros.
     */
    private double media;

    /**
     * Constructor por defecto.
     * Crea una instancia de {@code Foliculo} sin inicializar ningún campo.
     */
    public Foliculo() {
    }

    // -------------------------------------------------------------------------
    // Getters y setters
    // -------------------------------------------------------------------------

    /**
     * Devuelve el identificador interno del folículo.
     *
     * @return el id del folículo en la base de datos
     */
    public int getId() {
        return id;
    }

    /**
     * Establece el identificador interno del folículo.
     *
     * @param id el id asignado por la base de datos
     */
    public void setId(int id) {
        this.id = id;
    }

    /**
     * Devuelve el identificador de la visita a la que pertenece este folículo.
     *
     * @return el id de la visita
     */
    public int getIdVisita() {
        return idVisita;
    }

    /**
     * Establece el identificador de la visita a la que pertenece este folículo.
     *
     * @param idVisita el id de la visita
     */
    public void setIdVisita(int idVisita) {
        this.idVisita = idVisita;
    }

    /**
     * Devuelve el ovario en el que se ha medido el folículo.
     *
     * @return {@code "I"} para ovario izquierdo, {@code "D"} para ovario derecho
     */
    public String getLado() {
        return lado;
    }

    /**
     * Establece el ovario en el que se ha medido el folículo.
     *
     * @param lado {@code "I"} para izquierdo o {@code "D"} para derecho
     */
    public void setLado(String lado) {
        this.lado = lado;
    }

    /**
     * Devuelve la primera medida ecográfica del folículo.
     *
     * @return la primera medida en milímetros
     */
    public double getMedida1() {
        return medida1;
    }

    /**
     * Establece la primera medida ecográfica del folículo.
     *
     * @param medida1 la primera medida en milímetros
     */
    public void setMedida1(double medida1) {
        this.medida1 = medida1;
    }

    /**
     * Devuelve la segunda medida ecográfica del folículo.
     *
     * @return la segunda medida en milímetros
     */
    public double getMedida2() {
        return medida2;
    }

    /**
     * Establece la segunda medida ecográfica del folículo.
     *
     * @param medida2 la segunda medida en milímetros
     */
    public void setMedida2(double medida2) {
        this.medida2 = medida2;
    }

    /**
     * Devuelve la media aritmética de las dos medidas del folículo.
     *
     * @return la media en milímetros
     */
    public double getMedia() {
        return media;
    }

    /**
     * Establece la media aritmética de las dos medidas del folículo.
     *
     * @param media la media en milímetros
     */
    public void setMedia(double media) {
        this.media = media;
    }
}
