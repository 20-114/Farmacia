package com.sandoval.chacon.farmacia.controller;

import com.sandoval.chacon.farmacia.dao.FarmaciaDaoException;
import com.sandoval.chacon.farmacia.model.Comprimido;
import com.sandoval.chacon.farmacia.model.Inyectable;
import com.sandoval.chacon.farmacia.model.Jarabe;
import com.sandoval.chacon.farmacia.model.Medicamento;
import com.sandoval.chacon.farmacia.repository.FarmaciaRepositoryImpl;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleLongProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.HBox;

import java.time.Year;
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
    public TableColumn<Medicamento, String> columnaDescripcion;
    @FXML
    public TableColumn<Medicamento, String> columnaAnioVencimiento;
    @FXML
    public TableColumn<Medicamento, Double> columnaPrecio;
    @FXML
    public ComboBox<String> comboTipoComprimido;
    @FXML
    public ComboBox<String> comboTipoJArabe;
    @FXML
    public Button botonBuscarRegistro;
    @FXML
    public HBox hboxInyectable;
    @FXML
    public TextField txtViaAdministracion;
    @FXML
    public CheckBox checkRefrigeracion;
    @FXML
    public TextField txtAmpollas;
    @FXML
    public TextField txtVolumen;
    @FXML
    public TableColumn<Medicamento, String> columnaTipo;
    @FXML
    public TableColumn<Medicamento, String> columnaRecubierto;
    @FXML
    public TableColumn<Medicamento, String> columnaTipoComprimido;
    @FXML
    public TableColumn<Medicamento, String> columnaPediatrico;
    @FXML
    public TableColumn<Medicamento, String> columnaSabor;
    @FXML
    public TableColumn<Medicamento, String> columnaVia;
    @FXML
    public TableColumn<Medicamento, String> columnaRefrigeracion;
    @FXML
    public TableColumn<Medicamento, String> columnaAmpollas;
    @FXML
    public TableColumn<Medicamento, String> columnaVolumen;

    private static final List<String> TIPOS_MEDICAMENTO = List.of("Comprimido","Jarabe","Inyectable");
    private static final String ESTILO_ERROR = "-fx-border-color: #c62828; -fx-border-width: 1.5;";

    private Medicamento medicamentoSeleccionado = null;
    private final FarmaciaRepositoryImpl repository;
    ObservableList<Medicamento> listaObservable;

    public FarmaciaController(){

        this.repository = new FarmaciaRepositoryImpl();
    }
    @FXML
    private void initialize(){
        cargarComboBoxTipo();
        cargarComboBoxTipoComprimidos();
        cargarComboBoxTipoJarabes();
        cargarTabla();

        tablaMedicamentos.getSelectionModel().selectedItemProperty().addListener((obs, anterior, seleccionado) -> {
            if (seleccionado != null) {
                try {
                    Medicamento medActualizado = repository.obtenerMedicamentoPorId(seleccionado.getId());
                    medicamentoSeleccionado = (medActualizado != null) ? medActualizado : seleccionado;
                    cargarFormulario(medicamentoSeleccionado);
                    botonActualizar.setDisable(false);
                    botonEliminar.setDisable(false);
                    botonBuscarRegistro.setDisable(false);
                } catch (FarmaciaDaoException e) {
                    mostrarError("Error al cargar el medicamento: " + e.getMessage());
                }
            }
        });
    };

    private void cargarComboBoxTipo(){
        comboTipoMedicamento.setItems(FXCollections.observableArrayList(TIPOS_MEDICAMENTO));
        comboTipoMedicamento.valueProperty().addListener((obs, anterior, actual) -> {
            boolean esComprimido = "Comprimido".equals(actual);
            boolean esJarabe = "Jarabe".equals(actual);
            boolean esInyectable = "Inyectable".equals(actual);
            hboxComprimidos.setDisable(!esComprimido);
            hboxJarabe.setDisable(!esJarabe);
            hboxInyectable.setDisable(!esInyectable);
        });
        comboTipoMedicamento.getSelectionModel().selectFirst();
    }

    private void cargarComboBoxTipoComprimidos(){
        comboTipoComprimido.setItems(FXCollections.observableArrayList(Comprimido.TIPOS));
    }

    private void cargarComboBoxTipoJarabes(){
        comboTipoJArabe.setItems(FXCollections.observableArrayList(Jarabe.SABORES));
    }

