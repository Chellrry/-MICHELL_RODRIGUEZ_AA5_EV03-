package com.fundacion.dao;

import com.fundacion.model.Animal;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AnimalDAO {

    public void insertarAnimal(Animal animal) {
        String sql = "INSERT INTO animales (nombre, especie, raza, edad, sexo, fecha_ingreso, estado) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, animal.getNombre());
            stmt.setString(2, animal.getEspecie());
            stmt.setString(3, animal.getRaza());
            stmt.setInt(4, animal.getEdad());
            stmt.setString(5, animal.getSexo());

            if (animal.getFechaIngreso() != null) {
                stmt.setDate(6, animal.getFechaIngreso());
            } else {
                stmt.setNull(6, java.sql.Types.DATE);
            }

            stmt.setString(7, animal.getEstado());
            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException("Error al insertar animal en la BD", e);
        }
    }

    public List<Animal> obtenerAnimales() {
        List<Animal> lista = new ArrayList<>();
        String sql = "SELECT * FROM animales";

        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Animal animal = new Animal(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getString("especie"),
                        rs.getString("raza"),
                        rs.getInt("edad"),
                        rs.getString("sexo"),
                        rs.getDate("fecha_ingreso"),
                        rs.getString("estado")
                );
                lista.add(animal);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    public Animal obtenerAnimalPorId(int id) {
        String sql = "SELECT * FROM animales WHERE id = ?";
        Animal animal = null;
        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    animal = new Animal(
                            rs.getInt("id"),
                            rs.getString("nombre"),
                            rs.getString("especie"),
                            rs.getString("raza"),
                            rs.getInt("edad"),
                            rs.getString("sexo"),
                            rs.getDate("fecha_ingreso"),
                            rs.getString("estado")
                    );
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return animal;
    }

    public void actualizarAnimal(Animal animal) {
        String sql = "UPDATE animales SET nombre=?, especie=?, raza=?, edad=?, sexo=?, fecha_ingreso=?, estado=? WHERE id=?";
        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, animal.getNombre());
            stmt.setString(2, animal.getEspecie());
            stmt.setString(3, animal.getRaza());
            stmt.setInt(4, animal.getEdad());
            stmt.setString(5, animal.getSexo());

            if (animal.getFechaIngreso() != null) {
                stmt.setDate(6, animal.getFechaIngreso());
            } else {
                stmt.setNull(6, java.sql.Types.DATE);
            }

            stmt.setString(7, animal.getEstado());
            stmt.setInt(8, animal.getId());
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void eliminarAnimal(int id) {
        String sql = "DELETE FROM animales WHERE id=?";
        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
