package es.folicuapp.aplicacion;

import es.folicuapp.baseDatos.Database;
import es.folicuapp.interfaz.VentanaPrincipal;

/**
 * Clase principal de la aplicación FolicuApp.
 *
 * <p>FolicuApp es una aplicación de escritorio desarrollada en Java con Swing
 * para la gestión de foliculometrías en tratamientos de reproducción asistida.
 * Permite registrar pacientes, ciclos de estimulación ovárica, visitas de
 * seguimiento con medición de folículos y generar informes en formato PDF.</p>
 *
 * <p>Tecnologías utilizadas:</p>
 * <ul>
 *   <li>Java 17</li>
 *   <li>Swing (interfaz gráfica)</li>
 *   <li>SQLite mediante JDBC (persistencia de datos)</li>
 *   <li>OpenPDF (generación de informes PDF)</li>
 * </ul>
 *
 * @author DAM
 * @version 1.0.0
 */
public class Main {

    /**
     * Punto de entrada de la aplicación.
     *
     * <p>Inicializa la base de datos SQLite (creando las tablas si no existen)
     * y lanza la ventana principal de la aplicación.</p>
     *
     * @param args argumentos de línea de comandos (no utilizados)
     */
    public static void main(String[] args) {
        try {
            Database.inicializar();
            new VentanaPrincipal();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
