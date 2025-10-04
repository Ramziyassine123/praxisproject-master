package com.fhac.estation.openjfx;

import com.fhac.estation.inputoutput.Toast;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.*;
import com.fhac.estation.database.DataBaseSingleton;
import com.fhac.estation.pojo.Evse;
import com.fhac.estation.utilities.ExcelWriterReader;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

import java.io.IOException;
import java.sql.*;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;

/**Class to manage the EVSEs**/
public class WindowEvse{

    @FXML
    Pane paneAc, paneDc;
    @FXML
    TextField maxLeistung, stromLabel, nameEvse;
    @FXML
    Label idLabel;
    @FXML
    ToggleGroup radioButtons;
    @FXML
    RadioButton AC, DC;
    @FXML
    ComboBox<String> connectorsAC, connectorsDC;
    @FXML
    ComboBox<Integer> phasen;
    @FXML
    Button excelButton, databaseButton;

    public WindowLade windowsLade;
    Connection con = DataBaseSingleton.getInstance();

    String toastMsg          = "Please select Phasen before selecting the steckerArt";
    int toastMsgTime          = 2000; //2 seconds
    int fadeInTime            = 250; //0.25 seconds
    int fadeOutTime           = 250; //0.25 seconds

    static String lade;
    /**fetching connectors from Excel using lists**/
    static List<String> list1;
    static List<String> list2;
    static List<String> list3;
    static String sConnectors = "C:\\Users\\ramzi\\OneDrive\\Dokumente\\praxisData\\fuer_Yassine\\fuer_Yassine\\Weiteres\\ConnectorsTypes.xlsx";

    static {
        try {
            list1 = ExcelWriterReader.read(sConnectors,0);
        } catch (IOException e) {
            e.printStackTrace();
        }
        try {
            list2 = ExcelWriterReader.read(sConnectors,1);
        } catch (IOException e) {
            e.printStackTrace();
        }
        try {
            list3 = ExcelWriterReader.read(sConnectors,2);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**get EvseId from Ladesaule Controller**/
    public void setFieldId(String textLabel){
        idLabel.setText(textLabel);
    }

    public void setLadeId(String ladeId){
        lade = ladeId;
    }

    public void getPhasen(){
        phasen.getItems().clear();
        phasen.getItems().add(1);
        phasen.getItems().add(2);
        phasen.getItems().add(3);
    }

    /**Sort the AC connectors depending on the phases**/
    public void getConnectorAC() {
            ObservableList<String> myObservableList1;
            myObservableList1 = FXCollections.observableArrayList(list2);
            ObservableList<String> myObservableList2;
            myObservableList2 = FXCollections.observableArrayList(list3);
            int str1 = phasen.getSelectionModel().getSelectedItem();
            if (str1 == 0){
                Toast.errorMessage(App.stageTemp, toastMsg, toastMsgTime, fadeInTime, fadeOutTime);
            } else {
                switch (str1) {
                    case 1:
                        connectorsAC.getItems().clear();
                        connectorsAC.setItems(myObservableList1);
                        connectorsAC.getSelectionModel().selectFirst();
                        connectorsAC.setItems(myObservableList2);
                        connectorsAC.getSelectionModel().selectFirst();
                        break;
                    case 2:
                        connectorsAC.getItems().clear();
                        connectorsAC.setItems(myObservableList1);
                        connectorsAC.getSelectionModel().selectFirst();
                        break;
                    case 3:
                        connectorsAC.getItems().clear();
                        connectorsAC.setItems(myObservableList2);
                        connectorsAC.getSelectionModel().selectFirst();
                        break;
                }
            }

    }

    /**Show the DC connectors**/
    public void getConnectorDC(){
        ObservableList<String> myObservableList;
        myObservableList = FXCollections.observableArrayList(list1);
            connectorsDC.setItems(myObservableList);
            connectorsDC.getSelectionModel().selectFirst();
    }

    /**deactivate the border pane depending on the type of current **/
    public boolean getSelectedStromTyp(){
        String toggle= String.valueOf(radioButtons.getSelectedToggle());
        boolean result;
        if (toggle.equals("RadioButton[id=DC, styleClass=radio-button]'DC'")){
            paneAc.setDisable(true);
            paneDc.setDisable(false);
            result = false;
        } else {
            paneAc.setDisable(false);
            paneDc.setDisable(true);
            result = true;
        }
        return result;
    }

    /**Communicate with the ladesaüle controller**/
    public void setParentEvseController(WindowLade windowsLade){
        this.windowsLade = windowsLade;
    }

    /**Save up the parks in arrays**/
    public ArrayList<Object> saveEvseData(){
        ArrayList<Object> listEvse = new ArrayList<>();

        if (getSelectedStromTyp()){
            float f = Float.parseFloat(stromLabel.getText());
            DecimalFormat df = new DecimalFormat("#.00");

            listEvse.add("AC");
            listEvse.add(phasen.getSelectionModel().getSelectedItem());
            listEvse.add(connectorsAC.getSelectionModel().getSelectedItem());
            listEvse.add(df.format(f));

        } else {
            float f = Float.parseFloat(maxLeistung.getText());
            DecimalFormat df = new DecimalFormat("#.00");

            listEvse.add("DC");
            listEvse.add(df.format(f));
            listEvse.add(connectorsDC.getSelectionModel().getSelectedItem());
        }

        return listEvse;
    }

    /**insert Evses to database**/
    public void insertToDataBase(ActionEvent actionEvent) {
        try{
            ArrayList<Object> listEvse;
            listEvse = saveEvseData();
            String s = "INSERT INTO Evse values(?,?,?,?,?,?,?,?);";
            PreparedStatement ps = con.prepareStatement(s);

            if (getSelectedStromTyp()){
                ps.setObject(1, idLabel.getText());
                ps.setObject(2, listEvse.get(1));//phasen
                ps.setObject(3, listEvse.get(3));//strom
                ps.setObject(4, listEvse.get(2));//Connector
                ps.setObject(6, listEvse.get(0)); //AC
                ps.setObject(7, lade);
                ps.setObject(8, nameEvse.getText());
                ps.execute();
            } else {
                ps.setObject(1, idLabel.getText());
                ps.setObject(4, listEvse.get(2)); // Dc
                ps.setObject(5, listEvse.get(1)); //stecker
                ps.setObject(6, listEvse.get(0)); //maxleistung
                ps.setObject(7, lade);
                ps.setObject(8, nameEvse.getText());
                ps.execute();
            }

            }catch(SQLException e){
                e.printStackTrace();
            }
            //Close the window after inserting the data
            Node node = (Node) actionEvent.getSource();
            Stage stage = (Stage) node.getScene().getWindow();
            stage.close();

    }

    /**insert Evses to Excel**/
    public void insertToExcel() {
        ArrayList<Evse> arrayList = new ArrayList<>();

        if (getSelectedStromTyp()){
            arrayList.add(new Evse(idLabel.getText(), phasen.getSelectionModel().getSelectedItem(), Float.parseFloat(stromLabel.getText()) , connectorsAC.getSelectionModel().getSelectedItem(), lade,"AC", 0, nameEvse.getText()));
        } else {
            arrayList.add(new Evse(idLabel.getText(), 0, 0 , connectorsDC.getSelectionModel().getSelectedItem(), lade,"DC",  Float.parseFloat(maxLeistung.getText()), nameEvse.getText()));
        }

        try {
            ExcelWriterReader.writeEvse(arrayList);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

