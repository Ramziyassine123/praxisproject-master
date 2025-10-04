package com.fhac.estation.openjfx;

import com.fhac.estation.database.DataBaseSingleton;
import com.fhac.estation.inputoutput.Toast;
import com.fhac.estation.utilities.JsonConfig;

import com.fhac.estation.utilities.JsonFiles;
import com.fhac.estation.utilities.SpeicherData;
import com.fhac.estation.utilities.WriteDockerFiles;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;
import java.sql.*;
import java.util.Objects;
import java.util.TreeMap;
import java.util.UUID;

public class Exporter {

    @FXML
    ListView<String> listView;
    @FXML
    TextField simNameField, numEpField, simPeriodField;
    @FXML
    Button back, export, saveBase, open, delete, add;

    Connection c = DataBaseSingleton.getInstance();

    /** Toast error animation components **/
    String toastMsg1          = "the List is empty";
    String toastMsg2          = "Please select en item";
    int toastMsgTime          = 2000; //2 seconds
    int fadeInTime            = 250; //0.25 seconds
    int fadeOutTime           = 250; //0.25 seconds

    /**function that inserts the roots in the database**/
    public void insertToWurzelBase() {
        int userId = 0;
        String s = EditingWindow.rootId;
        try{
            String id = "SELECT ID FROM USER WHERE Name ='"+Login.username+"'";
            Statement statement = c.createStatement();
            ResultSet queryResult = statement.executeQuery(id);
            while(queryResult.next()){
                userId = queryResult.getInt("ID");
            }
            String sql = "INSERT INTO Wurzel values(?,?,?,?);";
            PreparedStatement ps = c.prepareStatement(sql);
            ps.setString(1, s);
            ps.setString(2,"Root");
            ps.setInt(3, userId);
            ps.setString(4, simNameField.getText());
            ps.execute();

        }   catch(SQLException e){
            e.printStackTrace();
        }
    }

    /**function that inserts the simulations in the database**/
    public void insertToSimBase() {
        TreeMap<String, Object> map = EditingWindow.rootMap;
        String s = EditingWindow.rootId;
        int userId = 0;
        try{
            String id = "SELECT ID FROM USER WHERE Name ='"+Login.username+"'";
            Statement statement = c.createStatement();
            ResultSet queryResult = statement.executeQuery(id);
            while(queryResult.next()){
                userId = queryResult.getInt("ID");
            }
            String sql = "INSERT INTO Simulations values(?,?,?,?,?,?);";
            PreparedStatement ps = c.prepareStatement(sql);
            ps.setString(1,s);
            ps.setString(2, String.valueOf(map));
            ps.setString(3, simNameField.getText());
            ps.setInt(4, userId);
            ps.setInt(5, Integer.parseInt(simPeriodField.getText()));
            ps.setInt(6, listView.getItems().size());
            ps.execute();

        }   catch(SQLException e){
            e.printStackTrace();
        }
    }

    /**Call database functions**/
    public void insertToDataBase() {
        insertToWurzelBase();
        insertToSimBase();
    }

    public void addEps() {
        String id;
        if (!Objects.equals(numEpField.getText(), "")) {
            for (int i = 0; i < Integer.parseInt(numEpField.getText()); i++) {
                id = String.valueOf(UUID.randomUUID());
                listView.getItems().add("EP " +id);
            }
        } else {
            id = String.valueOf(UUID.randomUUID());
            listView.getItems().add("EP " +id);
        }
    }

    public void delete(ActionEvent actionEvent) {
        Node node = (Node) actionEvent.getSource();
        Stage stage = (Stage) node.getScene().getWindow();

        if (!listView.getItems().isEmpty()) {
            if (listView.getSelectionModel().getSelectedItem() != null) {
                int selectedID = listView.getSelectionModel().getSelectedIndex();
                listView.getItems().remove(selectedID);
            } else {
                Toast.errorMessage(stage, toastMsg2, toastMsgTime, fadeInTime, fadeOutTime);
            }
        }else{
            Toast.errorMessage(stage, toastMsg1, toastMsgTime, fadeInTime, fadeOutTime);
        }
    }

    /**Open eps Window**/
    public void openWindowEps() {
        int selectedID = listView.getSelectionModel().getSelectedIndex();
        if(listView.getItems().isEmpty()){
            Toast.errorMessage(App.stageTemp, toastMsg1, toastMsgTime, fadeInTime, fadeOutTime);
        }else if (listView.getItems().get(selectedID).contains("EP")) {
            open.setOnMouseClicked(e -> {
                try {
                    FXMLLoader loader = new FXMLLoader(getClass().getResource("Window Eps.fxml"));
                    Parent root = loader.load();
                    WindowEps epPage= loader.getController();
                    epPage.setParentEpsController(this);
                    Stage stage = new Stage();
                    stage.setTitle("Window Eps");
                    stage.setScene(new Scene(root));
                    stage.show();
                } catch (IOException ex) {
                    ex.printStackTrace();
                }
            });
        }
    }

    /**
     function to export the simulation to a json file
     */
    public void export() throws IOException {
        String path = "C:\\Users\\ramzi\\OneDrive\\Dokumente\\praxisData";
        SpeicherData.makeDir(path);

        WriteDockerFiles.writeDockerCompose();
        JsonFiles.convertChargingToJson();
        JsonFiles.convertLadeToJson();
        JsonFiles.convertParkingToJson();
        JsonFiles.convertEpToJson();
        JsonFiles.convertDsoToJson();
        JsonFiles.convertOcpiToJson();
        JsonConfig.getConfigPrep();
        JsonConfig.getConfigSim();
        JsonConfig.getMobsimParkingSpot();

        System.out.println("Done");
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
}
