package com.example.ligafutbolpadrehurtado.dao;

import com.example.ligafutbolpadrehurtado.conexion.ConexionBD;
import com.example.ligafutbolpadrehurtado.model.*;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EquipoFutbolDAO implements IEquipoFutbolDAO {

    @Override
    public List<EquipoFutbol> listarTodos() throws SQLException, DatoInvalidoException {
        List<EquipoFutbol> lista = new ArrayList<>();
        String sql = """
            SELECT e.*, c.nombre AS nombre_club, c.sector, c.telefono
            FROM equipo_futbol e
            INNER JOIN club_deportivo c ON e.rut_club = c.rut
            ORDER BY e.codigo
            """;

        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                ClubDeportivo club = new ClubDeportivo(
                        rs.getString("rut_club"),
                        rs.getString("nombre_club"),
                        rs.getString("sector"),
                        rs.getString("telefono")
                );
                lista.add(mapearEquipo(rs, club));
            }
        }
        return lista;
    }

    @Override
    public boolean existeCodigo(String codigo) throws SQLException {
        String sql = "SELECT 1 FROM equipo_futbol WHERE codigo = ?";
        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, codigo);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        }
    }

    @Override
    public boolean insertar(EquipoFutbol eq) throws SQLException {
        String sql = """
            INSERT INTO equipo_futbol (
                codigo, tipo_equipo, nombre, cantidad_jugadores, color_camiseta,
                rama, estado, costo_inscripcion, rut_club,
                categoria, tipo_cancha, horario_preferente, partidos_previos,
                nivel_competitivo, requiere_petos
            ) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
            """;

        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            cargarParametros(ps, eq, true);
            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public boolean actualizar(EquipoFutbol eq) throws SQLException {
        String sql = """
            UPDATE equipo_futbol SET
                tipo_equipo = ?, nombre = ?, cantidad_jugadores = ?, color_camiseta = ?,
                rama = ?, estado = ?, costo_inscripcion = ?, rut_club = ?,
                categoria = ?, tipo_cancha = ?, horario_preferente = ?, partidos_previos = ?,
                nivel_competitivo = ?, requiere_petos = ?
            WHERE codigo = ?
            """;

        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            cargarParametros(ps, eq, false);
            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public boolean eliminar(String codigo) throws SQLException {
        String sql = "DELETE FROM equipo_futbol WHERE codigo = ?";
        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, codigo);
            return ps.executeUpdate() > 0;
        }
    }

    private void cargarParametros(PreparedStatement ps, EquipoFutbol eq, boolean esInsert) throws SQLException {
        int idx = 1;
        if (esInsert) {
            ps.setString(idx++, eq.getCodigo());
        }

        if (eq instanceof Futbol11) ps.setString(idx++, "FUTBOL_11");
        else if (eq instanceof Futbolito) ps.setString(idx++, "FUTBOLITO");
        else ps.setString(idx++, "FUTSAL");

        ps.setString(idx++, eq.getNombre());
        ps.setInt(idx++, eq.getCantidadJugadores());
        ps.setString(idx++, eq.getColorCamiseta());
        ps.setString(idx++, eq.getRama());
        ps.setString(idx++, eq.getEstado());
        ps.setInt(idx++, eq.calcularCostoInscripcion());
        ps.setString(idx++, eq.getClub().getRut());

        ps.setNull(idx, Types.VARCHAR);
        ps.setNull(idx + 1, Types.VARCHAR);
        ps.setNull(idx + 2, Types.VARCHAR);
        ps.setNull(idx + 3, Types.INTEGER);
        ps.setNull(idx + 4, Types.VARCHAR);
        ps.setNull(idx + 5, Types.BOOLEAN);

        if (eq instanceof Futbol11 f11) {
            ps.setString(idx, f11.getCategoria());
            ps.setString(idx + 1, f11.getTipoCancha());
        } else if (eq instanceof Futbolito f7) {
            ps.setString(idx + 2, f7.getHorarioPreferente());
            ps.setInt(idx + 3, f7.getPartidosPrevios());
        } else if (eq instanceof Futsal fs) {
            ps.setString(idx + 4, fs.getNivelCompetitivo());
            ps.setBoolean(idx + 5, fs.isRequierePetos());
        }

        if (!esInsert) {
            ps.setString(idx + 6, eq.getCodigo());
        }
    }

    private EquipoFutbol mapearEquipo(ResultSet rs, ClubDeportivo club) throws SQLException, DatoInvalidoException {
        String tipo = rs.getString("tipo_equipo");
        String codigo = rs.getString("codigo");
        String nombre = rs.getString("nombre");
        int jugadores = rs.getInt("cantidad_jugadores");
        String color = rs.getString("color_camiseta");
        String rama = rs.getString("rama");
        String estado = rs.getString("estado");

        return switch (tipo) {
            case "FUTBOL_11" -> new Futbol11(
                    codigo, nombre, jugadores, color, rama, estado, club,
                    rs.getString("categoria"), rs.getString("tipo_cancha")
            );
            case "FUTBOLITO" -> new Futbolito(
                    codigo, nombre, jugadores, color, rama, estado, club,
                    rs.getString("horario_preferente"), rs.getInt("partidos_previos")
            );
            case "FUTSAL" -> new Futsal(
                    codigo, nombre, jugadores, color, rama, estado, club,
                    rs.getString("nivel_competitivo"), rs.getBoolean("requiere_petos")
            );
            default -> throw new DatoInvalidoException("Tipo de equipo desconocido en BD: " + tipo);
        };
    }
}