package com.sandoval.chacon.farmacia.controller;

import com.sandoval.chacon.farmacia.dao.FarmaciaDaoException;
import com.sandoval.chacon.farmacia.model.Comprimido;
import com.sandoval.chacon.farmacia.model.Inyectable;
import com.sandoval.chacon.farmacia.model.Jarabe;
import com.sandoval.chacon.farmacia.model.Medicamento;
import com.sandoval.chacon.farmacia.repository.FarmaciaRepositoryImpl;
import com.sandoval.chacon.farmacia.util.I18nManager;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleLongProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.HBox;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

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

    private final List<String> tiposMedicamento = List.of(
            I18nManager.get("tipo.comprimido"),
            I18nManager.get("tipo.jarabe"),
            I18nManager.get("tipo.inyectable"));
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
                    mostrarError(I18nManager.get("err.cargar_medicamento", e.getMessage()));
                }
            }
        });
    };

    private void cargarComboBoxTipo(){
        comboTipoMedicamento.setItems(FXCollections.observableArrayList(tiposMedicamento));
        comboTipoMedicamento.valueProperty().addListener((obs, anterior, actual) -> {
            boolean esComprimido = I18nManager.get("tipo.comprimido").equals(actual);
            boolean esJarabe = I18nManager.get("tipo.jarabe").equals(actual);
            boolean esInyectable = I18nManager.get("tipo.inyectable").equals(actual);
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

    private void cargarTabla(){
        columnaId.setCellValueFactory(dato -> new SimpleLongProperty(dato.getValue().getId()).asObject());
        columnaReceta.setCellValueFactory(dato -> new SimpleStringProperty(dato.getValue().getRequiereReceta() ? I18nManager.get("val.si") : I18nManager.get("val.no")));
        columnaTipo.setCellValueFactory(dato -> new SimpleStringProperty(
                (dato.getValue() instanceof Comprimido) ? I18nManager.get("tipo.comprimido") :
                        (dato.getValue() instanceof Jarabe) ? I18nManager.get("tipo.jarabe") : I18nManager.get("tipo.inyectable")));
        columnaDescripcion.setCellValueFactory(dato -> new SimpleStringProperty(dato.getValue().getDescripcion()));
        columnaAnioVencimiento.setCellValueFactory(dato -> new SimpleStringProperty(I18nManager.get(dato.getValue().getVencimiento())));
        columnaPrecio.setCellValueFactory(dato -> new SimpleDoubleProperty(dato.getValue().getPrecio()).asObject());
        columnaRecubierto.setCellValueFactory(dato -> {
            if (dato.getValue() instanceof Comprimido comprimido) {
                return new SimpleStringProperty(comprimido.getEsRecubierto() ? I18nManager.get("val.si") : I18nManager.get("val.no"));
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
                return new SimpleStringProperty(jarabe.getEsPediatrico() ? I18nManager.get("val.si") : I18nManager.get("val.no"));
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
                return new SimpleStringProperty(inyectable.getRequiereRefrigeracion() ? I18nManager.get("val.si") : I18nManager.get("val.no"));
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
            mostrarError(I18nManager.get("err.listar_medicamentos", e.getMessage()));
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
            mostrarInfo(I18nManager.get("msg.agregado"));
        } catch (IllegalArgumentException e) {
            String nuevoError = e.getMessage();
            mostrarError(
                    "err.comprimido.tipo_invalido".equals(nuevoError) ? I18nManager.get(nuevoError, Comprimido.TIPOS) :
                        "err.jarabe.sabor_invalido".equals(nuevoError) ? I18nManager.get(nuevoError, Jarabe.SABORES) : I18nManager.get(nuevoError)
            );
        } catch (FarmaciaDaoException e){
            mostrarError(I18nManager.get("err.sql", e.getMessage()));
        }
    }

    public void onActualizarMedicamento() {
        Medicamento seleccionado = tablaMedicamentos.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarError(I18nManager.get("err.seleccion_tabla"));
            return;
        }
        String error = validarFormulario();
        if (error != null) {
            mostrarError(error);
            return;
        }
        if (!confirmar(I18nManager.get("confirm.actualizar"))) return;
        try {
            this.repository.actualizarMedicamento(seleccionado.getId(), leerFormulario());
            limpiarFormulario();
            cargarTabla();
            mostrarInfo(I18nManager.get("msg.actualizado"));
        } catch (IllegalArgumentException e) {
            String nuevoError = e.getMessage();
            mostrarError(
                    "err.comprimido.tipo_invalido".equals(nuevoError) ? I18nManager.get(nuevoError, Comprimido.TIPOS) :
                        "err.jarabe.sabor_invalido".equals(nuevoError) ? I18nManager.get(nuevoError, Jarabe.SABORES) : I18nManager.get(nuevoError)
            );
        } catch (FarmaciaDaoException e){
            mostrarError(I18nManager.get("err.sql", e.getMessage()));
        }
    }


    public void onEliminarMedicamento(MouseEvent mouseEvent) {
        if (medicamentoSeleccionado == null) {
            mostrarError(I18nManager.get("err.seleccion_tabla"));
            return;
        }
        if (!confirmar(I18nManager.get("confirm.eliminar"))) {
            return;
        }
        try {
            this.repository.eliminarMedicamentoPorId(medicamentoSeleccionado.getId());
            limpiarFormulario();
            cargarTabla();
            mostrarInfo(I18nManager.get("msg.eliminado"));
        } catch (FarmaciaDaoException e){
            mostrarError(I18nManager.get("err.sql", e.getMessage()));
        }
    }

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

    private String validarFormulario() {
        limpiarEstilosError();
        String tipo = comboTipoMedicamento.getValue();
        if (tipo == null || !tiposMedicamento.contains(tipo)) {
            return fallo(comboTipoMedicamento,
                    I18nManager.get("err.tipo.invalido"));
        }
        if (txtDescripcion.getText() == null || txtDescripcion.getText().trim().isEmpty()) {
            return fallo(txtDescripcion,I18nManager.get("err.descripcion.vacia"));
        }
        if (txtDescripcion.getText().trim().length() > 200) {
            return fallo(txtDescripcion,I18nManager.get("err.descripcion.largo"));
        }
        try {
            int anio = Integer.parseInt(txtAnioVencimiento.getText().trim());
            if (anio < 2020) {
                return fallo(txtAnioVencimiento,I18nManager.get("err.anio.rango"));
            }
        } catch (NumberFormatException e) {
            return fallo(txtAnioVencimiento,I18nManager.get("err.anio.formato"));
        }
        try {
            double precio = Double.parseDouble(txtPrecio.getText().trim());
            if (precio <= 0) {
                return fallo(txtPrecio,I18nManager.get("err.precio.rango"));
            }
        } catch (NumberFormatException e) {
            return fallo(txtPrecio,I18nManager.get("err.precio.formato"));
        }
        if (I18nManager.get("tipo.comprimido").equals(tipo)) {
            String tipoComp = comboTipoComprimido.getValue();
            if (tipoComp == null || !Comprimido.TIPOS.contains(tipoComp)) {
                return fallo(comboTipoComprimido,I18nManager.get("err.comprimido.tipo_invalido", obtenrTiposComprimidos()));
            }
        } else if(I18nManager.get("tipo.jarabe").equals(tipo)){
            String sabor = comboTipoJArabe.getValue();
            if (sabor == null || !Jarabe.SABORES.contains(sabor)) {
                return fallo(comboTipoJArabe,I18nManager.get("err.jarabe.sabor_invalido", obtenrTiposSaborJarabe()));
            }
        } else {
            String via = txtViaAdministracion.getText() == null ? "" : txtViaAdministracion.getText().trim();
            if (via.isEmpty()) {
                return fallo(txtViaAdministracion,I18nManager.get("err.inyectable.via_vacia"));
            }
            if (!via.matches("[\\p{L} ]{3,30}")) {
                return fallo(txtViaAdministracion,
                        I18nManager.get("err.inyectable.via_formato"));
            } try {
                int ampollas = Integer.parseInt(txtAmpollas.getText().trim());
                if (ampollas < 1 || ampollas > 100) {
                    return fallo(txtAmpollas, I18nManager.get("err.inyectable.ampollas_rango"));
                }
            } catch(NumberFormatException e){
                return fallo(txtAmpollas,I18nManager.get("err.inyectable.ampollas_formato"));
            } try{
                double volumen = Double.parseDouble(txtVolumen.getText().trim().replace(',', '.'));
                if (volumen <=0 || volumen > 1000) {
                    return fallo(txtVolumen, I18nManager.get("err.inyectable.volumen_rango"));
                }
            } catch(NumberFormatException e){
                return fallo(txtVolumen,I18nManager.get("err.inyectable.volumen_formato"));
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

        if (I18nManager.get("tipo.comprimido").equals(comboTipoMedicamento.getValue())) {
            return new Comprimido(
                    id,
                    receta,
                    descripcion,
                    anio,
                    precio,
                    checkRecubierto.isSelected(),
                    comboTipoComprimido.getValue()
            );
        } else if (I18nManager.get("tipo.jarabe").equals(comboTipoMedicamento.getValue())) {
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
            comboTipoMedicamento.setValue(I18nManager.get("tipo.comprimido"));
            checkRecubierto.setSelected(c.getEsRecubierto());
            comboTipoComprimido.setValue(c.getTipoComprimido());
            checkPediatrico.setSelected(false);
            comboTipoJArabe.setValue(null);
        } else if (medicamento instanceof Jarabe jarabe) {
            comboTipoMedicamento.setValue(I18nManager.get("tipo.jarabe"));
            checkPediatrico.setSelected(jarabe.getEsPediatrico());
            comboTipoJArabe.setValue(jarabe.getSabor());
            checkRecubierto.setSelected(false);
            comboTipoComprimido.setValue(null);
        } else if(medicamento instanceof Inyectable inyectable){
            comboTipoMedicamento.setValue(I18nManager.get("tipo.inyectable"));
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
            mostrarError(I18nManager.get("err.seleccion_tabla"));
            return;
        }
        Medicamento medicamento = repository.obtenerMedicamentoPorId(medicamentoSeleccionado.getId());
        mostrarRegistro(medicamento);

    }

    public void mostrarRegistro(Medicamento medicamento){
        StringBuilder mensaje = new StringBuilder(
                "=========================\n"+
                I18nManager.get("detalle.titulo")+
                "\n========================="+ "\n"+
                I18nManager.get("detalle.id",medicamento.getId().toString()) + "\n"+
                I18nManager.get("detalle.receta",(medicamento.getRequiereReceta()? I18nManager.get("val.si") : I18nManager.get("val.no")))+ "\n"+
                I18nManager.get("detalle.descripcion",medicamento.getDescripcion())+ "\n"+
                I18nManager.get("detalle.anio_vencimiento",medicamento.getAnioVencimiento())+ "\n"+
                I18nManager.get("detalle.precio",medicamento.getPrecio()) + "\n");

        if (medicamento instanceof Comprimido med){
            mensaje.append(I18nManager.get("detalle.comprimido.recubierto", med.getEsRecubierto()? I18nManager.get("val.si") : I18nManager.get("val.no")));
            mensaje.append("\n");
            mensaje.append(I18nManager.get("detalle.comprimido.tipo", med.getTipoComprimido()));
            mensaje.append("\n");
        } else if (medicamento instanceof Jarabe med) {
            mensaje.append(I18nManager.get("detalle.jarabe.pediatrico", med.getEsPediatrico() ? I18nManager.get("val.si") : I18nManager.get("val.no")));
            mensaje.append("\n");
            mensaje.append(I18nManager.get("detalle.jarabe.sabor", med.getSabor()));
            mensaje.append("\n");
        } else if (medicamento instanceof Inyectable med){
            mensaje.append(I18nManager.get("detalle.inyectable.via", med.getViaAdministracion()));
            mensaje.append("\n");
            mensaje.append(I18nManager.get("detalle.inyectable.refrigeracion", med.getRequiereRefrigeracion() ? I18nManager.get("val.si") : I18nManager.get("val.no")));
            mensaje.append("\n");
            mensaje.append(I18nManager.get("detalle.inyectable.ampollas", med.getAmpollasPorCaja()));
            mensaje.append("\n");
            mensaje.append(I18nManager.get("detalle.inyectable.volumen", med.getVolumenMl()));
        }
        Alert alerta = new Alert(Alert.AlertType.INFORMATION, mensaje.toString());
        alerta.show();
    }

    public void onCambiarIdioma(ActionEvent actionEvent) {
        boolean esEspanol = "es".equals(I18nManager.getCurrentLocale().getLanguage());
        Locale nuevoLocale = esEspanol ? Locale.ENGLISH : new Locale("es");

        try {
            I18nManager.setLocale(nuevoLocale);

            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/com/sandoval/chacon/farmacia/farmacia-view.fxml"),
                    I18nManager.getBundle()
            );
            Parent nuevaVista = loader.load();

            Scene escenaActual = tablaMedicamentos.getScene();
            escenaActual.setRoot(nuevaVista);
        } catch (Exception e) {
            mostrarError(I18nManager.get("err.cargar_vista", e.getMessage()));
        }
    }

    public List<String> obtenrTiposSaborJarabe(){
        List<String> sabores = List.of(
                I18nManager.get("sabor.jarabe.frutilla"),
                I18nManager.get("sabor.jarabe.naranja"),
                I18nManager.get("sabor.jarabe.cereza")
        );
        return sabores;
    }
    public List<String> obtenrTiposComprimidos(){
        List<String> tiposComprimidos = List.of(
                I18nManager.get("tipo.comprimido.analgesico"),
                I18nManager.get("tipo.comprimido.antibiotico"),
                I18nManager.get("tipo.comprimido.antihistaminico")
        );
        return tiposComprimidos;
    }
}
