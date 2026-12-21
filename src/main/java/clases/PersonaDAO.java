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
    
    private static final String SQL_BUSCAR_POR_ID =
            "SELECT id, cedula, nombre, apellido FROM Persona WHERE id = ?";
    
    private static final String SQL_ACTUALIZAR =
            "UPDATE Persona SET cedula = ?, nombre = ?, apellido = ? WHERE id = ?";
    
    private static final String SQL_CREAR =
            "INSERT INTO Persona (cedula, nombre, apellido) VALUES (?, ?, ?)";

    private static final String SQL_ELIMINAR =
            "DELETE FROM Persona WHERE id = ?";
    
    private static final String SQL_EXISTE_CEDULA =
            "SELECT COUNT(*) FROM Persona WHERE cedula = ? AND id <> ?";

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
    
    public Persona buscarPorId(Integer id) throws SQLException {
        try (Connection conexion = Conexion.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(SQL_BUSCAR_POR_ID)) {

            sentencia.setInt(1, id);

            try (ResultSet resultado = sentencia.executeQuery()) {
                if (resultado.next()) {
                    return new Persona(
                            resultado.getInt("id"),
                            resultado.getString("cedula"),
                            resultado.getString("nombre"),
                            resultado.getString("apellido")
                    );
                }
            }
        }

        return null;
    }
    
    public boolean actualizar(Persona persona) throws SQLException {
        try (Connection conexion = Conexion.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(SQL_ACTUALIZAR)) {

            sentencia.setString(1, persona.getCedula());
            sentencia.setString(2, persona.getNombre());
            sentencia.setString(3, persona.getApellido());
            sentencia.setInt(4, persona.getId());

            return sentencia.executeUpdate() > 0;
        }
    }
    
    public boolean crear(Persona persona) throws SQLException {
        try (Connection conexion = Conexion.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(SQL_CREAR)) {

            sentencia.setString(1, persona.getCedula());
            sentencia.setString(2, persona.getNombre());
            sentencia.setString(3, persona.getApellido());

            return sentencia.executeUpdate() > 0;
        }
    }

    public boolean eliminar(Integer id) throws SQLException {
        try (Connection conexion = Conexion.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(SQL_ELIMINAR)) {

            sentencia.setInt(1, id);

            return sentencia.executeUpdate() > 0;
        }
    }
    
    public boolean existeCedula(String cedula, Integer idExcluir) throws SQLException {
        try (Connection conexion = Conexion.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(SQL_EXISTE_CEDULA)) {

            sentencia.setString(1, cedula);
            sentencia.setInt(2, idExcluir == null ? 0 : idExcluir);

            try (ResultSet resultado = sentencia.executeQuery()) {
                return resultado.next() && resultado.getInt(1) > 0;
            }
        }
    }
    
    
}