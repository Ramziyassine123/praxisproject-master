package com.fhac.estation.openjfx;

import java.io.IOException;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.stage.Stage;

/**Controller of the first gui the user sees when starting the app  **/
public class WelcomeWindow {
    @FXML
    Button toLoginButton, toSignupButton;

    /**functions to switch scenes in the same stage**/
    @FXML
    public void switchToSignUp(ActionEvent actionEvent) throws IOException {
        Scene scene = new Scene(loadFXML("SignUp"));
        Node node = (Node) actionEvent.getSource();
        Stage stage = (Stage) node.getScene().getWindow();
        stage.setScene(scene);
        stage.setResizable(false);
    }
    @FXML
    public void switchToLogin(ActionEvent actionEvent) throws IOException {
        Scene scene = new Scene(loadFXML("Login"));
        Node node = (Node) actionEvent.getSource();
        Stage stage = (Stage) node.getScene().getWindow();
        stage.setScene(scene);
        stage.setResizable(false);
    }
    private static Parent loadFXML(String fxml) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource(fxml + ".fxml"));
        return fxmlLoader.load();
    }
}