//    private void cargarTabla(){
//        columnaId.setCellValueFactory(dato -> new SimpleLongProperty(dato.getValue().getId()).asObject());
//
//        columnaReceta.setCellValueFactory(dato -> new SimpleStringProperty(dato.getValue().getRequiereReceta() ? "Sí" : "No"));
//
//        columnaTipo.setCellValueFactory(dato -> new SimpleStringProperty((dato.getValue() instanceof Comprimido) ? "Comprimido" : "Jarabe"));
//
//        columnaDescripcion.setCellValueFactory(dato -> new SimpleStringProperty(dato.getValue().getDescripcion()));
//
//        columnaAnioVencimiento.setCellValueFactory(dato -> new SimpleStringProperty(dato.getValue().getVencimiento()));
//
//        columnaPrecio.setCellValueFactory(dato -> new SimpleDoubleProperty(dato.getValue().getPrecio()).asObject());
//
//        columnaRecubierto.setCellValueFactory(dato -> {
//            if (dato.getValue() instanceof Comprimido comprimido) {
//                return new SimpleStringProperty(comprimido.getEsRecubierto() ? "Sí" : "No");
//            }
//            return new SimpleStringProperty("-");
//        });
//        columnaTipoComprimido.setCellValueFactory(dato -> {
//            if (dato.getValue() instanceof Comprimido comprimido) {
//                return new SimpleStringProperty(comprimido.getTipoComprimido());
//            }
//            return new SimpleStringProperty("-");
//        });
//        columnaPediatrico.setCellValueFactory(dato -> {
//            if (dato.getValue() instanceof Jarabe jarabe) {
//                return new SimpleStringProperty(jarabe.getEsPediatrico() ? "Sí" : "No");
//            }
//            return new SimpleStringProperty("-");
//        });
//        columnaSabor.setCellValueFactory(dato -> {
//            if (dato.getValue() instanceof Jarabe jarabe) {
//                return new SimpleStringProperty(jarabe.getSabor());
//            }
//            return new SimpleStringProperty("-");
//        });
//        try {
//            listaObservable = FXCollections.observableArrayList(repository.listarMedicamentos());
//            tablaMedicamentos.setItems(listaObservable);
//        } catch (FarmaciaDaoException e) {
//            mostrarError("Error al listar medicamentos: " + e.getMessage());
//        }
//
//    }

    private void cargarTabla(){
        columnaId.setCellValueFactory(dato -> new SimpleLongProperty(dato.getValue().getId()).asObject());
        columnaReceta.setCellValueFactory(dato -> new SimpleStringProperty(dato.getValue().getRequiereReceta() ? "Sí" : "No"));
//        columnaTipo.setCellValueFactory(dato -> {Medicamento medicamento = dato.getValue();
//            String tipo = (medicamento instanceof Comprimido) ? "Comprimido" : (medicamento instanceof Jarabe) ? "Jarabe" : "Inyectable";
//            return new SimpleStringProperty(tipo);
//        });
        columnaTipo.setCellValueFactory(dato -> new SimpleStringProperty(
                (dato.getValue() instanceof Comprimido) ? "Comprimido" :
                        (dato.getValue() instanceof Jarabe) ? "Jarabe" : "Inyectable"));
        columnaDescripcion.setCellValueFactory(dato -> new SimpleStringProperty(dato.getValue().getDescripcion()));
        columnaAnioVencimiento.setCellValueFactory(dato -> new SimpleStringProperty(dato.getValue().getVencimiento()));
        columnaPrecio.setCellValueFactory(dato -> new SimpleDoubleProperty(dato.getValue().getPrecio()).asObject());
        columnaRecubierto.setCellValueFactory(dato -> {
            if (dato.getValue() instanceof Comprimido comprimido) {
                return new SimpleStringProperty(comprimido.getEsRecubierto() ? "Sí" : "No");
            }
            return new SimpleStringProperty("-");
        });
        columnaTipoComprimido.setCellValueFactory(dato -> {
            if (dato.getValue() instanceof Comprimido comprimido) {
                return new SimpleStringProperty(comprimido.getTipoComprimido());
            }
            return new SimpleStringProperty("-");
        });
        columnaPediatrico.setCellValueFactory(dato -> {
            if (dato.getValue() instanceof Jarabe jarabe) {
                return new SimpleStringProperty(jarabe.getEsPediatrico() ? "Sí" : "No");
            }
            return new SimpleStringProperty("-");
        });
        columnaSabor.setCellValueFactory(dato -> {
            if (dato.getValue() instanceof Jarabe jarabe) {
                return new SimpleStringProperty(jarabe.getSabor());
            }
            return new SimpleStringProperty("-");
        });
        columnaVia.setCellValueFactory(dato -> {
            if (dato.getValue() instanceof Inyectable inyectable) {
                return new SimpleStringProperty(inyectable.getViaAdministracion());
            }
            return new SimpleStringProperty("-");
        });
        columnaRefrigeracion.setCellValueFactory(dato -> {
            if (dato.getValue() instanceof Inyectable inyectable) {
                return new SimpleStringProperty(inyectable.getRequiereRefrigeracion() ? "Sí" : "No");
            }
            return new SimpleStringProperty("-");
        });
        columnaAmpollas.setCellValueFactory(dato -> {
            if (dato.getValue() instanceof Inyectable inyectable) {
                return new SimpleStringProperty(String.valueOf(inyectable.getAmpollasPorCaja()));
            }
            return new SimpleStringProperty("-");
        });
        columnaVolumen.setCellValueFactory(dato -> {
            if (dato.getValue() instanceof Inyectable inyectable){
                return new SimpleStringProperty(inyectable.getVolumenMl()+ " ml");
            }
            return new SimpleStringProperty("-");
        });
        try {
            listaObservable = FXCollections.observableArrayList(repository.listarMedicamentos());
            tablaMedicamentos.setItems(listaObservable);
        } catch (FarmaciaDaoException e) {
            mostrarError("Error al listar medicamentos: " + e.getMessage());
        }


    }


    public void onAgregarMedicamento() {
        String error = validarFormulario();
        if (error != null){
            mostrarError(error);
            return;
        }
        try {
            this.repository.crearMedicamento(leerFormulario());
            limpiarFormulario();
            cargarTabla();
            mostrarInfo("Medicamento agregado correctamente.");
        } catch (IllegalArgumentException | FarmaciaDaoException e) {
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
        if (!confirmar("¿Desea actualizar el medicamento seleccionado?")) return;
        try {
            this.repository.actualizarMedicamento(seleccionado.getId(), leerFormulario());
            limpiarFormulario();
            cargarTabla();
            mostrarInfo("Medicamento actualizado correctamente");
        } catch (IllegalArgumentException | FarmaciaDaoException e) {
            mostrarError(e.getMessage());
        }
    }


    public void onEliminarMedicamento(MouseEvent mouseEvent) {
        if (medicamentoSeleccionado == null) {
            mostrarError("Seleccione un medicamento de la tabla.");
            return;
        }
        if (!confirmar("¿Desea eliminar el medicamento seleccionado?")) {
            return;
        }
        try {
            this.repository.eliminarMedicamentoPorId(medicamentoSeleccionado.getId());
            limpiarFormulario();
            cargarTabla();
            mostrarInfo("Medicamento eliminado correctamente.");
        } catch (FarmaciaDaoException e) {
            mostrarError(e.getMessage());
        }
    }

//    public void onSeleccionarMedicamento(MouseEvent mouseEvent) {
//        Medicamento seleccionado = tablaMedicamentos.getSelectionModel().getSelectedItem();
//        if (seleccionado != null) {
//            medicamentoSeleccionado = seleccionado;
//            cargarFormulario(seleccionado);
//            botonActualizar.setDisable(false);
//            botonEliminar.setDisable(false);
//        }
//    }

    private void mostrarError(String mensaje) {
        new Alert(Alert.AlertType.ERROR, mensaje).showAndWait();
    }

    private void mostrarInfo(String mensaje) {
        new Alert(Alert.AlertType.INFORMATION, mensaje).showAndWait();
    }

    private String fallo(Control campo,String mensaje) {
        campo.setStyle(ESTILO_ERROR);
        campo.requestFocus();
        return mensaje;
    }

    private void limpiarEstilosError() {
        Control[] campos = {comboTipoMedicamento, txtDescripcion, txtAnioVencimiento, txtPrecio,
                comboTipoComprimido, comboTipoJArabe,
                txtViaAdministracion, txtAmpollas, txtVolumen};
        for (Control c : campos ){
            c.setStyle("");
        }
    }

//    private String validarFormulario() {
//        String tipo = comboTipoMedicamento.getValue();
//        if (tipo == null || (!"Comprimido".equals(tipo) && !"Jarabe".equals(tipo))) {
//            return "Seleccione el tipo de medicamento (Comprimido o Jarabe).";
//        }
//        if (txtDescripcion.getText() == null || txtDescripcion.getText().trim().isEmpty()) {
//            return "La descripción es obligatoria.";
//        }
//        if (txtDescripcion.getText().trim().length() > 200) {
//            return "La descripción no puede superar los 200 caracteres.";
//        }
//        try {
//            int anio = Integer.parseInt(txtAnioVencimiento.getText().trim());
//            if (anio < 2020) {
//                return "El año de vencimiento debe ser mayor o igual a 2020.";
//            }
//        } catch (NumberFormatException e) {
//            return "El año de vencimiento debe ser un número entero.";
//        }
//        try {
//            double precio = Double.parseDouble(txtPrecio.getText().trim());
//            if (precio <= 0) {
//                return "El precio debe ser mayor a 0.";
//            }
//        } catch (NumberFormatException e) {
//            return "El precio debe ser un número válido.";
//        }
//        if ("Comprimido".equals(tipo)) {
//            String tipoComp = comboTipoComprimido.getValue();
//            if (tipoComp == null || !Comprimido.TIPOS.contains(tipoComp)) {
//                return "Seleccione un tipo de comprimido válido: " + Comprimido.TIPOS;
//            }
//        } else {
//            String sabor = comboTipoJArabe.getValue();
//            if (sabor == null || !Jarabe.SABORES.contains(sabor)) {
//                return "Seleccione un sabor de jarabe válido: " + Jarabe.SABORES;
//            }
//        }
//        return null;
//
//    }

    private String validarFormulario() {
        limpiarEstilosError();
        String tipo = comboTipoMedicamento.getValue();
        if (tipo == null || !TIPOS_MEDICAMENTO.contains(tipo)) {
            return fallo(comboTipoMedicamento,
                    "Seleccione el tipo de medicamento (Comprimido, Jarabe o Inyectable).");
        }
        if (txtDescripcion.getText() == null || txtDescripcion.getText().trim().isEmpty()) {
            return fallo(txtDescripcion,"La descripción es obligatoria");
        }
        if (txtDescripcion.getText().trim().length() > 200) {
            return fallo(txtDescripcion,"La descripción no puede superar los 200 caracteres.");
        }
        try {
            int anio = Integer.parseInt(txtAnioVencimiento.getText().trim());
            if (anio < 2020) {
                return fallo(txtAnioVencimiento,"El año de vencimiento debe ser mayor o igual a 2020.");
            }
        } catch (NumberFormatException e) {
            return fallo(txtAnioVencimiento,"El año de vencimiento debe ser un número entero.");
        }
        try {
            double precio = Double.parseDouble(txtPrecio.getText().trim());
            if (precio <= 0) {
                return fallo(txtPrecio,"El precio debe ser mayor a 0.");
            }
        } catch (NumberFormatException e) {
            return fallo(txtPrecio,"El precio debe ser un número válido.");
        }
        if ("Comprimido".equals(tipo)) {
            String tipoComp = comboTipoComprimido.getValue();
            if (tipoComp == null || !Comprimido.TIPOS.contains(tipoComp)) {
                return fallo(comboTipoComprimido,"Seleccione un tipo de comprimido válido:") + Comprimido.TIPOS;
            }
        } else if("Jarabe".equals(tipo)){
            String sabor = comboTipoJArabe.getValue();
            if (sabor == null || !Jarabe.SABORES.contains(sabor)) {
                return fallo(comboTipoJArabe,"Seleccione un sabor de jarabe válido: ") + Jarabe.SABORES;
            }
        } else {
            String via = txtViaAdministracion.getText() == null ? "" : txtViaAdministracion.getText().trim();
            if (via.isEmpty()) {
                return fallo(txtViaAdministracion,"La vía de administración es obligatoria.");
            }
            if (!via.matches("[\\p{L} ]{3,30}")) {
                return fallo(txtViaAdministracion,
                        "La vía de administración debe tener entre 3 y 30 caracteres (sin números ni símbolos).");
            } try {
                int ampollas = Integer.parseInt(txtAmpollas.getText().trim());
                if (ampollas < 1 || ampollas > 100) {
                    return fallo(txtAmpollas, "Las ampollas por caja deben estar entre 1 y 100.");
                }
            } catch(NumberFormatException e){
                return fallo(txtAmpollas,"Las ampollas por caja deben ser un número entero.");
            } try{
                double volumen = Double.parseDouble(txtVolumen.getText().trim().replace(',', '.'));
                if (volumen <=0 || volumen > 1000) {
                    return fallo(txtVolumen, "El volumen debe ser mayor a 0 y máximo 1000 ml.");
                }
            } catch(NumberFormatException e){
                return fallo(txtVolumen,"El volumen debe ser un número decimal válido (ej: 2.5).");
            }
        }
        return null;


    }


    private Medicamento leerFormulario() {
        try{
        boolean receta = checkReceta.isSelected();
        String descripcion = txtDescripcion.getText().trim();
        int anio = Integer.parseInt(txtAnioVencimiento.getText().trim());
        double precio = Double.parseDouble(txtPrecio.getText().trim());
        Long id = (medicamentoSeleccionado != null) ? medicamentoSeleccionado.getId() : 0L;

        if ("Comprimido".equals(comboTipoMedicamento.getValue())) {
            return new Comprimido(
                    id,
                    receta,
                    descripcion,
                    anio,
                    precio,
                    checkRecubierto.isSelected(),
                    comboTipoComprimido.getValue()
            );
        } else if ("Jarabe".equals(comboTipoMedicamento.getValue())) {
            return new Jarabe(
                    id,
                    receta,
                    descripcion,
                    anio,
                    precio,
                    checkPediatrico.isSelected(),
                    comboTipoJArabe.getValue()
            );
        } else {
            return new Inyectable(
                    id,
                    receta,
                    descripcion,
                    anio,
                    precio,
                    txtViaAdministracion.getText().trim(),
                    checkRefrigeracion.isSelected(),
                    Integer.parseInt(txtAmpollas.getText().trim()),
                    Double.parseDouble(txtVolumen.getText().trim().replace(',', '.'))
            );

        }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    private boolean confirmar(String mensaje) {
        Alert alerta = new Alert(Alert.AlertType.CONFIRMATION, mensaje, ButtonType.YES, ButtonType.NO);
        return alerta.showAndWait().orElse(ButtonType.NO) == ButtonType.YES;
    }

    private void cargarFormulario(Medicamento medicamento) {
        checkReceta.setSelected(medicamento.getRequiereReceta());
        txtDescripcion.setText(medicamento.getDescripcion());
        txtAnioVencimiento.setText(String.valueOf(medicamento.getAnioVencimiento()));
        txtPrecio.setText(String.valueOf(medicamento.getPrecio()));

        if (medicamento instanceof Comprimido c) {
            comboTipoMedicamento.setValue("Comprimido");
            checkRecubierto.setSelected(c.getEsRecubierto());
            comboTipoComprimido.setValue(c.getTipoComprimido());
            checkPediatrico.setSelected(false);
            comboTipoJArabe.setValue(null);
        } else if (medicamento instanceof Jarabe jarabe) {
            comboTipoMedicamento.setValue("Jarabe");
            checkPediatrico.setSelected(jarabe.getEsPediatrico());
            comboTipoJArabe.setValue(jarabe.getSabor());
            checkRecubierto.setSelected(false);
            comboTipoComprimido.setValue(null);
        } else if(medicamento instanceof Inyectable inyectable){
            comboTipoMedicamento.setValue("Inyectable");
            txtViaAdministracion.setText(inyectable.getViaAdministracion());
            checkRefrigeracion.setSelected(inyectable.getRequiereRefrigeracion());
            txtAmpollas.setText(String.valueOf(inyectable.getAmpollasPorCaja()));
            txtVolumen.setText(String.valueOf(inyectable.getVolumenMl()));
            checkRecubierto.setSelected(false);
            comboTipoComprimido.setValue(null);
            checkPediatrico.setSelected(false);
            comboTipoJArabe.setValue(null);
        }
    }

    private void limpiarFormulario() {
        medicamentoSeleccionado = null;
        checkReceta.setSelected(false);
        txtDescripcion.clear();
        txtAnioVencimiento.clear();
        txtPrecio.clear();
        checkRecubierto.setSelected(false);
        checkPediatrico.setSelected(false);
        comboTipoComprimido.setValue(null);
        comboTipoJArabe.setValue(null);
        comboTipoMedicamento.getSelectionModel().selectFirst();
        tablaMedicamentos.getSelectionModel().clearSelection();
        txtViaAdministracion.clear();
        checkRefrigeracion.setSelected(false);
        txtAmpollas.clear();
        txtVolumen.clear();
        botonActualizar.setDisable(true);
        botonEliminar.setDisable(true);
        botonBuscarRegistro.setDisable(true);
    }

    public void onBuscarRegistro(MouseEvent mouseEvent) {
        if (medicamentoSeleccionado == null){
            mostrarError("Seleccione un medicamento de la tabla.");
            return;
        }
        Medicamento medicamento = repository.obtenerMedicamentoPorId(medicamentoSeleccionado.getId());
        mostrarRegistro(medicamento);

    }

    public void mostrarRegistro(Medicamento medicamento){
        StringBuilder mensaje = new StringBuilder(
                "========================="+
                "\n------Registro del medicamento:------"+
                "\n========================="+
                "\nID: "+medicamento.getId().toString() +
                "\n¿Requiere receta?: "+(medicamento.getRequiereReceta()? "SI":"NO")+
                "\nDescripción: "+medicamento.getDescripcion()+
                "\nAño de vencimiento: "+medicamento.getAnioVencimiento()+
                "\nPrecio: "+medicamento.getPrecio());

        if (medicamento instanceof Comprimido med){
            mensaje.append("\n¿Es recubierto?: ");
            mensaje.append(med.getEsRecubierto()?"SI":"NO");
            mensaje.append("\nTipo de comprimido: ");
            mensaje.append(med.getTipoComprimido());
        } else if (medicamento instanceof Jarabe med) {
            mensaje.append("\n¿Es pediatrico?: ");
            mensaje.append(med.getEsPediatrico() ? "SI" : "NO");
            mensaje.append("\nSabor: ");
            mensaje.append(med.getSabor());
        } else if (medicamento instanceof Inyectable med){
            mensaje.append("\nVía de administración: ");
            mensaje.append(med.getViaAdministracion());
            mensaje.append("\n¿Requiere refrigeración?: ");
            mensaje.append(med.getRequiereRefrigeracion() ? "SI" : "NO");
            mensaje.append("\nUnidades de ampollas por caja: ");
            mensaje.append(med.getAmpollasPorCaja());
            mensaje.append("\nVolumen: ");
            mensaje.append(med.getVolumenMl() + "ml");
        }
        Alert alerta = new Alert(Alert.AlertType.INFORMATION, mensaje.toString());
        alerta.show();
    }
}
