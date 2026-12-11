package com.example.ligafutbolpadrehurtado.controller;

import com.example.ligafutbolpadrehurtado.HelloApplication;
import com.example.ligafutbolpadrehurtado.model.EquipoFutbol;
import com.example.ligafutbolpadrehurtado.repository.EquipoFutbolRepository;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.util.Optional;

public class MainController {

    @FXML private TextField txtBuscar;
    @FXML private ComboBox<String> cmbFiltroTipo;
    @FXML private TableView<EquipoFutbol> tablaEquipos;
    @FXML private TableColumn<EquipoFutbol, String> colCodigo;
    @FXML private TableColumn<EquipoFutbol, String> colNombre;
    @FXML private TableColumn<EquipoFutbol, String> colTipo;
    @FXML private TableColumn<EquipoFutbol, String> colClub;
    @FXML private TableColumn<EquipoFutbol, String> colEstado;
    @FXML private TableColumn<EquipoFutbol, Number> colCosto;
    @FXML private Label lblTotalEquipos;
    @FXML private Label lblSumaCostos;

    private final EquipoFutbolRepository equipoRepo = new EquipoFutbolRepository();
    private final ObservableList<EquipoFutbol> listaMaestra = FXCollections.observableArrayList();
    private FilteredList<EquipoFutbol> listaFiltrada;

    @FXML
    public void initialize() {
        configurarTabla();
        cmbFiltroTipo.setItems(FXCollections.observableArrayList("Todos", "Fútbol 11", "Futbolito", "Futsal"));
        cmbFiltroTipo.setValue("Todos");

        listaFiltrada = new FilteredList<>(listaMaestra, p -> true);
        tablaEquipos.setItems(listaFiltrada);

        txtBuscar.textProperty().addListener((obs, oldVal, newVal) -> aplicarFiltros());
        cmbFiltroTipo.valueProperty().addListener((obs, oldVal, newVal) -> aplicarFiltros());

        cargarDatos();
    }

    private void configurarTabla() {
        colCodigo.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getCodigo()));
        colNombre.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getNombre()));
        colTipo.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getTipoNombre()));
        colClub.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getClub().getNombre()));
        colEstado.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getEstado()));
        colCosto.setCellValueFactory(data -> new SimpleIntegerProperty(data.getValue().calcularCostoInscripcion()));
    }

    public void cargarDatos() {
        try {
            listaMaestra.setAll(equipoRepo.obtenerTodos());
            actualizarIndicadores();
        } catch (Exception e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error de Base de Datos", e.getMessage());
        }
    }

    private void aplicarFiltros() {
        String filtroTexto = txtBuscar.getText() == null ? "" : txtBuscar.getText().trim().toLowerCase();
        String tipoSeleccionado = cmbFiltroTipo.getValue();

        listaFiltrada.setPredicate(eq -> {
            boolean coincideTipo = "Todos".equals(tipoSeleccionado) || eq.getTipoNombre().equals(tipoSeleccionado);
            boolean coincideTexto = filtroTexto.isEmpty()
                    || eq.getCodigo().toLowerCase().contains(filtroTexto)
                    || eq.getClub().getNombre().toLowerCase().contains(filtroTexto)
                    || eq.getClub().getRut().toLowerCase().contains(filtroTexto);
            return coincideTipo && coincideTexto;
        });
        actualizarIndicadores();
    }

    private void actualizarIndicadores() {
        int total = listaFiltrada.size();
        int suma = listaFiltrada.stream().mapToInt(EquipoFutbol::calcularCostoInscripcion).sum();
        lblTotalEquipos.setText("Equipos registrados: " + total);
        lblSumaCostos.setText("Recaudación total: $" + suma);
    }

    @FXML
    private void onNuevoEquipo() {
        abrirFormulario(null);
    }

    @FXML
    private void onEditarEquipo() {
        EquipoFutbol seleccionado = tablaEquipos.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarAlerta(Alert.AlertType.WARNING, "Selección requerida", "Seleccione un equipo de la tabla para editar.");
            return;
        }
        abrirFormulario(seleccionado);
    }

    @FXML
    private void onEliminarEquipo() {
        EquipoFutbol seleccionado = tablaEquipos.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarAlerta(Alert.AlertType.WARNING, "Selección requerida", "Seleccione un equipo de la tabla para eliminar.");
            return;
        }

        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION);
        confirm.setTitle("Confirmar eliminación");
        confirm.setHeaderText("¿Eliminar el equipo " + seleccionado.getNombre() + " (" + seleccionado.getCodigo() + ")?");
        confirm.setContentText("Esta acción no se puede deshacer.");

        Optional<ButtonType> res = confirm.showAndWait();
        if (res.isPresent() && res.get() == ButtonType.OK) {
            try {
                equipoRepo.borrar(seleccionado.getCodigo());
                cargarDatos();
            } catch (Exception e) {
                mostrarAlerta(Alert.AlertType.ERROR, "Error al eliminar", e.getMessage());
            }
        }
    }

    private void abrirFormulario(EquipoFutbol equipoEditar) {
        try {
            FXMLLoader loader = new FXMLLoader(HelloApplication.class.getResource("form-view.fxml"));
            Scene scene = new Scene(loader.load(), 620, 650);
            scene.getStylesheets().add(HelloApplication.class.getResource("styles.css").toExternalForm());

            FormController controller = loader.getController();
            controller.setEquipoEditar(equipoEditar);

            Stage stage = new Stage();
            stage.setTitle(equipoEditar == null ? "Registrar Nuevo Equipo" : "Editar Equipo: " + equipoEditar.getCodigo());
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.setScene(scene);
            stage.showAndWait();

            cargarDatos();
        } catch (Exception e) {
            e.printStackTrace();
            mostrarAlerta(Alert.AlertType.ERROR, "Error", "No se pudo abrir el formulario: " + e.getMessage());
        }
    }

    private void mostrarAlerta(Alert.AlertType tipo, String titulo, String mensaje) {
        Alert alert = new Alert(tipo);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }
}