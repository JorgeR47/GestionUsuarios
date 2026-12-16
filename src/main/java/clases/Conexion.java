package clases;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {

    private static final String URL =
            "jdbc:mysql://localhost:3306/gestion_usuarios"
            + "?useSSL=false&serverTimezone=UTC&characterEncoding=UTF-8";

    private static final String USUARIO = "root";
    private static final String CONTRASENA = "123456";

    public static Connection obtenerConexion() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new SQLException(
                    "Tomcat no tiene disponible el conector JDBC de MySQL", e
            );
        }

        return DriverManager.getConnection(URL, USUARIO, CONTRASENA);
    }
}