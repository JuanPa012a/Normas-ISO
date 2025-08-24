package com.jp.normas.view.util;

import java.text.DecimalFormat;

import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.SplitPane;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.Pane;

public class AccionesGenerales {
    public static void limpiarCampos(Parent parent) {
        for (Node node : parent.getChildrenUnmodifiable()) {
            switch (node) {
                case TextField textfield -> textfield.clear();
                case TextArea textArea -> textArea.clear();
                case ComboBox<?> comboBox -> comboBox.getSelectionModel().clearSelection();
                case DatePicker datePicker -> datePicker.setValue(null);
                case Parent parent1 -> limpiarCampos(parent1);
                default -> {
                }
            }
        }

    }
    private static Pane nodeAnterior;
    public static void agregarTitulos(Parent parent) {
        try{
        for (Node node : parent.getChildrenUnmodifiable()) {
            switch (node) {
                case TextField textfield -> Animaciones.efectoSubida((Pane) nodeAnterior, textfield);
                case TextArea textArea -> Animaciones.efectoSubida((Pane) nodeAnterior, textArea);
                case ComboBox<?> combo  -> Animaciones.efectoSubida((Pane) nodeAnterior, combo);
                case DatePicker datePicker -> Animaciones.efectoSubida((Pane) nodeAnterior, datePicker);
                case SplitPane parent1 -> parent1.getItems().stream().forEach(
                    p-> agregarTitulos((Pane) p) 
                );
                case Pane pane -> {
                    nodeAnterior = (Pane) node; 
                    agregarTitulos(pane);}
                default -> {
                }
            }
        }
    }catch(Exception e){}

    }

    public static Double parseDouble(String texto){
        return Double.valueOf(texto);
    }
    public static Integer parseInteger(String texto){
        return Integer.valueOf(texto);
    }

    
     
        public static void formatearTextField(TextField textField){
            DecimalFormat formatter = new DecimalFormat("#,###");
            formatter.setGroupingUsed(true);

            textField.setOnKeyTyped(event -> {
                String character = event.getCharacter();
                if (!character.matches("[0-9]")) {
                    event.consume(); // bloquear letras o símbolos
                }
            });

            textField.textProperty().addListener((obs, oldText, newText) -> {
                if (newText == null || newText.isEmpty()) return;

                // Eliminar todo lo que no sea dígito
                String raw = newText.replaceAll("[^\\d]", "");

                // Evitar bucle infinito
                if (!raw.matches("\\d*")) return;

                try {
                    long value = raw.isEmpty() ? 0 : Long.parseLong(raw);
                    String formatted = raw.isEmpty() ? "" : formatter.format(value);

                    if (!formatted.equals(textField.getText())) {
                        textField.setText(formatted);
                        textField.positionCaret(formatted.length());
                    }
                } catch (NumberFormatException e) {
                    // ignorar si no es un número válido
                }
            });
        }

    public class TextFieldFormatterDecimal{
        
    }

    public static void agregarStringsCombobox(TextField textfield, ComboBox<String> comboBox){
        textfield.addEventHandler(KeyEvent.ANY, e -> {
     if (e.getCode() == KeyCode.ENTER) {
        String newItem = textfield.getText();
        if (!newItem.isEmpty() && !comboBox.getItems().contains(newItem)) {
            comboBox.getItems().add(newItem);
            comboBox.getSelectionModel().select(newItem);
        }
        e.consume(); // Opcional: evita que el ComboBox haga algo más con Enter
    }
});
    }
}
