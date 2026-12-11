package com.example.ligafutbolpadrehurtado.repository;

import com.example.ligafutbolpadrehurtado.dao.EquipoFutbolDAO;
import com.example.ligafutbolpadrehurtado.dao.IEquipoFutbolDAO;
import com.example.ligafutbolpadrehurtado.model.DatoInvalidoException;
import com.example.ligafutbolpadrehurtado.model.EquipoFutbol;
import java.sql.SQLException;
import java.util.List;

public class EquipoFutbolRepository {

    private final IEquipoFutbolDAO equipoDAO;

    public EquipoFutbolRepository() {
        this.equipoDAO = new EquipoFutbolDAO();
    }

    public EquipoFutbolRepository(IEquipoFutbolDAO equipoDAO) {
        this.equipoDAO = equipoDAO;
    }

    public List<EquipoFutbol> obtenerTodos() throws SQLException, DatoInvalidoException {
        return equipoDAO.listarTodos();
    }

    public boolean existeCodigo(String codigo) throws SQLException {
        return equipoDAO.existeCodigo(codigo);
    }

    public boolean guardar(EquipoFutbol equipo) throws SQLException {
        return equipoDAO.insertar(equipo);
    }

    public boolean modificar(EquipoFutbol equipo) throws SQLException {
        return equipoDAO.actualizar(equipo);
    }

    public boolean borrar(String codigo) throws SQLException {
        return equipoDAO.eliminar(codigo);
    }
}
