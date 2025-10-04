package com.fhac.estation.inputoutput;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.Event;
import javafx.event.EventHandler;
import javafx.scene.control.ComboBox;
import javafx.scene.input.KeyCode;
import javafx.scene.input.MouseButton;

public class AutoCompleteBox implements EventHandler {

    private final ComboBox<String> comboBox;
    final private ObservableList<String> data;

    public AutoCompleteBox(final ComboBox<String> comboBox) {
        this.comboBox = comboBox;
        this.data = comboBox.getItems();

        this.doAutoCompleteBox();
    }

    private void doAutoCompleteBox() {
        this.comboBox.setEditable(true);
        this.comboBox.getEditor().focusedProperty().addListener((observable, oldValue, newValue) -> {
            if(newValue){//mean onfocus
                this.comboBox.show();
            }
        });

        this.comboBox.getEditor().setOnMouseClicked(event ->{
            if(event.getButton().equals(MouseButton.PRIMARY)){
                if(event.getClickCount() == 2){
                    return;
                }
            }
            this.comboBox.show();
        });

        this.comboBox.getSelectionModel().selectedIndexProperty().addListener((observable, oldValue, newValue) -> {
            moveCaret(this.comboBox.getEditor().getText().length());
        });

        this.comboBox.setOnKeyPressed(t -> comboBox.hide());

        this.comboBox.setOnKeyReleased(AutoCompleteBox.this);
    }

    private void setItems() {
        ObservableList<String> list = FXCollections.observableArrayList();

        for (Object datum : this.data) {
            String s = this.comboBox.getEditor().getText().toLowerCase();
            if (datum.toString().toLowerCase().contains(s.toLowerCase())) {
                list.add(datum.toString());
            }
        }

        if(list.isEmpty()) this.comboBox.hide();

        this.comboBox.setItems(list);
        this.comboBox.show();
    }

    private void moveCaret(int textLength) {
        this.comboBox.getEditor().positionCaret(textLength);
    }

    public void handle(Event event) {
        if ((event.getEventType().equals(KeyCode.UP)) || (event.getEventType().equals(KeyCode.DOWN))
                || (event.getEventType(). equals(KeyCode.RIGHT)) || (event.getEventType().equals(KeyCode.LEFT))
                || (event.getEventType().equals(KeyCode.HOME))
                || (event.getEventType().equals(KeyCode.END)) || (event.getEventType().equals(KeyCode.TAB))) {
            return;
        }

        if(event.getEventType().equals(KeyCode.BACK_SPACE)){
            String str = this.comboBox.getEditor().getText();
            if (str != null && str.length() > 0) {
                str = str.substring(0, str.length() - 1);
            }
            if(str != null){
                this.comboBox.getEditor().setText(str);
                moveCaret(str.length());
            }
            this.comboBox.getSelectionModel().clearSelection();
        }

        if(event.getEventType().equals(KeyCode.ENTER) && comboBox.getSelectionModel().getSelectedIndex()>-1)
            return;

        setItems();
    }

}