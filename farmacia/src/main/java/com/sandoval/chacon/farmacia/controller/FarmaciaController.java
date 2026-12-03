package com.sandoval.chacon.farmacia.controller;

import com.sandoval.chacon.farmacia.model.Medicamento;
import com.sandoval.chacon.farmacia.repository.FarmaciaRepository;
import com.sandoval.chacon.farmacia.repository.FarmaciaRepositoryImpl;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.HBox;

import java.util.List;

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
    public ComboBox<String> comboTipoComprimido;
    @FXML
    public ComboBox<String> comboTipoJArabe;

    FarmaciaRepositoryImpl repository;
    ObservableList listaObservable;

    public FarmaciaController(){
        this.repository = new FarmaciaRepositoryImpl();
    }
    @FXML
    private void initialize(){
        inicializarComboBoxTipo();
        inicializarComboBoxTipoComprimidos();
        inicializarComboBoxTipoJarabes();
        inicializarTabla();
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

    private void inicializarComboBoxTipoComprimidos(){
        comboTipoComprimido.setItems(FXCollections.observableArrayList("Analgésico",
                "Antibiótico", "Antihistamínico"));
    }

    private void inicializarComboBoxTipoJarabes(){
        comboTipoJArabe.setItems(FXCollections.observableArrayList("Frutilla",
                "Naranja", "Cereza"));
    }

    private void inicializarTabla(){
        listaObservable = FXCollections.observableArrayList(repository.listarMedicamentos());
        tablaMedicamentos.setItems(listaObservable);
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
