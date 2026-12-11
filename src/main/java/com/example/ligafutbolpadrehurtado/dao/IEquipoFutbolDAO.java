package com.example.ligafutbolpadrehurtado.dao;

import com.example.ligafutbolpadrehurtado.model.DatoInvalidoException;
import com.example.ligafutbolpadrehurtado.model.EquipoFutbol;
import java.sql.SQLException;
import java.util.List;

public interface IEquipoFutbolDAO {
    List<EquipoFutbol> listarTodos() throws SQLException, DatoInvalidoException;
    boolean existeCodigo(String codigo) throws SQLException;
    boolean insertar(EquipoFutbol eq) throws SQLException;
    boolean actualizar(EquipoFutbol eq) throws SQLException;
    boolean eliminar(String codigo) throws SQLException;
}
