package com.example.ligafutbolpadrehurtado.model;

import java.util.List;

public class Futbol11 extends EquipoFutbol {
    public static final List<String> CATEGORIAS = List.of("Juvenil", "Adulto", "Senior");
    public static final List<String> CANCHAS = List.of("Césped natural", "Césped sintético", "Tierra");

    private String categoria;
    private String tipoCancha;

    public Futbol11(String codigo, String nombre, int cantidadJugadores, String colorCamiseta,
                    String rama, String estado, ClubDeportivo club, String categoria, String tipoCancha)
                    throws DatoInvalidoException {
        super(codigo, nombre, cantidadJugadores, colorCamiseta, rama, estado, club);
        setCategoria(categoria);
        setTipoCancha(tipoCancha);
    }

    @Override
    public int calcularCostoInscripcion() {
        int costo = 45000;
        if ("Césped sintético".equals(tipoCancha)) costo += 10000;
        if ("Juvenil".equals(categoria)) costo -= 8000;
        return costo;
    }

    @Override
    public String getTipoNombre() { return "Fútbol 11"; }

    @Override
    public boolean cumpleMinimoJugadores() { return getCantidadJugadores() >= 11; }

    @Override
    public int calcularTarifaArbitraje() { return 30000; }

    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) throws DatoInvalidoException {
        if (!CATEGORIAS.contains(categoria)) {
            throw new DatoInvalidoException("Categoría de Fútbol 11 inválida.");
        }
        this.categoria = categoria;
    }

    public String getTipoCancha() { return tipoCancha; }
    public void setTipoCancha(String tipoCancha) throws DatoInvalidoException {
        if (!CANCHAS.contains(tipoCancha)) {
            throw new DatoInvalidoException("Tipo de cancha inválido.");
        }
        this.tipoCancha = tipoCancha;
    }
}
