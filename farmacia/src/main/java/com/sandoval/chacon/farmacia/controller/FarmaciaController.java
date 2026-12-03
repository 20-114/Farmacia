package com.sandoval.chacon.farmacia.controller;

import com.sandoval.chacon.farmacia.model.Medicamento;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.HBox;

public class FarmaciaController {
    @FXML
    public ComboBox<String> comboTipoMedicamento;
    @FXML
    public CheckBox checkReceta;
    @FXML
    public TextField txtDescripcion;
    @FXML
    public TextField txtAnioVencimiento;
    @FXML
    public TextField txtPrecio;
    @FXML
    public HBox hboxComprimidos;
    @FXML
    public CheckBox checkRecubierto;
    @FXML
    public HBox hboxJarabe;
    @FXML
    public CheckBox checkPediatrico;
    @FXML
    public Button botonAgregar;
    @FXML
    public Button botonActualizar;
    @FXML
    public Button botonEliminar;
    @FXML
    public TableView<Medicamento> tablaMedicamentos;
    @FXML
    public TableColumn<Medicamento, Long> columnaId;
    @FXML
    public TableColumn<Medicamento, String> columnaReceta;
    @FXML
    public TableColumn<Medicamento, String> columnaDescripción;
    @FXML
    public TableColumn<Medicamento, Long> columnaAnioVencimiento;
    @FXML
    public TableColumn<Medicamento, Double> columnaPrecio;

    @FXML
    private void initialize(){
        inicializarComboBoxTipo();
    };

    private void inicializarComboBoxTipo(){
        comboTipoMedicamento.setItems(FXCollections.observableArrayList("Comprimido", "Jarabe"));
        comboTipoMedicamento.valueProperty().addListener((obs, anterior, actual) -> {
            if ("Comprimido".equals(actual)){
                hboxJarabe.setDisable(true);
                hboxComprimidos.setDisable(false);
            } else if ("Jarabe".equals(actual)){
                hboxComprimidos.setDisable(true);
                hboxJarabe.setDisable(false);
            }
        });
        comboTipoMedicamento.getSelectionModel().selectFirst();
    }

    public void onAgregarMedicamento(MouseEvent mouseEvent) {
    }

    public void onActualizarMedicamento(MouseEvent mouseEvent) {
    }

    public void onEliminarMedicamento(MouseEvent mouseEvent) {
    }

    public void onSeleccionarMedicamento(MouseEvent mouseEvent) {
    }
}
