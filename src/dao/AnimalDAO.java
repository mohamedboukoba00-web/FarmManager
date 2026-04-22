package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import modelo.Animal;

public class AnimalDAO {
    private Connection conn;

    public AnimalDAO() {
        this.conn = conexion.ConexionBD.getConnection();
    }

    // Insertar nuevo animal
    public boolean insertar(Animal animal) {
        String sql = "INSERT INTO animales (numero_crotal, especie, raza, fecha_nacimiento, peso_kg, estado_salud, proposito, corral_id) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, animal.getNumeroCrotal());
            pstmt.setString(2, animal.getEspecie());
            pstmt.setString(3, animal.getRaza());
            pstmt.setString(4, animal.getFechaNacimiento().toString());
            pstmt.setDouble(5, animal.getPesoKg());
            pstmt.setString(6, animal.getEstadoSalud());
            pstmt.setString(7, animal.getProposito());
            pstmt.setObject(8, animal.getCorralId());

            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            System.err.println("Error al insertar animal: " + e.getMessage());
            return false;
        }
    }

    // Eliminar animal por ID
    public boolean eliminarPorId(int id) {
        String sql = "DELETE FROM animales WHERE id = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            System.err.println("Error al eliminar animal por ID: " + e.getMessage());
            return false;
        }
    }

    // Eliminar animal por número de crotal
    public boolean eliminarPorCrotal(String crotal) {
        String sql = "DELETE FROM animales WHERE numero_crotal = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, crotal);
            int rowsAffected = pstmt.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            System.err.println("Error al eliminar animal por crotal: " + e.getMessage());
            return false;
        }
    }

    // Listar todos los animales
    public List<Animal> listarTodos() {
        List<Animal> animales = new ArrayList<>();
        String sql = "SELECT * FROM animales";
        try (PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {
                Animal animal = new Animal(
                    rs.getInt("id"),
                    rs.getString("numero_crotal"),
                    rs.getString("especie"),
                    rs.getString("raza"),
                    rs.getDate("fecha_nacimiento").toLocalDate(),
                    rs.getDouble("peso_kg"),
                    rs.getString("estado_salud"),
                    rs.getString("proposito"),
                    rs.getInt("corral_id")
                );
                animales.add(animal);
            }
        } catch (SQLException e) {
            System.err.println("Error al listar animales: " + e.getMessage());
        }
        return animales;
    }

    // Buscar animal por número de crotal
    public Animal buscarPorCrotal(String crotal) {
        String sql = "SELECT * FROM animales WHERE numero_crotal = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, crotal);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return new Animal(
                        rs.getInt("id"),
                        rs.getString("numero_crotal"),
                        rs.getString("especie"),
                        rs.getString("raza"),
                        rs.getDate("fecha_nacimiento").toLocalDate(),
                        rs.getDouble("peso_kg"),
                        rs.getString("estado_salud"),
                        rs.getString("proposito"),
                        rs.getInt("corral_id")
                    );
                }
            }
        } catch (SQLException e) {
            System.err.println("Error al buscar animal por crotal: " + e.getMessage());
        }
        return null;
    }

    // Cerrar conexión
    public void cerrarConexion() {
        try {
            if (conn != null && !conn.isClosed()) {
                conn.close();
                System.out.println("Conexión cerrada exitosamente");
            }
        } catch (SQLException e) {
            System.err.println("Error al cerrar conexión: " + e.getMessage());
        }
    }
}