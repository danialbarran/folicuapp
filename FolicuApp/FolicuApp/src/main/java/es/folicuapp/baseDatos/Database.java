package es.folicuapp.baseDatos;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * Clase de acceso y gestión de la base de datos SQLite de FolicuApp.
 *
 * <p>Proporciona métodos estáticos para obtener conexiones a la base de datos
 * y para inicializar el esquema completo de tablas en el primer arranque de
 * la aplicación.</p>
 *
 * <p>La base de datos se almacena en el fichero {@code folicuapp.db} ubicado
 * en el directorio de trabajo de la aplicación.</p>
 *
 * <p>Esquema de tablas gestionado:</p>
 * <ul>
 *   <li>{@code paciente} – datos demográficos y antropométricos del paciente.</li>
 *   <li>{@code ciclo} – ciclos de estimulación ovárica asociados a un paciente.</li>
 *   <li>{@code visita} – visitas de seguimiento dentro de un ciclo.</li>
 *   <li>{@code foliculo} – mediciones foliculares registradas en cada visita.</li>
 *   <li>{@code nhc_secuencia} – contador para la generación automática de NHC.</li>
 * </ul>
 *
 * @author DAM
 * @version 1.0.0
 */
public class Database {

    /** URL de conexión JDBC a la base de datos SQLite. */
    private static final String URL = "jdbc:sqlite:folicuapp.db";

    /**
     * Obtiene una nueva conexión a la base de datos SQLite.
     *
     * <p>Activa automáticamente el soporte de claves foráneas mediante
     * {@code PRAGMA foreign_keys = ON} en cada conexión obtenida.</p>
     *
     * @return una {@link Connection} activa a la base de datos
     * @throws SQLException si no se puede establecer la conexión
     */
    public static Connection getConnection() throws SQLException {
        Connection conn = DriverManager.getConnection(URL);

        try (Statement st = conn.createStatement()) {
            st.execute("PRAGMA foreign_keys = ON");
        }

        return conn;
    }

    /**
     * Inicializa el esquema de la base de datos.
     *
     * <p>Crea todas las tablas necesarias si no existen previamente.
     * Este método debe invocarse una única vez al arrancar la aplicación,
     * antes de cualquier operación de lectura o escritura.</p>
     *
     * <p>También aplica migraciones silenciosas (p. ej. añadir columnas
     * nuevas a tablas existentes) para mantener la compatibilidad con
     * bases de datos creadas en versiones anteriores.</p>
     *
     * @throws SQLException si ocurre un error al ejecutar las sentencias DDL
     */
    public static void inicializar() throws SQLException {

        try (Connection conn = getConnection(); Statement st = conn.createStatement()) {

            // Tabla de pacientes
            st.execute("""
                CREATE TABLE IF NOT EXISTS paciente (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    nhc TEXT NOT NULL UNIQUE,
                    nombre TEXT NOT NULL,
                    apellido1 TEXT NOT NULL,
                    apellido2 TEXT NOT NULL,
                    dni TEXT NOT NULL UNIQUE,
                    fecha_nacimiento TEXT NOT NULL,
                    altura_cm REAL NOT NULL,
                    peso_kg REAL NOT NULL
                )
            """);

            // Tabla de ciclos de estimulación
            st.execute("""
                CREATE TABLE IF NOT EXISTS ciclo (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    id_paciente INTEGER NOT NULL,
                    fecha_inicio TEXT NOT NULL,
                    fecha_fin TEXT,
                    fecha_prevista_puncion TEXT,
                    estradiol REAL,
                    progesterona REAL,
                    FOREIGN KEY (id_paciente) REFERENCES paciente(id) ON DELETE CASCADE
                )
            """);

            // Migraciones silenciosas para bases de datos antiguas
            ejecutarSilencioso(st, "ALTER TABLE ciclo ADD COLUMN estradiol REAL");
            ejecutarSilencioso(st, "ALTER TABLE ciclo ADD COLUMN progesterona REAL");

            // Tabla de visitas de seguimiento
            st.execute("""
                CREATE TABLE IF NOT EXISTS visita (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    id_ciclo INTEGER NOT NULL,
                    dia INTEGER NOT NULL,
                    fecha TEXT NOT NULL,
                    medicacion TEXT,
                    observaciones TEXT,
                    FOREIGN KEY (id_ciclo) REFERENCES ciclo(id) ON DELETE CASCADE
                )
            """);

            // Tabla de mediciones foliculares
            st.execute("""
                CREATE TABLE IF NOT EXISTS foliculo (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    id_visita INTEGER NOT NULL,
                    lado TEXT NOT NULL,
                    medida1 REAL NOT NULL,
                    medida2 REAL NOT NULL,
                    media REAL NOT NULL,
                    FOREIGN KEY (id_visita) REFERENCES visita(id) ON DELETE CASCADE
                )
            """);

            // Tabla de secuencia para generación de NHC
            st.execute("""
                CREATE TABLE IF NOT EXISTS nhc_secuencia (
                    id INTEGER PRIMARY KEY CHECK (id = 1),
                    ultimo_numero INTEGER NOT NULL
                )
            """);

            // Insertar fila inicial de secuencia si no existe
            st.execute("""
                INSERT OR IGNORE INTO nhc_secuencia (id, ultimo_numero)
                VALUES (1, 0)
            """);
        }
    }

    /**
     * Ejecuta una sentencia SQL ignorando cualquier excepción producida.
     *
     * <p>Se utiliza para aplicar migraciones opcionales (como {@code ALTER TABLE})
     * que pueden fallar si la columna ya existe en bases de datos previas.</p>
     *
     * @param st  el {@link Statement} sobre el que ejecutar la sentencia
     * @param sql la sentencia SQL a ejecutar
     */
    private static void ejecutarSilencioso(Statement st, String sql) {
        try {
            st.execute(sql);
        } catch (Exception ignored) {
            // Se ignora intencionadamente: la columna ya puede existir
        }
    }
}
