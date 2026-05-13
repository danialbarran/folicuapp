package es.folicuapp.datos;

import es.folicuapp.baseDatos.Database;
import es.folicuapp.modelo.Paciente;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class PacienteDAO {

    public static void insertar(Paciente p) throws Exception {

        Connection conn = Database.getConnection();

        String sql = "INSERT INTO paciente " +
                "(nhc, nombre, apellido1, apellido2, dni, fecha_nacimiento, altura_cm, peso_kg) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        PreparedStatement ps = conn.prepareStatement(sql);

        ps.setString(1, p.getNhc());
        ps.setString(2, p.getNombre());
        ps.setString(3, p.getApellido1());
        ps.setString(4, p.getApellido2());
        ps.setString(5, p.getDni());
        ps.setString(6, p.getFechaNacimiento()); // dd-MM-yyyy
        ps.setDouble(7, p.getAlturaCm());
        ps.setDouble(8, p.getPesoKg());

        ps.executeUpdate();

        ps.close();
        conn.close();
    }

    public static Paciente buscarPorDni(String dni) throws Exception {

        Connection conn = Database.getConnection();

        String sql = "SELECT * FROM paciente WHERE dni = ?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, dni);

        ResultSet rs = ps.executeQuery();

        Paciente p = null;

        if (rs.next()) {
            p = new Paciente();
            p.setId(rs.getInt("id"));
            p.setNhc(rs.getString("nhc"));
            p.setNombre(rs.getString("nombre"));
            p.setApellido1(rs.getString("apellido1"));
            p.setApellido2(rs.getString("apellido2"));
            p.setDni(rs.getString("dni"));
            p.setFechaNacimiento(rs.getString("fecha_nacimiento"));
            p.setAlturaCm(rs.getDouble("altura_cm"));
            p.setPesoKg(rs.getDouble("peso_kg"));
        }

        rs.close();
        ps.close();
        conn.close();

        return p;
    }

}
