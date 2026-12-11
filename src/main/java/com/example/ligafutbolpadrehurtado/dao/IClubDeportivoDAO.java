package com.example.ligafutbolpadrehurtado.dao;

import com.example.ligafutbolpadrehurtado.model.ClubDeportivo;
import com.example.ligafutbolpadrehurtado.model.DatoInvalidoException;
import java.sql.SQLException;
import java.util.List;

public interface IClubDeportivoDAO {
    List<ClubDeportivo> listarTodos() throws SQLException, DatoInvalidoException;
    boolean insertar(ClubDeportivo club) throws SQLException;
}
