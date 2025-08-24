package com.jp.normas.view.normas;
import com.jp.normas.model.NormaISO;
import com.jp.normas.service.ServiceNormaISO;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.DatePicker;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;

public class NormasView {

    private ServiceNormaISO service;

    public void cargarControlador(ServiceNormaISO service){
        this.service = service;
        normasObservable = FXCollections.observableArrayList(service.obtenerNormas());
        normasFiltradas = new FilteredList<>(normasObservable, p -> true);
        listNormas.setItems(normasFiltradas);
    }
    

   
    @FXML
    private ListView<NormaISO> listNormas;
    private  ObservableList<NormaISO> normasObservable;
    private  FilteredList<NormaISO> normasFiltradas ;
    @FXML
    private TextField txtCodigo;

    @FXML
    private TextField txtDescripcion;

    @FXML
    private TextField txtEstado;

    @FXML
    private DatePicker txtFechaPublicacion;

    @FXML
    private TextField txtTitulo;

    @FXML
    void eliminar(ActionEvent event) {
        NormaISO norma = listNormas.getSelectionModel().getSelectedItem();
        service.eliminarNorma(norma.getCodigo());
        normasObservable.remove(norma);
    }

    @FXML
    void guardar(ActionEvent event) {
        var norma = generatedNorma();
        service.guardarNorma(norma);
        limpiarCampos();
        normasObservable.add(norma);
    }

    @FXML
    void modificar(ActionEvent event) {
        var norma = generatedNorma();
        service.guardarNorma(norma);
        limpiarCampos();
        normasObservable.forEach((normaISO) -> {
            if(norma.getCodigo() == null ? normaISO.getCodigo() == null : norma.getCodigo().equals(normaISO.getCodigo())){
                normaISO = norma;
            }
        });
    }
    @FXML
    void cancelar(ActionEvent event) {
        limpiarCampos();
    }

    private NormaISO generatedNorma(){
        var norma = new NormaISO();
        norma.setCodigo(txtCodigo.getText());
        norma.setDescripcion(txtDescripcion.getText());
        norma.setFechaPublicacion(txtFechaPublicacion.getValue());
        norma.setEstado(txtEstado.getText());
        norma.setTitulo(txtTitulo.getText());
        return norma; 
    }

    private void limpiarCampos(){
        txtCodigo.setText("");
        txtTitulo.setText("");
        txtEstado.setText("");
        txtFechaPublicacion.setValue(null);
        txtDescripcion.setText("");
    }
}
