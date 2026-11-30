package Conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Patrón Singleton: existe una única instancia de Conexion
 * que centraliza los datos de acceso a MySQL.
 */
public class Conexion {

    private static Conexion instancia;

    private static final String URL = "jdbc:mysql://localhost:3306/sistemaventa";
    private static final String USER = "root";
    private static final String PASS = "";

    // Constructor privado: impide hacer "new Conexion()" desde otras clases
    private Conexion() {
    }

    // Punto de acceso global (seguro para hilos)
    public static synchronized Conexion getInstancia() {
        if (instancia == null) {
            instancia = new Conexion();
        }
        return instancia;
    }

    public Connection getConnection() {
        try {
            return DriverManager.getConnection(URL, USER, PASS);
        } catch (SQLException e) {
            System.out.println(e.toString());
        }
        return null;
    }
}
