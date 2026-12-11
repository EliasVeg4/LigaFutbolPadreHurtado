package com.example.ligafutbolpadrehurtado.controller;

import com.example.ligafutbolpadrehurtado.model.*;
import com.example.ligafutbolpadrehurtado.repository.ClubDeportivoRepository;
import com.example.ligafutbolpadrehurtado.repository.EquipoFutbolRepository;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class FormController {

    @FXML private ComboBox<String> cmbTipo;
    @FXML private TextField txtCodigo;
    @FXML private TextField txtNombre;
    @FXML private Spinner<Integer> spnJugadores;
    @FXML private TextField txtColor;
    @FXML private ComboBox<String> cmbRama;
    @FXML private ComboBox<String> cmbEstado;


    @FXML private CheckBox chkNuevoClub;
    @FXML private ComboBox<ClubDeportivo> cmbClub;
    @FXML private VBox boxNuevoClub;
    @FXML private TextField txtRutClub;
    @FXML private TextField txtNombreClub;
    @FXML private ComboBox<String> cmbSectorClub;
    @FXML private TextField txtTelefonoClub;


    @FXML private VBox boxFutbol11;
    @FXML private ComboBox<String> cmbCategoriaF11;
    @FXML private ComboBox<String> cmbCanchaF11;

    @FXML private VBox boxFutbolito;
    @FXML private ComboBox<String> cmbHorarioF7;
    @FXML private Spinner<Integer> spnPartidosF7;

    @FXML private VBox boxFutsal;
    @FXML private ComboBox<String> cmbNivelFs;
    @FXML private CheckBox chkPetosFs;

    private final ClubDeportivoRepository clubRepo = new ClubDeportivoRepository();
    private final EquipoFutbolRepository equipoRepo = new EquipoFutbolRepository();
    private EquipoFutbol equipoEditar;

    @FXML
    public void initialize() {
        cmbTipo.setItems(FXCollections.observableArrayList("Fútbol 11", "Futbolito", "Futsal"));
        cmbRama.setItems(FXCollections.observableArrayList(EquipoFutbol.RAMAS_VALIDAS));
        cmbEstado.setItems(FXCollections.observableArrayList(EquipoFutbol.ESTADOS_ORDENADOS));
        cmbEstado.setValue(EquipoFutbol.ESTADOS_ORDENADOS.get(0));
        cmbEstado.setDisable(true);

        spnJugadores.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(5, 25, 11));
        spnPartidosF7.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(0, 50, 0));

        cmbSectorClub.setItems(FXCollections.observableArrayList(ClubDeportivo.SECTORES_VALIDOS));
        cmbCategoriaF11.setItems(FXCollections.observableArrayList(Futbol11.CATEGORIAS));
        cmbCanchaF11.setItems(FXCollections.observableArrayList(Futbol11.CANCHAS));
        cmbHorarioF7.setItems(FXCollections.observableArrayList(Futbolito.HORARIOS));
        cmbNivelFs.setItems(FXCollections.observableArrayList(Futsal.NIVELES));

        cargarClubes();

        cmbTipo.valueProperty().addListener((obs, oldVal, newVal) -> actualizarPanelTipo(newVal));
        chkNuevoClub.selectedProperty().addListener((obs, oldVal, isNuevo) -> {
            boxNuevoClub.setVisible(isNuevo);
            boxNuevoClub.setManaged(isNuevo);
            cmbClub.setDisable(isNuevo);
        });

        cmbTipo.setValue("Fútbol 11");
    }

    private void cargarClubes() {
        try {
            cmbClub.setItems(FXCollections.observableArrayList(clubRepo.obtenerTodos()));
        } catch (Exception e) {
            mostrarError("Error al cargar clubes: " + e.getMessage());
        }
    }

    private void actualizarPanelTipo(String tipo) {
        boolean esF11 = "Fútbol 11".equals(tipo);
        boolean esF7 = "Futbolito".equals(tipo);
        boolean esFs = "Futsal".equals(tipo);

        boxFutbol11.setVisible(esF11);
        boxFutbol11.setManaged(esF11);
        boxFutbol11.setDisable(!esF11);

        boxFutbolito.setVisible(esF7);
        boxFutbolito.setManaged(esF7);
        boxFutbolito.setDisable(!esF7);

        boxFutsal.setVisible(esFs);
        boxFutsal.setManaged(esFs);
        boxFutsal.setDisable(!esFs);
    }

    public void setEquipoEditar(EquipoFutbol eq) {
        this.equipoEditar = eq;
        if (eq == null) return;

        txtCodigo.setText(eq.getCodigo());
        txtCodigo.setDisable(true); // C5 y RF4: identificador no editable
        txtNombre.setText(eq.getNombre());
        spnJugadores.getValueFactory().setValue(eq.getCantidadJugadores());
        txtColor.setText(eq.getColorCamiseta());
        cmbRama.setValue(eq.getRama());
        cmbEstado.setValue(eq.getEstado());
        cmbEstado.setDisable(false);

        for (ClubDeportivo c : cmbClub.getItems()) {
            if (c.getRut().equals(eq.getClub().getRut())) {
                cmbClub.setValue(c);
                break;
            }
        }

        cmbTipo.setValue(eq.getTipoNombre());
        if (eq instanceof Futbol11 f11) {
            cmbCategoriaF11.setValue(f11.getCategoria());
            cmbCanchaF11.setValue(f11.getTipoCancha());
        } else if (eq instanceof Futbolito f7) {
            cmbHorarioF7.setValue(f7.getHorarioPreferente());
            spnPartidosF7.getValueFactory().setValue(f7.getPartidosPrevios());
        } else if (eq instanceof Futsal fs) {
            cmbNivelFs.setValue(fs.getNivelCompetitivo());
            chkPetosFs.setSelected(fs.isRequierePetos());
        }
    }

    @FXML
    private void onGuardar() {
        try {
            ClubDeportivo clubSeleccionado;
            if (chkNuevoClub.isSelected()) {
                clubSeleccionado = new ClubDeportivo(
                        txtRutClub.getText(),
                        txtNombreClub.getText(),
                        cmbSectorClub.getValue(),
                        txtTelefonoClub.getText()
                );
                clubRepo.guardar(clubSeleccionado);
            } else {
                clubSeleccionado = cmbClub.getValue();
            }

            String codigo = txtCodigo.getText().trim().toUpperCase();
            if (equipoEditar == null && equipoRepo.existeCodigo(codigo)) {
                throw new DatoInvalidoException("Ya existe un equipo registrado con el código " + codigo);
            }

            String tipo = cmbTipo.getValue();
            String nombre = txtNombre.getText();
            int jugadores = spnJugadores.getValue();
            String color = txtColor.getText();
            String rama = cmbRama.getValue();
            String estado = cmbEstado.getValue();

            EquipoFutbol equipo = switch (tipo) {
                case "Fútbol 11" -> new Futbol11(
                        codigo, nombre, jugadores, color, rama, estado, clubSeleccionado,
                        cmbCategoriaF11.getValue(), cmbCanchaF11.getValue()
                );
                case "Futbolito" -> new Futbolito(
                        codigo, nombre, jugadores, color, rama, estado, clubSeleccionado,
                        cmbHorarioF7.getValue(), spnPartidosF7.getValue()
                );
                case "Futsal" -> new Futsal(
                        codigo, nombre, jugadores, color, rama, estado, clubSeleccionado,
                        cmbNivelFs.getValue(), chkPetosFs.isSelected()
                );
                default -> throw new DatoInvalidoException("Debe seleccionar un tipo de equipo.");
            };

            if (equipoEditar == null) {
                equipoRepo.guardar(equipo);
            } else {
                equipoRepo.modificar(equipo);
            }

            cerrarVentana();
        } catch (DatoInvalidoException e) {
            mostrarError(e.getMessage());
        } catch (Exception e) {
            mostrarError("Error al guardar en base de datos: " + e.getMessage());
        }
    }

    @FXML
    private void onCancelar() {
        cerrarVentana();
    }

    private void cerrarVentana() {
        ((Stage) txtCodigo.getScene().getWindow()).close();
    }

    private void mostrarError(String mensaje) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Validación / Error");
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }
}