package com.jp.normas.view.util;


import javafx.animation.ParallelTransition;
import javafx.animation.ScaleTransition;
import javafx.animation.TranslateTransition;
import javafx.scene.Node;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.Pane;
import javafx.util.Duration;

public class Animaciones {
    private static void efectoSubidaTextfield(Pane container, TextField textfield){
        Label labelEfect = new Label(textfield.getPromptText());
        labelEfect.setStyle(EstilosPersonalidos.estiloTitulosLabel);

        labelEfect.setOnMouseClicked(e -> textfield.requestFocus());
        TranslateTransition moveUp = new TranslateTransition(Duration.millis(200), labelEfect);
        moveUp.setToY(-30);
        ScaleTransition scaleUp = new ScaleTransition(Duration.millis(200), labelEfect);
        scaleUp.setToX(0.9);
        scaleUp.setToY(0.9);

        TranslateTransition moveDown = new TranslateTransition(Duration.millis(200), labelEfect);
        moveDown.setToY(0);
        ScaleTransition scaleDown = new ScaleTransition(Duration.millis(200), labelEfect);
        scaleDown.setToX(1.0);
        scaleDown.setToY(1.0);
        textfield.setPromptText("");
        if (!textfield.getText().isEmpty()) {
            labelEfect.setTranslateY(-10);
            labelEfect.setScaleX(0.9);
            labelEfect.setScaleY(0.9);
        }
        textfield.focusedProperty().addListener((obs, wasFocused, isNowFocused) -> {
            if (isNowFocused || !textfield.getText().isEmpty()) {
                new ParallelTransition(moveUp, scaleUp).play();
            } else {
                if (textfield.getText().isEmpty()) {
                    new ParallelTransition(moveDown, scaleDown).play();
                }
            }
        });

        container.getChildren().add(labelEfect);
    }
    private static void efectoSubidaTextArea(Pane container, TextArea textArea){
        Label labelEfect = new Label(textArea.getPromptText());
        labelEfect.setStyle(EstilosPersonalidos.estiloTitulosLabel);
        
        labelEfect.setOnMouseClicked(e -> textArea.requestFocus());
        
        // Calcular la posición inicial y final basada en el tipo de container
        double posicionInicialY = 0;
        double posicionFinalY = -30;
        
        // Si es un StackPane, necesitamos posicionar el label correctamente
        if (container instanceof javafx.scene.layout.StackPane) {
            // Posicionar el label en la parte superior del TextArea
            labelEfect.setLayoutX(10); // Margen izquierdo
            labelEfect.setLayoutY(container.getHeight()-10); // Margen superior
            posicionInicialY = 10;
            posicionFinalY = -20; // Subir más para que quede en la parte superior
        }
        
        TranslateTransition moveUp = new TranslateTransition(Duration.millis(200), labelEfect);
        moveUp.setToY(posicionFinalY);
        ScaleTransition scaleUp = new ScaleTransition(Duration.millis(200), labelEfect);
        scaleUp.setToX(0.9);
        scaleUp.setToY(0.9);

        TranslateTransition moveDown = new TranslateTransition(Duration.millis(200), labelEfect);
        moveDown.setToY(posicionInicialY);
        ScaleTransition scaleDown = new ScaleTransition(Duration.millis(200), labelEfect);
        scaleDown.setToX(1.0);
        scaleDown.setToY(1.0);
        
        textArea.setPromptText("");
        
        // Si ya hay texto, posicionar el label en la posición final
        if (!textArea.getText().isEmpty()) {
            labelEfect.setTranslateY(posicionFinalY);
            labelEfect.setScaleX(0.9);
            labelEfect.setScaleY(0.9);
        }
        
        textArea.focusedProperty().addListener((obs, wasFocused, isNowFocused) -> {
            if (isNowFocused || !textArea.getText().isEmpty()) {
                new ParallelTransition(moveUp, scaleUp).play();
            } else {
                if (textArea.getText().isEmpty()) {
                    new ParallelTransition(moveDown, scaleDown).play();
                }
            }
        });

        container.getChildren().add(labelEfect);
    }
    
