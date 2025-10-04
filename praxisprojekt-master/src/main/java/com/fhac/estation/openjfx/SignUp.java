package com.fhac.estation.openjfx;

import com.fhac.estation.inputoutput.Toast;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.TextField;
import com.fhac.estation.database.DataBaseSingleton;
import javafx.stage.Stage;

import java.io.IOException;
import java.sql.*;

/**Class to manage the registration of users **/
public class SignUp {

    String toastMsg     = "Username and/or email already taken, please try again";
    String toastMsg1    = "please fill all fields";
    int toastMsgTime          = 3000; //2 seconds
    int fadeInTime            = 250; //0.25 seconds
    int fadeOutTime           = 250; //0.25 seconds

    static String username;
    @FXML
    TextField usernameField, passwordField, emailField;

    Connection con = DataBaseSingleton.getInstance();

    /**function to check if user is already in database**/
    private boolean DuplicationCheck() throws SQLException {
        String checkUser = usernameField.getText();
        String checkEmail = emailField.getText();
        boolean result = false;

        Statement statement = con.createStatement();
        ResultSet res = statement.executeQuery("SELECT Name, Email FROM User;");

        while (res.next()) {
            result = (checkUser.equals(res.getString("Name"))) && (checkEmail.equals(res.getString("Email")));
            if (result) {
                break;
            }
        }
        return result;
    }

    @FXML
    private void register() throws IOException, SQLException {
        if (usernameField.getText().isEmpty() || passwordField.getText().isEmpty() || emailField.getText().isEmpty() ) {
            Toast.errorMessage(App.stageTemp, toastMsg1, toastMsgTime, fadeInTime, fadeOutTime);
            } else if(!DuplicationCheck()) {
                try{
                    username = usernameField.getText();
                    //insert into database
                    PreparedStatement statement = con.prepareStatement("INSERT INTO User values(?,?,?,?);");
                    statement.setString(2, usernameField.getText());
                    statement.setString(3, passwordField.getText());
                    statement.setString(4, emailField.getText());

                    statement.execute();

                    //move to other window
                    App.stageTemp.close();
                    openWindow();
                } catch(SQLException e){
                    //reload window + error message
                    App.setRoot("SignUp");
                    Toast.errorMessage(App.stageTemp, toastMsg, toastMsgTime, fadeInTime, fadeOutTime);
                }
            } else {
                App.setRoot("SignUp");
                Toast.errorMessage(App.stageTemp, toastMsg, toastMsgTime, fadeInTime, fadeOutTime);
            }
        }

    public void openWindow(){
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("Simulation.fxml"));
            Parent root = loader.load();
            SimulationController simulationController = loader.getController();
            simulationController.setParentSimControllerSignup(this);
            Stage stage = new Stage();
            stage.setTitle("Window Simulations");
            stage.setScene(new Scene(root));
            stage.show();
            stage.setResizable(false);
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }

    //return to first window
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