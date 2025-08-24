package com.jp.normas.view;

import java.io.IOException;

import com.jp.normas.view.util.AccionesGenerales;
import com.jp.normas.view.util.Alertas;
import com.jp.normas.view.util.Path;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

public class App extends Application{
    public static App app;
    public Stage stageWindow;

    @Override
    public void start(Stage primaryStage) throws Exception {
        app = this;
        stageWindow = primaryStage;
        extracted();
    }
    void setScene(String path){
        Pane load;
        try {
            load = FXMLLoader.load(getClass().getResource(path));
            Scene scene = new Scene(load);
            scene.getStylesheets().add(getClass().getResource(Path.STYLE).toExternalForm());
            AccionesGenerales.agregarTitulos(load);
            stageWindow.setScene(scene);
            stageWindow.show();   
        } catch (IOException e) {
           
        }
        
    }
    private cargaInicial extracted() {
        return new cargaInicial();
    }
    public static void main(String[] args) {
        launch(args);
    }

    private class cargaInicial{
        private String mensajeError;
        public cargaInicial(){
            // Crear un ProgressIndicator y una escena temporal
        javafx.scene.control.ProgressIndicator progressIndicator = new javafx.scene.control.ProgressIndicator();
        javafx.scene.layout.StackPane progressPane = new javafx.scene.layout.StackPane(progressIndicator);
        javafx.scene.Scene progressScene = new javafx.scene.Scene(progressPane, 600, 262);
        stageWindow.setScene(progressScene);
        stageWindow.setTitle("Inicializando...");
        stageWindow.show();

        // Task para la conexión a la base de datos y medir el tiempo
        javafx.concurrent.Task<Void> dbConnectTask = new javafx.concurrent.Task<Void>() {
            
            @Override
            protected Void call() throws Exception {
                try {
                // INSERT_YOUR_CODE
                // Simula una carga de 3 segundos
                Thread.sleep(3000);
                     
                } catch (InterruptedException e) {
                    mensajeError = e.getMessage();
                }
                
                return null;
            }
            @Override
            protected void succeeded() {
                super.succeeded();
                stageWindow.setTitle("PRINCIPAL");
                setScene(Path.PRINCIPAL);
            
            }

            @Override
            protected void failed() {
                super.failed();
                Alertas.alertaError("Error", "Error al entrar", mensajeError);
                stageWindow.close();
            }
        };
        extracted(dbConnectTask);
        }

        private void extracted(javafx.concurrent.Task<Void> dbConnectTask) {
            new Thread(dbConnectTask).start();
        }

    }
}
