package com.example.ligafutbolpadrehurtado.model;

import java.util.List;

public class Futbolito extends EquipoFutbol {
    public static final List<String> HORARIOS = List.of("Diurno", "Vespertino", "Nocturno");

    private String horarioPreferente;
    private int partidosPrevios;

    public Futbolito(String codigo, String nombre, int cantidadJugadores, String colorCamiseta,
                     String rama, String estado, ClubDeportivo club, String horarioPreferente, int partidosPrevios)
                     throws DatoInvalidoException {
        super(codigo, nombre, cantidadJugadores, colorCamiseta, rama, estado, club);
        setHorarioPreferente(horarioPreferente);
        setPartidosPrevios(partidosPrevios);
    }

    @Override
    public int calcularCostoInscripcion() {
        int costo = 30000;
        if ("Nocturno".equals(horarioPreferente)) costo += 5000;
        return costo;
    }

    @Override
    public String getTipoNombre() { return "Futbolito"; }

    @Override
    public boolean cumpleMinimoJugadores() { return getCantidadJugadores() >= 7; }

    @Override
    public int calcularTarifaArbitraje() { return 18000; }

    public String getHorarioPreferente() { return horarioPreferente; }
    public void setHorarioPreferente(String horarioPreferente) throws DatoInvalidoException {
        if (!HORARIOS.contains(horarioPreferente)) {
            throw new DatoInvalidoException("Horario preferente inválido.");
        }
        this.horarioPreferente = horarioPreferente;
    }

    public int getPartidosPrevios() { return partidosPrevios; }
    public void setPartidosPrevios(int partidosPrevios) throws DatoInvalidoException {
        if (partidosPrevios < 0 || partidosPrevios > 50) {
            throw new DatoInvalidoException("Los partidos previos deben estar entre 0 y 50.");
        }
        this.partidosPrevios = partidosPrevios;
    }
}
