package com.fhac.estation.openjfx;

import com.fhac.estation.inputoutput.Toast;
import com.fhac.estation.utilities.ExcelWriterReader;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;
import com.fhac.estation.database.DataBaseSingleton;
import com.fhac.estation.pojo.Ladesaule;
import java.io.IOException;
import java.net.URL;
import java.sql.*;
import java.util.*;

/**Class to manage Ladesäule**/
public class WindowLade  implements Initializable {
    @FXML
    Button edit, add, delete, sendExcel, sendDataBase, fetchEvse;
    @FXML
    ListView<String> listView;
    @FXML
    TextField ladeId, modellName, hersteller, nummerEvse;
    @FXML
    ComboBox<String> evseId;

    EditingWindow editingWindow;
    Connection c = DataBaseSingleton.getInstance();

    String simID;
    String parkID;
    String netzID;
    String selection;
    String toastMsg1          = "the List is empty";
    String toastMsg2          = "Please select en item";
    int toastMsgTime          = 2000; //2 seconds
    int fadeInTime            = 250; //0.25 seconds
    int fadeOutTime           = 250; //0.25 seconds

    static List<String> list;
    static String sEvseId = "C:\\Users\\ramzi\\OneDrive\\Dokumente\\praxisData\\fuer_Yassine\\fuer_Yassine\\Weiteres\\EvseModels.xlsx";
    /*fetch ids*/
    static {
        try {
            list= ExcelWriterReader.read(sEvseId, 1);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    public void setIdParents( ArrayList<String> idParents )  {

        if (idParents.get(0).equals("park")){
            parkID = idParents.get(1);
            netzID = idParents.get(2);
        }else if (idParents.get(0).equals("netz")){
            parkID = idParents.get(2);
            netzID = idParents.get(1);
        }else{
            System.out.println("error");

        }
    }

    /**Insert ids into the choicebox**/
    public void generateIds(){
        ObservableList<String> myObservableList;
        myObservableList = FXCollections.observableArrayList(list);
        evseId.setItems(myObservableList);
        evseId.getSelectionModel().selectFirst();
    }

    public void addLadePunkt() {
        String uuid;
        if (!Objects.equals(nummerEvse.getText(), "")) {
            for (int i = 0; i < Integer.parseInt(nummerEvse.getText()); i++) {
                if (evseId.getSelectionModel().getSelectedItem() == null){
                    uuid = UUID.randomUUID().toString().replace("-", "");
                    listView.getItems().add("LadePunkt " +uuid);
                } else {
                    listView.getItems().add("LadePunkt "+evseId.getSelectionModel().getSelectedItem());
                }
            }
            evseId.getItems().clear();
        } else {
            if (evseId.getSelectionModel().getSelectedItem() == null){
                uuid = UUID.randomUUID().toString().replace("-", "");
                listView.getItems().add("LadePunkt " +uuid);
            } else {
                listView.getItems().add("LadePunkt " +evseId.getSelectionModel().getSelectedItem());
                evseId.getItems().clear();
            }
        }
    }

    /**Save up the parks in arrays**/
    public ArrayList<String> saveLadeData(){
        ArrayList<String> list = new ArrayList<>();
        String simID = EditingWindow.rootId;
        list.add(ladeId.getText());
        list.add(modellName.getText());
        list.add(hersteller.getText());
        list.add(String.valueOf(listView.getItems().size()));
        list.add(simID);
        list.add(parkID);
        list.add(netzID);
        return list;
    }

    /**insert data to database**/
    public void insertToDataBase(ActionEvent actionEvent) {
        try{
            ArrayList<String> listLade;
            listLade = saveLadeData();
            String simID = EditingWindow.rootId;

            String s = "INSERT INTO LadeSaule values(?,?,?,?,?,?,?);";
            PreparedStatement ps = c.prepareStatement(s);

            ps.setString(1, listLade.get(0));
            ps.setString(2, listLade.get(1));
            ps.setString(3, listLade.get(2));
            ps.setString(4, String.valueOf(listLade.get(3)));
            ps.setString(5, simID);
            ps.setString(6, parkID);
            ps.setString(7, netzID);

            ps.execute();
        }catch(SQLException e){
            e.printStackTrace();
        }

    }

    /**insert data to Excel**/
    public void insertToExcel() {
        ArrayList<Ladesaule> arrayList = new ArrayList<>();
        arrayList.add(new Ladesaule(ladeId.getText(), modellName.getText(), hersteller.getText(), listView.getItems().size(), simID, parkID, netzID));
        try {
            ExcelWriterReader.writeLade(arrayList);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void setField2( String selection ) {
        modellName.setText(selection);
        this.selection = selection;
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

    public String sendId(){
        return listView.getSelectionModel().getSelectedItem().substring(10);
    }

    public void setField(String sendId) {
        ladeId.setText(sendId);
    }

    /**Open the Evses Window**/
    public void openWindowEvse() {
        if (listView.getItems().isEmpty()) {
            Toast.errorMessage(App.stageTemp, toastMsg1, toastMsgTime, fadeInTime, fadeOutTime);
        } else {
            edit.setOnMouseClicked(e -> {
                try {
                    FXMLLoader loader = new FXMLLoader(getClass().getResource("Window Evse.fxml"));
                    Parent root = loader.load();
                    WindowEvse evsePage = loader.getController();
                    evsePage.setFieldId(sendId());
                    evsePage.setLadeId(saveLadeData().get(0));
                    evsePage.setParentEvseController(this);
                    Stage stage = new Stage();
                    stage.setTitle("Window Evse");
                    stage.setScene(new Scene(root));
                    stage.show();
                    stage.setResizable(false);
                } catch (IOException ex) {
                    ex.printStackTrace();
                }
            });
        }
    }

    /**function to communicate with the editing controller**/
    public void setParentLadeController(EditingWindow editingWindow) {
        this.editingWindow = editingWindow;
    }


    @Override
    public void initialize( URL url, ResourceBundle resourceBundle ) {
        if (!(modellName.getText() == null)){
            ArrayList<String> array = new ArrayList<>();
            try{
                String s1 = "SELECT * FROM LadeSaule WHERE ModellName = '"+modellName+"'";
                Statement statement = c.createStatement();
                ResultSet queryResult = statement.executeQuery(s1);
                ladeId.setText(queryResult.getString("ID"));
                nummerEvse.setText(queryResult.getString("AnzahlLadepunkt"));
                hersteller.setText(queryResult.getString("Hersteller"));
                String s2 = "SELECT id FROM Evse WHERE LadeId = '"+ladeId+"'";
                Statement statement2 = c.createStatement();
                ResultSet queryResult2 = statement2.executeQuery(s2);
                while(queryResult2.next()){
                    array.add(queryResult2.getString("id"));
                }
                listView.setItems((ObservableList<String>) array);

            }catch(SQLException e){
                e.printStackTrace();
            }
        } else {
            System.out.println("empty");
        }
    }
}