package com.example.ligafutbolpadrehurtado.model;

import java.util.List;

public class ClubDeportivo {
    public static final List<String> SECTORES_VALIDOS = List.of(
        "Centro", "Santa Rosa de Chena", "El Trebal", "Los Silos", "La Laguna"
    );

    private String rut;
    private String nombre;
    private String sector;
    private String telefono;

    public ClubDeportivo(String rut, String nombre, String sector, String telefono) throws DatoInvalidoException {
        setRut(rut);
        setNombre(nombre);
        setSector(sector);
        setTelefono(telefono);
    }

    public String getRut() { return rut; }
    public void setRut(String rut) throws DatoInvalidoException {
        if (rut == null || !rut.matches("^\\d{1,2}\\.\\d{3}\\.\\d{3}-[0-9kK]$")) {
            throw new DatoInvalidoException("El RUT del club debe tener formato válido (ej: 65.123.456-7).");
        }
        this.rut = rut.toUpperCase();
    }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) throws DatoInvalidoException {
        if (nombre == null || nombre.trim().length() < 3 || nombre.trim().length() > 80) {
            throw new DatoInvalidoException("El nombre del club debe tener entre 3 y 80 caracteres.");
        }
        this.nombre = nombre.trim();
    }

    public String getSector() { return sector; }
    public void setSector(String sector) throws DatoInvalidoException {
        if (sector == null || !SECTORES_VALIDOS.contains(sector)) {
            throw new DatoInvalidoException("Debe seleccionar un sector válido de Padre Hurtado.");
        }
        this.sector = sector;
    }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) throws DatoInvalidoException {
        if (telefono == null || !telefono.matches("^\\d{9}$")) {
            throw new DatoInvalidoException("El teléfono del delegado debe tener exactamente 9 dígitos.");
        }
        this.telefono = telefono;
    }

    @Override
    public String toString() {
        return nombre + " (" + rut + ")";
    }
}
