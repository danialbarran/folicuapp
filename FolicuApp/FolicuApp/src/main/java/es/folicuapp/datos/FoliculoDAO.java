package es.folicuapp.datos;

import es.folicuapp.baseDatos.Database;
import es.folicuapp.modelo.Foliculo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class FoliculoDAO {


    public static void insertar(Foliculo f) throws Exception {

        Connection conn = Database.getConnection();

        String sql = "INSERT INTO foliculo (id_visita, lado, medida1, medida2, media) " +
                "VALUES (?, ?, ?, ?, ?)";

        PreparedStatement ps = conn.prepareStatement(sql);

        ps.setInt(1, f.getIdVisita());
        ps.setString(2, f.getLado());
        ps.setDouble(3, f.getMedida1());
        ps.setDouble(4, f.getMedida2());
        ps.setDouble(5, f.getMedia());

        ps.executeUpdate();

        ps.close();
        conn.close();
    }


    public static List<Foliculo> listarPorCiclo(int idCiclo) throws Exception {

        List<Foliculo> lista = new ArrayList<>();

        Connection conn = Database.getConnection();

        String sql = """
            SELECT f.*
            FROM foliculo f
            JOIN visita v ON f.id_visita = v.id
            WHERE v.id_ciclo = ?
            """;

        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, idCiclo);

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            Foliculo f = new Foliculo();
            f.setId(rs.getInt("id"));
            f.setIdVisita(rs.getInt("id_visita"));
            f.setLado(rs.getString("lado"));
            f.setMedida1(rs.getDouble("medida1"));
            f.setMedida2(rs.getDouble("medida2"));
            f.setMedia(rs.getDouble("media"));

            lista.add(f);
        }

        rs.close();
        ps.close();
        conn.close();

        return lista;
    }
}


