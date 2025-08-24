package com.jp.normas.view.util;

import javafx.scene.control.ButtonBar;

public class Alertas {

    public static void alertaError(String titulo, String header, String cuerpo){
        javafx.scene.control.Alert alert = new javafx.scene.control.Alert(javafx.scene.control.Alert.AlertType.ERROR);
                alert.setTitle(titulo);
                alert.setHeaderText(header);
                alert.setContentText(cuerpo);
                alert.showAndWait();
    }
    public static void alertaInformacion(String titulo, String header, String cuerpo){
        javafx.scene.control.Alert alert = new javafx.scene.control.Alert(javafx.scene.control.Alert.AlertType.INFORMATION);
                alert.setTitle(titulo);
                alert.setHeaderText(header);
                alert.setContentText(cuerpo);
                alert.showAndWait();
    }
    public static ButtonBar.ButtonData alertaAviso(String titulo, String header, String cuerpo){
        javafx.scene.control.Alert alert = new javafx.scene.control.Alert(javafx.scene.control.Alert.AlertType.CONFIRMATION);
                alert.setTitle(titulo);
                alert.setHeaderText(header);
                alert.setContentText(cuerpo);
                alert.showAndWait();
                return alert.getResult().getButtonData();
    }
    
}
