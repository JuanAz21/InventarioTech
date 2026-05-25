package Service;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class conexionBD {

    private static final String HOST   = "localhost";
    private static final int    PUERTO = 3306;
    private static final String BD     = "inventariotech";
    private static final String USER   = "root";
    private static final String CLAVE  = "";

    public static Connection obtenerConexion() {
        Connection con = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            String url = "jdbc:mysql://" + HOST + ":" + PUERTO + "/" + BD
                       + "?useSSL=false&serverTimezone=UTC";
            con = DriverManager.getConnection(url, USER, CLAVE);
        } catch (ClassNotFoundException | SQLException e) {
            System.out.println("Error conexión: " + e.getMessage());
        }
        return con;
    }
}