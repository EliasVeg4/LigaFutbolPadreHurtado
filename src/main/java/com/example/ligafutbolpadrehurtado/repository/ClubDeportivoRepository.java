package com.example.ligafutbolpadrehurtado.repository;

import com.example.ligafutbolpadrehurtado.dao.ClubDeportivoDAO;
import com.example.ligafutbolpadrehurtado.dao.IClubDeportivoDAO;
import com.example.ligafutbolpadrehurtado.model.ClubDeportivo;
import com.example.ligafutbolpadrehurtado.model.DatoInvalidoException;

import java.sql.SQLException;
import java.util.List;

public class ClubDeportivoRepository {

    private final IClubDeportivoDAO clubDAO;

    public ClubDeportivoRepository() {
        this.clubDAO = new ClubDeportivoDAO();
    }

    public ClubDeportivoRepository(IClubDeportivoDAO clubDAO) {
        this.clubDAO = clubDAO;
    }

    public List<ClubDeportivo> obtenerTodos() throws SQLException, DatoInvalidoException {
        return clubDAO.listarTodos();
    }

    public boolean guardar(ClubDeportivo club) throws SQLException {
        return clubDAO.insertar(club);
    }
}
