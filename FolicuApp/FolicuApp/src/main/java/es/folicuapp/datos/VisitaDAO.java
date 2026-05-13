package es.folicuapp.datos;

import es.folicuapp.baseDatos.Database;
import es.folicuapp.modelo.Visita;
import java.util.List;
import java.util.ArrayList;
import java.sql.ResultSet;


import java.sql.Connection;
import java.sql.PreparedStatement;

public class VisitaDAO {

    public static int insertar(Visita v) throws Exception {

        Connection conn = Database.getConnection();

        String sql = "INSERT INTO visita (id_ciclo, dia, fecha, medicacion, observaciones) " +
                "VALUES (?, ?, ?, ?, ?)";

        PreparedStatement ps = conn.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS);

        ps.setInt(1, v.getIdCiclo());
        ps.setInt(2, v.getDia());
        ps.setString(3, v.getFecha());
        ps.setString(4, v.getMedicacion());
        ps.setString(5, v.getObservaciones());

        ps.executeUpdate();

        int idGenerado = 0;
        var rs = ps.getGeneratedKeys();
        if (rs.next()) {
            idGenerado = rs.getInt(1);
        }

        rs.close();
        ps.close();
        conn.close();

        return idGenerado;
    }

    public static List<Visita> listarPorCiclo(int idCiclo) throws Exception {

        List<Visita> lista = new ArrayList<>();

        Connection conn = Database.getConnection();

        String sql = "SELECT * FROM visita WHERE id_ciclo = ? ORDER BY dia";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, idCiclo);

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            Visita v = new Visita();
            v.setId(rs.getInt("id"));
            v.setIdCiclo(rs.getInt("id_ciclo"));
            v.setDia(rs.getInt("dia"));
            v.setFecha(rs.getString("fecha"));
            v.setMedicacion(rs.getString("medicacion"));
            v.setObservaciones(rs.getString("observaciones"));
            lista.add(v);
        }

        rs.close();
        ps.close();
        conn.close();

        return lista;
    }

}
