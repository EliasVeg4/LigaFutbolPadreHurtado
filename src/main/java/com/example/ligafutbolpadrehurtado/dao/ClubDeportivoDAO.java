package com.example.ligafutbolpadrehurtado.dao;

import com.example.ligafutbolpadrehurtado.conexion.ConexionBD;
import com.example.ligafutbolpadrehurtado.model.ClubDeportivo;
import com.example.ligafutbolpadrehurtado.model.DatoInvalidoException;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ClubDeportivoDAO implements IClubDeportivoDAO {

    @Override
    public List<ClubDeportivo> listarTodos() throws SQLException, DatoInvalidoException {
        List<ClubDeportivo> lista = new ArrayList<>();
        String sql = "SELECT rut, nombre, sector, telefono FROM club_deportivo ORDER BY nombre";

        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                lista.add(new ClubDeportivo(
                        rs.getString("rut"),
                        rs.getString("nombre"),
                        rs.getString("sector"),
                        rs.getString("telefono")
                ));
            }
        }
        return lista;
    }

    @Override
    public boolean insertar(ClubDeportivo club) throws SQLException {
        String sql = "INSERT INTO club_deportivo (rut, nombre, sector, telefono) VALUES (?, ?, ?, ?)";
        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, club.getRut());
            ps.setString(2, club.getNombre());
            ps.setString(3, club.getSector());
            ps.setString(4, club.getTelefono());
            return ps.executeUpdate() > 0;
        }
    }
}