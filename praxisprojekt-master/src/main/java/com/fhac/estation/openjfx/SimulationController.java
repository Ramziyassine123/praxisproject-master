package com.fhac.estation.openjfx;

import java.io.IOException;
import java.net.URL;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ResourceBundle;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import com.fhac.estation.database.DataBaseSingleton;
import javafx.stage.Stage;

/**Class that manages the saved up simulations**/

public class SimulationController implements Initializable {
    Login login;
    SignUp signUp;
    static String user;

    @FXML
    ListView<String> simList;
    @FXML
    Label name;
    @FXML
    Button start, back;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        if (Login.username == null){
            name.setText("Welcome "+SignUp.username);
            user = SignUp.username;
        } else if (SignUp.username == null) {
            name.setText("Welcome " + Login.username);
            user = Login.username;
        }
        fetchSimulations();
    }

    /**Fetch simulation names from the database**/
    public void fetchSimulations(){
        String idNumber = "";

        Connection con = DataBaseSingleton.getInstance();
        String id = "SELECT ID FROM USER WHERE Name ='"+user+"'";
        try{
            Statement statement = con.createStatement();
            ResultSet queryResult = statement.executeQuery(id);
            while (queryResult.next()) {
                idNumber = queryResult.getString("ID");
            }
            String name = "SELECT Name FROM Simulations WHERE UserId ='"+idNumber+"'";
            ResultSet queryResult2 = statement.executeQuery(name);

            while(queryResult2.next()){
                String simName = queryResult2.getString("Name");
                simList.getItems().add(simName);
            }
        }catch (Exception e){
            e.printStackTrace();
            e.getCause();
        }
    }


    /**Switch scenes**/
    @FXML
    private void switchToLogin(ActionEvent actionEvent) throws IOException {
        Scene scene = new Scene(loadFXML("Login"));
        Node node = (Node) actionEvent.getSource();
        Stage stage = (Stage) node.getScene().getWindow();
        stage.setScene(scene);
        stage.setResizable(false);
    }

    @FXML
    public void switchToEditingWindow(ActionEvent actionEvent) throws IOException {
        Scene scene = new Scene(loadFXML("Editing Window"));
        Node node = (Node) actionEvent.getSource();
        Stage stage = (Stage) node.getScene().getWindow();
        stage.setScene(scene);
        stage.setResizable(false);

    }
    private static Parent loadFXML(String fxml) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource(fxml + ".fxml"));
        return fxmlLoader.load();
    }


    public void setParentSimControllerLogin(Login login) {
        this.login = login;
    }

    public void setParentSimControllerSignup(SignUp signUp) { this.signUp = signUp;
    }


}