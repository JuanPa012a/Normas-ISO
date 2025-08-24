package com.jp.normas.view.desktop;

import java.io.IOException;

import com.jp.normas.service.NormaISOService;
import com.jp.normas.view.normas.NormasView;
import com.jp.normas.view.util.AccionesGenerales;
import com.jp.normas.view.util.Path;

import javafx.animation.FadeTransition;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.control.Accordion;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.Pane;
import javafx.util.Duration;

public class Desktop {

    private String pathActual;
    
    private Node paneLateral;
    @FXML
    private Accordion menuLateral;

    @FXML
    private BorderPane root;

    @FXML
    private Label txtTitulo;
    @FXML
    void goNormas(ActionEvent event) {
        txtTitulo.setText("NORMAS ISO");
        NormasView controller = setPane(Path.NORMAS);
        controller.cargarControlador(new NormaISOService());
    }
    @FXML
    public void initialize(){
        paneLateral = menuLateral;
    }

    @FXML
    void estadoMenu(ActionEvent event) {
        FadeTransition transition;
        if(root.getLeft() != null){
            transition = new FadeTransition(Duration.millis(300), paneLateral);
            transition.setFromValue(1.0);
            transition.setToValue(0.0);
            transition.setOnFinished(
                e-> root.setLeft(null)
            );
            transition.play();
            
        }else{
            transition = new FadeTransition(Duration.millis(300), paneLateral);
            transition.setFromValue(0.0);
            transition.setToValue(1.0);
            transition.play();
            root.setLeft(paneLateral);
        }
    }
    boolean validarPanel(String pathSeleccionado){
        return pathSeleccionado.equals(pathActual);
    }

    private <T> T setPane(String path){
        try {
            Pane load;
            if(validarPanel(path)){
                return null;
            }
            pathActual = path;
            FXMLLoader cargar = new FXMLLoader(getClass().getResource(path));
            load = cargar.load();
            load.setMaxWidth(Double.MAX_VALUE);
            load.setMaxHeight(Double.MAX_VALUE);
            root.setCenter(load);   
            AccionesGenerales.agregarTitulos(load);
            return cargar.getController();
        } catch (IOException e) {
           e.printStackTrace();
        }
        return null;
    }
    
}
