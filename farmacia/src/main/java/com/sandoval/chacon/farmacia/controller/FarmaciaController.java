package com.sandoval.chacon.farmacia.controller;

import com.sandoval.chacon.farmacia.dao.FarmaciaDaoException;
import com.sandoval.chacon.farmacia.model.Comprimido;
import com.sandoval.chacon.farmacia.model.Jarabe;
import com.sandoval.chacon.farmacia.model.Medicamento;
import com.sandoval.chacon.farmacia.repository.FarmaciaRepositoryImpl;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleLongProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.HBox;

import java.time.Year;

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
    public TableColumn<Medicamento, String> columnaDescripcion;
    @FXML
    public TableColumn<Medicamento, Long> columnaAnioVencimiento;
    @FXML
    public TableColumn<Medicamento, Double> columnaPrecio;
    @FXML
    public ComboBox<String> comboTipoComprimido;
    @FXML
    public ComboBox<String> comboTipoJArabe;
    @FXML
    public TableColumn columnaTipo;

    private Medicamento medicamentoSeleccionado = null;
    private final FarmaciaRepositoryImpl repository;
    ObservableList listaObservable;

    public FarmaciaController(){
        this.repository = new FarmaciaRepositoryImpl();
    }
    @FXML
    private void initialize(){
        cargarComboBoxTipo();
        cargarComboBoxTipoComprimidos();
        cargarComboBoxTipoJarabes();
        cargararTabla();

        tablaMedicamentos.getSelectionModel().selectedItemProperty().addListener((obs, anterior, seleccionado) -> {
            if (seleccionado != null){
                cargarFormulario(seleccionado);
            }
        });
    };

    private void cargarComboBoxTipo(){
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

    private void cargarComboBoxTipoComprimidos(){
        comboTipoComprimido.setItems(FXCollections.observableArrayList("Analgesico","Antibiotico","Antihistamínico"));
    }

    private void cargarComboBoxTipoJarabes(){
        comboTipoJArabe.setItems(FXCollections.observableArrayList("Frutilla",
                "Naranja", "Cereza"));
    }

    private void cargararTabla(){
        columnaId.setCellValueFactory(dato -> new SimpleLongProperty(dato.getValue().getId()).asObject());
        columnaReceta.setCellValueFactory(dato -> new SimpleStringProperty(dato.getValue().getRequiereReceta() ? "Si" : "No"));
        //columnaTipo.setCellValueFactory(dato -> new SimpleStringProperty());
        columnaDescripcion.setCellValueFactory(dato -> new SimpleStringProperty(dato.getValue().getDescripcion()));
        columnaAnioVencimiento.setCellValueFactory(dato -> new SimpleLongProperty(dato.getValue().getAnioVencimiento()).asObject());
        columnaPrecio.setCellValueFactory(dato -> new SimpleDoubleProperty(dato.getValue().getPrecio()).asObject());

        listaObservable = FXCollections.observableArrayList(repository.listarMedicamentos());
        tablaMedicamentos.setItems(listaObservable);
    }

    public void onAgregarMedicamento() {
//        String error = validarFormulario();
//        if (error != null){
//            mostrarError(error);
//            return;
//        }
        try{
            this.repository.crearMedicamento(leerFormulario());
            limpiarFormulario();
            mostrarInfo("Medicamento agregado correctamente.");
        }catch(IllegalArgumentException | FarmaciaDaoException e){
            mostrarError(e.getMessage());
        }
    }


    public void onActualizarMedicamento() {
        Medicamento seleccionado = tablaMedicamentos.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarError("Seleccione un medicamento de la tabla");
            return;
        }
        String error = validarFormulario();
        if (error != null) {
            mostrarError(error);
            return;
        }
        if (!confirmar("Desea actualizar el medicamento seleccionado")) return;
        try {
            this.repository.actualizarMedicamento(seleccionado.getId(), leerFormulario());
            cargarFormulario(seleccionado);
            limpiarFormulario();
            mostrarInfo("Medicamento actualizado correctamente");
        } catch (IllegalArgumentException | FarmaciaDaoException e) {
            mostrarError(e.getMessage());
        }
    }


    public void onEliminarMedicamento(MouseEvent mouseEvent) {
    }

    public void onSeleccionarMedicamento(MouseEvent mouseEvent) {
    }

    private void mostrarError(String mensaje) {
        new Alert(Alert.AlertType.ERROR, mensaje).showAndWait();
    }



    private void mostrarInfo(String mensaje) {
        new Alert(Alert.AlertType.INFORMATION, mensaje).showAndWait();
    }



    private String validarFormulario() {
//        if (comboTipoMedicamento.getValue() == null) {
//            return "Seleccione el tipo de medicamento.";
//        }
//
//        if (txtDescripcion.getText().isBlank()) {
//            return "La descripción es obligatoria.";
//        }
//
//        try {
//            int anio = Integer.parseInt(txtAnioVencimiento.getText().trim());
//            if (anio <= 0) return "El año de vencimiento debe ser mayor a 0.";
//        } catch (NumberFormatException e) {
//            return "El año de vencimiento debe ser un número entero.";
//        }
//
//        try {
//            double precio = Double.parseDouble(txtPrecio.getText().trim());
//            if (precio <= 0) return "El precio debe ser mayor a 0.";
//        } catch (NumberFormatException e) {
//            return "El precio debe ser un número.";
//        }
//        if ("Comprimido".equals(comboTipoMedicamento.getValue())
//                && comboTipoComprimido.getValue() == null) {
//            return "Seleccione el tipo de comprimido.";
//        }
//        if ("Jarabe".equals(comboTipoMedicamento.getValue())
//                && comboTipoJArabe.getValue() == null) {
//            return "Seleccione el sabor del jarabe.";
//        }

        return null;

    }



    private Medicamento leerFormulario() {
        try {
            boolean receta = checkReceta.isSelected();
            String descripcion = txtDescripcion.getText();
            int anio = Integer.parseInt(txtAnioVencimiento.getText().trim());
            double precio = Double.parseDouble(txtPrecio.getText().trim());
            String tipoComprimido = comboTipoComprimido.getValue();
            Long id = (medicamentoSeleccionado != null) ? medicamentoSeleccionado.getId() : 0;

            if ("Comprimido".equals(comboTipoMedicamento.getValue())) {
                return new Comprimido(id, receta, descripcion, anio, precio,
                        checkRecubierto.isSelected(), tipoComprimido);
            } else {
                return new Jarabe(id, receta, descripcion, anio, precio,
                        checkPediatrico.isSelected(), comboTipoJArabe.getValue());
            }
        } catch (NumberFormatException e) {
            throw new RuntimeException(e);
        }

    }

    private boolean confirmar(String mensaje) {
        Alert alerta = new Alert(Alert.AlertType.CONFIRMATION, mensaje,
                ButtonType.YES, ButtonType.NO);
        return alerta.showAndWait().orElse(ButtonType.NO) == ButtonType.YES;
    }

    private void cargarFormulario(Medicamento m) {
        checkReceta.setSelected(m.getRequiereReceta());
        txtDescripcion.setText(m.getDescripcion());
        txtAnioVencimiento.setText(String.valueOf(m.getAnioVencimiento()));
        txtPrecio.setText(String.valueOf(m.getPrecio()));
        if (m instanceof Comprimido c) {
            comboTipoMedicamento.setValue("Comprimido");
            checkRecubierto.setSelected(c.getEsRecubierto());
            comboTipoComprimido.setValue(c.getTipoComprimido());
        } else if (m instanceof Jarabe j) {
            comboTipoMedicamento.setValue("Jarabe");
            checkPediatrico.setSelected(j.getEsPediatrico());
            comboTipoJArabe.setValue(j.getSabor());
        }
    }

    private void limpiarFormulario() {
        checkReceta.setSelected(false);
        txtDescripcion.clear();
        txtAnioVencimiento.clear();
        txtPrecio.clear();
        checkRecubierto.setSelected(false);
        checkPediatrico.setSelected(false);
        comboTipoComprimido.setValue(null);
        comboTipoJArabe.setValue(null);
        tablaMedicamentos.getSelectionModel().clearSelection();
    }

    private String calcularVencimiento(long anio) {
        int anioActual = Year.now().getValue();
        if (anio < anioActual) return "Vencido";
        if (anio == anioActual) return "Por vencer";
        return "Vigente";
    }
}
