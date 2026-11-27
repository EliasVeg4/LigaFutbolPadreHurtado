package com.example.ligafutbolpadrehurtado.model;

import java.util.List;

public class Futsal extends EquipoFutbol {
    public static final List<String> NIVELES = List.of("Recreativo", "Competitivo");

    private String nivelCompetitivo;
    private boolean requierePetos;

    public Futsal(String codigo, String nombre, int cantidadJugadores, String colorCamiseta,
                  String rama, String estado, ClubDeportivo club, String nivelCompetitivo, boolean requierePetos)
                  throws DatoInvalidoException {
        super(codigo, nombre, cantidadJugadores, colorCamiseta, rama, estado, club);
        setNivelCompetitivo(nivelCompetitivo);
        this.requierePetos = requierePetos;
    }

    @Override
    public int calcularCostoInscripcion() {
        int costo = 22000;
        if ("Competitivo".equals(nivelCompetitivo)) costo += 4000;
        if (requierePetos) costo += 3000;
        return costo;
    }

    @Override
    public String getTipoNombre() { return "Futsal"; }

    @Override
    public boolean cumpleMinimoJugadores() { return getCantidadJugadores() >= 5; }

    @Override
    public int calcularTarifaArbitraje() { return 15000; }

    public String getNivelCompetitivo() { return nivelCompetitivo; }
    public void setNivelCompetitivo(String nivelCompetitivo) throws DatoInvalidoException {
        if (!NIVELES.contains(nivelCompetitivo)) {
            throw new DatoInvalidoException("Nivel competitivo inválido.");
        }
        this.nivelCompetitivo = nivelCompetitivo;
    }

    public boolean isRequierePetos() { return requierePetos; }
    public void setRequierePetos(boolean requierePetos) { this.requierePetos = requierePetos; }
}
