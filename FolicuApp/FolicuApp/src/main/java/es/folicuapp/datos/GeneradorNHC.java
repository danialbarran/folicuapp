package es.folicuapp.datos;

import es.folicuapp.baseDatos.Database;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class GeneradorNHC {

    public static String generar(String nombre, String apellido1, String apellido2) throws Exception {

        String iniciales = obtenerIniciales(nombre, apellido1, apellido2);

        Connection conn = Database.getConnection();
        conn.setAutoCommit(false);

        int nuevoNumero;

        try {

            PreparedStatement psSelect = conn.prepareStatement(
                    "SELECT ultimo_numero FROM nhc_secuencia WHERE id = 1"
            );
            ResultSet rs = psSelect.executeQuery();

            int ultimo = 0;
            if (rs.next()) {
                ultimo = rs.getInt("ultimo_numero");
            }

            rs.close();
            psSelect.close();


            nuevoNumero = ultimo + 1;


            PreparedStatement psUpdate = conn.prepareStatement(
                    "UPDATE nhc_secuencia SET ultimo_numero = ? WHERE id = 1"
            );
            psUpdate.setInt(1, nuevoNumero);
            psUpdate.executeUpdate();
            psUpdate.close();

            conn.commit();

        } catch (Exception e) {
            conn.rollback();
            throw e;
        } finally {
            conn.setAutoCommit(true);
            conn.close();
        }

        String numeroFormateado = String.format("%04d", nuevoNumero);

        return iniciales.toUpperCase() + numeroFormateado;
    }

    private static String obtenerIniciales(String nombre, String apellido1, String apellido2) {
        char n = primeraLetra(nombre);
        char a1 = primeraLetra(apellido1);
        char a2 = primeraLetra(apellido2);

        return "" + n + a1 + a2;
    }

    private static char primeraLetra(String texto) {
        if (texto == null) return 'X';
        texto = texto.trim();
        if (texto.isEmpty()) return 'X';
        return texto.charAt(0);
    }
}
