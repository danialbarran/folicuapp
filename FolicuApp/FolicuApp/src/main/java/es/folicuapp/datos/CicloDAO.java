package es.folicuapp.datos;

import es.folicuapp.baseDatos.Database;
import es.folicuapp.modelo.Ciclo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class CicloDAO {


    public static int insertarYDevolverId(Ciclo c) throws Exception {

        Connection conn = Database.getConnection();

        String sql = "INSERT INTO ciclo (id_paciente, fecha_inicio, fecha_fin, fecha_prevista_puncion, estradiol, progesterona) " +
                "VALUES (?, ?, ?, ?, ?, ?)";

        PreparedStatement ps = conn.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS);

        ps.setInt(1, c.getIdPaciente());
        ps.setString(2, c.getFechaInicio());
        ps.setString(3, c.getFechaFin());
        ps.setString(4, c.getFechaPrevistaPuncion());

        if (c.getEstradiol() == null) ps.setNull(5, java.sql.Types.REAL);
        else ps.setDouble(5, c.getEstradiol());

        if (c.getProgesterona() == null) ps.setNull(6, java.sql.Types.REAL);
        else ps.setDouble(6, c.getProgesterona());

        ps.executeUpdate();

        int idGenerado = 0;
        ResultSet rs = ps.getGeneratedKeys();
        if (rs.next()) {
            idGenerado = rs.getInt(1);
        }

        rs.close();
        ps.close();
        conn.close();

        return idGenerado;
    }


    public static void actualizarFinPuncionYHormonas(int idCiclo,
                                                     String fechaFin,
                                                     String fechaPrevistaPuncion,
                                                     Double estradiol,
                                                     Double progesterona) throws Exception {

        Connection conn = Database.getConnection();

        String sql = "UPDATE ciclo SET fecha_fin = ?, fecha_prevista_puncion = ?, estradiol = ?, progesterona = ? WHERE id = ?";

        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, fechaFin);
        ps.setString(2, fechaPrevistaPuncion);

        if (estradiol == null) ps.setNull(3, java.sql.Types.REAL);
        else ps.setDouble(3, estradiol);

        if (progesterona == null) ps.setNull(4, java.sql.Types.REAL);
        else ps.setDouble(4, progesterona);

        ps.setInt(5, idCiclo);

        ps.executeUpdate();

        ps.close();
        conn.close();
    }


    public static Ciclo obtenerPorId(int idCiclo) throws Exception {

        Connection conn = Database.getConnection();

        String sql = "SELECT * FROM ciclo WHERE id = ?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, idCiclo);

        ResultSet rs = ps.executeQuery();

        Ciclo c = null;

        if (rs.next()) {
            c = new Ciclo();
            c.setId(rs.getInt("id"));
            c.setIdPaciente(rs.getInt("id_paciente"));
            c.setFechaInicio(rs.getString("fecha_inicio"));
            c.setFechaFin(rs.getString("fecha_fin"));
            c.setFechaPrevistaPuncion(rs.getString("fecha_prevista_puncion"));
            c.setEstradiol((Double) rs.getObject("estradiol"));
            c.setProgesterona((Double) rs.getObject("progesterona"));
        }

        rs.close();
        ps.close();
        conn.close();

        return c;
    }


    public static Ciclo obtenerCicloActivoPorPaciente(int idPaciente) throws Exception {

        Connection conn = Database.getConnection();

        String sql = "SELECT * FROM ciclo WHERE id_paciente = ? AND fecha_fin IS NULL";

        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, idPaciente);

        ResultSet rs = ps.executeQuery();

        Ciclo c = null;

        if (rs.next()) {
            c = new Ciclo();
            c.setId(rs.getInt("id"));
            c.setIdPaciente(rs.getInt("id_paciente"));
            c.setFechaInicio(rs.getString("fecha_inicio"));
            c.setFechaFin(rs.getString("fecha_fin"));
            c.setFechaPrevistaPuncion(rs.getString("fecha_prevista_puncion"));
            c.setEstradiol((Double) rs.getObject("estradiol"));
            c.setProgesterona((Double) rs.getObject("progesterona"));
        }

        rs.close();
        ps.close();
        conn.close();

        return c;
    }
    public static Ciclo obtenerUltimoCicloPorPaciente(int idPaciente) throws Exception {

        Connection conn = Database.getConnection();

        String sql = """
        SELECT * FROM ciclo
        WHERE id_paciente = ?
        ORDER BY id DESC
        LIMIT 1
    """;

        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, idPaciente);

        ResultSet rs = ps.executeQuery();

        Ciclo c = null;

        if (rs.next()) {
            c = new Ciclo();
            c.setId(rs.getInt("id"));
            c.setIdPaciente(rs.getInt("id_paciente"));
            c.setFechaInicio(rs.getString("fecha_inicio"));
            c.setFechaFin(rs.getString("fecha_fin"));
            c.setFechaPrevistaPuncion(rs.getString("fecha_prevista_puncion"));
            c.setEstradiol((Double) rs.getObject("estradiol"));
            c.setProgesterona((Double) rs.getObject("progesterona"));
        }

        rs.close();
        ps.close();
        conn.close();

        return c;
    }
}