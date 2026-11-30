package Controlador;

import Conexion.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import Interfaces.IEliminable;


public class UsuarioDao implements IEliminable {

    // Antes: Conexion cn = new Conexion();
    Conexion cn = Conexion.getInstancia();

    public Connection obtenerConexion() throws SQLException {
        // Antes: Conexion conexion = new Conexion(); return conexion.getConnection();
        return Conexion.getInstancia().getConnection();
    }

    @Override
    public boolean eliminar(int id) {
        String sql = "DELETE FROM usuarios WHERE id = ?";

        try (Connection con = obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
