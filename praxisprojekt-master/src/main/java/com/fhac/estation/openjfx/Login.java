package com.fhac.estation.openjfx;

import com.fhac.estation.inputoutput.Toast;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import com.fhac.estation.database.DataBaseSingleton;
import javafx.stage.Stage;

import java.io.IOException;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

/**Class to manage logins**/

public class Login{

    /**Toast variables**/
    String toastMsg1 = "Invalid Login. Try again.";
    String toastMsg2 = "Please enter Username and Password.";
    int toastMsgTime = 2000; //3.5 seconds
    int fadeInTime   = 250; //0.5 seconds
    int fadeOutTime  = 250; //0.5 seconds

    static String username;

    /**Fxml variables**/
    @FXML
    private Button loginButton;
    @FXML
    private TextField usernameTextField;
    @FXML
    private TextField passwordTextField;


    /**check if the username and password isn't already used**/
    private boolean validateLogin(){
        boolean result = false;
        Connection con = DataBaseSingleton.getInstance();
        String verifyLogin = "SELECT count(1) FROM User WHERE Name = '" + usernameTextField.getText() +
                "' AND Password = '" +passwordTextField.getText()+ "'";
        try{
            Statement statement = con.createStatement();
            try (ResultSet queryResult = statement.executeQuery(verifyLogin)) {
                while (queryResult.next()) result = queryResult.getInt(1) == 1;
            }
        }catch (Exception e){
            e.printStackTrace();
            e.getCause();
        }
        return result;
    }

    /**log the user into the app**/
    public void login(){
        boolean lol;
        if (!usernameTextField.getText().isBlank() && !passwordTextField.getText().isBlank()){
            lol = validateLogin();
            if (lol) {
                username = usernameTextField.getText();
                loginButton.setOnMouseClicked(e -> {
                    App.stageTemp.close();
                    openWindow();
                });
                    }else{
                Toast.errorMessage(App.stageTemp, toastMsg1, toastMsgTime, fadeInTime, fadeOutTime);
            }
        } else {
            Toast.errorMessage(App.stageTemp, toastMsg2, toastMsgTime, fadeInTime, fadeOutTime);
        }
    }

    public void openWindow(){
                try {
                    FXMLLoader loader = new FXMLLoader(getClass().getResource("Simulation.fxml"));
                    Parent root = loader.load();
                    SimulationController simulationController = loader.getController();
                    simulationController.setParentSimControllerLogin(this);
                    Stage stage = new Stage();
                    stage.setTitle("Window Simulations");
                    stage.setScene(new Scene(root));
                    stage.show();
                    stage.setResizable(false);
                } catch (IOException ex) {
                    ex.printStackTrace();
                }
            }

    /**Switch scenes**/
    @FXML
    public void switchToPrimary(ActionEvent actionEvent) throws IOException {
        Scene scene = new Scene(loadFXML("WelcomeWindow"));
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
