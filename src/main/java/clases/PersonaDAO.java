package clases;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PersonaDAO {

    private static final String SQL_LISTAR =
            "SELECT id, cedula, nombre, apellido FROM Persona ORDER BY id";

    public List<Persona> listar() throws SQLException {
        List<Persona> personas = new ArrayList<>();

        try (Connection conexion = Conexion.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(SQL_LISTAR);
             ResultSet resultado = sentencia.executeQuery()) {

            while (resultado.next()) {
                Persona persona = new Persona(
                        resultado.getInt("id"),
                        resultado.getString("cedula"),
                        resultado.getString("nombre"),
                        resultado.getString("apellido")
                );

                personas.add(persona);
            }
        }

        return personas;
    }
}