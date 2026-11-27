package com.example.ligafutbolpadrehurtado.model;

import java.util.List;

public abstract class EquipoFutbol implements IValidableTorneo {
    public static final List<String> RAMAS_VALIDAS = List.of("Masculino", "Femenino", "Mixto");
    public static final List<String> ESTADOS_ORDENADOS = List.of(
        "Inscrito", "Nómina Validada", "Habilitado para Jugar", "Participación Finalizada"
    );

    private final String codigo;
    private String nombre;
    private int cantidadJugadores;
    private String colorCamiseta;
    private String rama;
    private String estado;
    private ClubDeportivo club;

    public EquipoFutbol(String codigo, String nombre, int cantidadJugadores,
                        String colorCamiseta, String rama, String estado, ClubDeportivo club)
                        throws DatoInvalidoException {
        if (codigo == null || !codigo.matches("^FUT-[A-Z]{3}\\d{3}$")) {
            throw new DatoInvalidoException("El código debe respetar el formato FUT-XXX000 (ej: FUT-HUR001).");
        }
        this.codigo = codigo;
        setNombre(nombre);
        setCantidadJugadores(cantidadJugadores);
        setColorCamiseta(colorCamiseta);
        setRama(rama);
        setEstado(estado == null ? ESTADOS_ORDENADOS.get(0) : estado);
        setClub(club);
    }

    public abstract int calcularCostoInscripcion();
    public abstract String getTipoNombre();

    public String getCodigo() { return codigo; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) throws DatoInvalidoException {
        if (nombre == null || nombre.trim().length() < 3 || nombre.trim().length() > 40) {
            throw new DatoInvalidoException("El nombre del equipo debe tener entre 3 y 40 caracteres.");
        }
        this.nombre = nombre.trim();
    }

    public int getCantidadJugadores() { return cantidadJugadores; }
    public void setCantidadJugadores(int cantidadJugadores) throws DatoInvalidoException {
        if (cantidadJugadores < 5 || cantidadJugadores > 25) {
            throw new DatoInvalidoException("La cantidad de jugadores debe estar entre 5 y 25.");
        }
        this.cantidadJugadores = cantidadJugadores;
    }

    public String getColorCamiseta() { return colorCamiseta; }
    public void setColorCamiseta(String colorCamiseta) throws DatoInvalidoException {
        if (colorCamiseta == null || colorCamiseta.trim().length() < 3 || colorCamiseta.trim().length() > 20) {
            throw new DatoInvalidoException("El color de camiseta debe tener entre 3 y 20 caracteres.");
        }
        this.colorCamiseta = colorCamiseta.trim();
    }

    public String getRama() { return rama; }
    public void setRama(String rama) throws DatoInvalidoException {
        if (rama == null || !RAMAS_VALIDAS.contains(rama)) {
            throw new DatoInvalidoException("Debe seleccionar una rama válida (Masculino, Femenino o Mixto).");
        }
        this.rama = rama;
    }

    public String getEstado() { return estado; }
    public void setEstado(String estado) throws DatoInvalidoException {
        if (estado == null || !ESTADOS_ORDENADOS.contains(estado)) {
            throw new DatoInvalidoException("El estado seleccionado no es válido.");
        }
        this.estado = estado;
    }

    public ClubDeportivo getClub() { return club; }
    public void setClub(ClubDeportivo club) throws DatoInvalidoException {
        if (club == null) {
            throw new DatoInvalidoException("Todo equipo debe estar asociado a un Club Deportivo.");
        }
        this.club = club;
    }
}