    /**
     * Método específico para TextArea en StackPane que maneja mejor el posicionamiento
     * cuando el TextArea tiene un tamaño grande
     */
    public static void efectoSubidaTextAreaStackPane(javafx.scene.layout.StackPane container, TextArea textArea) {
        Label labelEfect = new Label(textArea.getPromptText());
        labelEfect.setStyle(EstilosPersonalidos.estiloTitulosLabel);
        
        labelEfect.setOnMouseClicked(e -> textArea.requestFocus());
        
        // Posicionar el label en la esquina superior izquierda del TextArea
        labelEfect.setLayoutX(15); // Margen izquierdo
        labelEfect.setLayoutY(15); // Margen superior
        
        // Calcular la posición final basada en el tamaño del TextArea
        double posicionInicialY = 15;
        double posicionFinalY = -25; // Subir más para que quede claramente en la parte superior
        
        TranslateTransition moveUp = new TranslateTransition(Duration.millis(250), labelEfect);
        moveUp.setToY(posicionFinalY);
        ScaleTransition scaleUp = new ScaleTransition(Duration.millis(250), labelEfect);
        scaleUp.setToX(0.85);
        scaleUp.setToY(0.85);

        TranslateTransition moveDown = new TranslateTransition(Duration.millis(250), labelEfect);
        moveDown.setToY(posicionInicialY);
        ScaleTransition scaleDown = new ScaleTransition(Duration.millis(250), labelEfect);
        scaleDown.setToX(1.0);
        scaleDown.setToY(1.0);
        
        textArea.setPromptText("");
        
        // Si ya hay texto, posicionar el label en la posición final
        if (!textArea.getText().isEmpty()) {
            labelEfect.setTranslateY(posicionFinalY);
            labelEfect.setScaleX(0.85);
            labelEfect.setScaleY(0.85);
        }
        
        textArea.focusedProperty().addListener((obs, wasFocused, isNowFocused) -> {
            if (isNowFocused || !textArea.getText().isEmpty()) {
                new ParallelTransition(moveUp, scaleUp).play();
            } else {
                if (textArea.getText().isEmpty()) {
                    new ParallelTransition(moveDown, scaleDown).play();
                }
            }
        });

        container.getChildren().add(labelEfect);
    }
    private static void efectoSubidaComboBox(Pane container, ComboBox<?> combobox){
        Label labelEfect = new Label(combobox.getPromptText());
        labelEfect.setStyle(EstilosPersonalidos.estiloTitulosLabel);

        labelEfect.setOnMouseClicked(e -> combobox.requestFocus());
        TranslateTransition moveUp = new TranslateTransition(Duration.millis(200), labelEfect);
        moveUp.setToY(-30);
        ScaleTransition scaleUp = new ScaleTransition(Duration.millis(200), labelEfect);
        scaleUp.setToX(0.9);
        scaleUp.setToY(0.9);

        TranslateTransition moveDown = new TranslateTransition(Duration.millis(200), labelEfect);
        moveDown.setToY(0);
        ScaleTransition scaleDown = new ScaleTransition(Duration.millis(200), labelEfect);
        scaleDown.setToX(1.0);
        scaleDown.setToY(1.0);
        combobox.setPromptText("");
        if (!combobox.getSelectionModel().isEmpty()) {
            labelEfect.setTranslateY(-10);
            labelEfect.setScaleX(0.9);
            labelEfect.setScaleY(0.9);
        }
        combobox.focusedProperty().addListener((obs, wasFocused, isNowFocused) -> {
            if (isNowFocused || !combobox.getSelectionModel().isEmpty()) {
                new ParallelTransition(moveUp, scaleUp).play();
            } else {
                if (combobox.getSelectionModel().isEmpty()) {
                    new ParallelTransition(moveDown, scaleDown).play();
                }
            }
        });

        container.getChildren().add(labelEfect);
    }

    private static void efectoSubidaDatePicker(Pane container, DatePicker datePicker){
        Label labelEfect = new Label(datePicker.getPromptText());
        labelEfect.setStyle(EstilosPersonalidos.estiloTitulosLabel);

        labelEfect.setOnMouseClicked(e -> datePicker.requestFocus());
        TranslateTransition moveUp = new TranslateTransition(Duration.millis(200), labelEfect);
        moveUp.setToY(-30);
        ScaleTransition scaleUp = new ScaleTransition(Duration.millis(200), labelEfect);
        scaleUp.setToX(0.9);
        scaleUp.setToY(0.9);

        TranslateTransition moveDown = new TranslateTransition(Duration.millis(200), labelEfect);
        moveDown.setToY(0);
        ScaleTransition scaleDown = new ScaleTransition(Duration.millis(200), labelEfect);
        scaleDown.setToX(1.0);
        scaleDown.setToY(1.0);
        datePicker.setPromptText("");
        if (datePicker.getValue() != null) {
            labelEfect.setTranslateY(-10);
            labelEfect.setScaleX(0.9);
            labelEfect.setScaleY(0.9);
        }
        datePicker.focusedProperty().addListener((obs, wasFocused, isNowFocused) -> {
            if (isNowFocused || datePicker.getValue() != null) {
                new ParallelTransition(moveUp, scaleUp).play();
            } else {
                if (datePicker.getValue() == null) {
                    new ParallelTransition(moveDown, scaleDown).play();
                }
            }
        });

        container.getChildren().add(labelEfect);
    }
    
    public static void efectoSubida(Pane container, Node nodo) {
        switch (nodo) {
            case TextField textField -> efectoSubidaTextfield(container, textField);
            case TextArea textArea -> {
                // Si es un StackPane, usar el método específico
                if (container instanceof javafx.scene.layout.StackPane) {
                    efectoSubidaTextAreaStackPane((javafx.scene.layout.StackPane) container, textArea);
                } else {
                    efectoSubidaTextArea(container, textArea);
                }
            }
            case ComboBox<?> comboBox -> efectoSubidaComboBox(container, comboBox);
            case DatePicker datePicker -> efectoSubidaDatePicker(container, datePicker);
            default -> {}
        }
    }
    

}
