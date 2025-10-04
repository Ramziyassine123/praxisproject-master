package com.fhac.estation.openjfx;

import com.fhac.estation.database.DataBaseSingleton;
import com.fhac.estation.inputoutput.Toast;
import com.fhac.estation.utilities.*;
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
import com.fhac.estation.pojo.ParkPlatz;

import java.io.IOException;
import java.net.URL;
import java.sql.*;
import java.util.*;

/**controller class to manage the parks**/
public class WindowPark  implements Initializable {

    @FXML
    Label id;
    @FXML
    ListView<String> listPW;
    @FXML
    TextField name1, elektrifizierungsrate, faktor, anfang, ende, beschreibung, numberPW;
    @FXML
    ComboBox<String> kartentyp, pwBox;
    @FXML
    Button speichern, send, open, add, delete, fetch;

    boolean isAlready;
    Connection c = DataBaseSingleton.getInstance();
    EditingWindow editingWindow;
    String simID = EditingWindow.rootId;
    String parkId = "";

    /** Toast error animation components **/
    String toastMsg1          = "the List is empty";
    String toastMsg2          = "Please select en item";
    int toastMsgTime          = 3000; //2 seconds
    int fadeInTime            = 250; //0.25 seconds
    int fadeOutTime           = 250; //0.25 seconds

    /**fetch the card types from excel**/
    static String sKartentyp = "C:\\Users\\ramzi\\OneDrive\\Dokumente\\praxisData\\fuer_Yassine\\fuer_Yassine\\Weiteres\\KartenTyp.xlsx";
    static List<String> list3;

    static {
        try {
            list3 = ExcelWriterReader.read(sKartentyp,0);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        if (!(name1.getText() == null)){
            try{
                String sql = "SELECT * FROM ParkPlatz WHERE ID = '"+parkId+"'";
                Statement statement = c.createStatement();
                ResultSet queryResult = statement.executeQuery(sql);
                name1.setText(queryResult.getString("Name"));
                kartentyp.getSelectionModel().select(queryResult.getString("kartentyp"));
                elektrifizierungsrate.setText("elektrifizierungsrate");
                faktor.setText("faktor");
                anfang.setText(queryResult.getString("anfangsmonat"));
                ende.setText(queryResult.getString("ende"));
                beschreibung.setText(queryResult.getString("beschreibung"));

        } catch (Exception e) {
                e.printStackTrace();
            }
        } else {
            ObservableList<String> myObservableList2;
            myObservableList2 = FXCollections.observableArrayList(list3);
            kartentyp.setItems(myObservableList2);
            kartentyp.getSelectionModel().selectFirst();
        }
    }

    /**catch the park Id**/
    public void setField(String sendId) {
        parkId = sendId;
        id.setText(parkId);
    }

    public String sendIdParkToPW() {
        return id.getText();
    }

    /**insert the data to excel**/
    public void insertToExcel() {
        ArrayList<ParkPlatz> arrayList = new ArrayList<>();
        arrayList.add(new ParkPlatz(
                parkId,
                name1.getText(),
                listPW.getItems().size(),
                String.valueOf(kartentyp.getSelectionModel().getSelectedItem()),
                Float.parseFloat(elektrifizierungsrate.getText()),
                Float.parseFloat(faktor.getText()),
                anfang.getText(),
                ende.getText(),
                beschreibung.getText(),
                simID)
        );
        try {
            ExcelWriterReader.writePark(arrayList);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**insert data to database**/
    public void insertToParkBase(ActionEvent actionEvent){
        try{
            String sql = "INSERT INTO ParkPlatz values(?,?,?,?,?,?,?,?,?,?);";
            PreparedStatement ps = c.prepareStatement(sql);
            ps.setString( 1, parkId);
            ps.setString( 2, name1.getText());
            ps.setInt(    3, listPW.getItems().size());
            ps.setString( 4, String.valueOf(kartentyp.getSelectionModel().getSelectedItem()));
            ps.setFloat(  5, Float.parseFloat(elektrifizierungsrate.getText()));
            ps.setFloat(  6, Float.parseFloat(faktor.getText()));
            ps.setString( 7, anfang.getText());
            ps.setString( 8, ende.getText());
            ps.setString( 9, beschreibung.getText());
            ps.setString(10, simID);

            ps.execute();

        }catch(SQLException e){
            e.printStackTrace();
        }

        Node node = (Node) actionEvent.getSource();
        Stage stage = (Stage) node.getScene().getWindow();
        stage.close();
    }

    /**Send number of pws to the pw controller**/
    public String sendIdPW(){
        return listPW.getSelectionModel().getSelectedItem().substring(3);
    }

    /**function that adds items to the listView**/
    public void addPW() {
        String uuid;
        if (!Objects.equals(numberPW.getText(), "")) {
            for (int i = 0; i < Integer.parseInt(numberPW.getText()); i++) {
                if (pwBox.getSelectionModel().getSelectedItem() == null){
                    uuid = UUID.randomUUID().toString().replace("-", "");
                    listPW.getItems().add("PW " +uuid);
                } else {
                    listPW.getItems().add("PW "+pwBox.getSelectionModel().getSelectedItem());
                }
            }
            pwBox.getItems().clear();
        } else {
            if (pwBox.getSelectionModel().getSelectedItem() == null){
                uuid = UUID.randomUUID().toString().replace("-", "");
                listPW.getItems().add("PW " +uuid);
            } else {
                listPW.getItems().add("PW " +pwBox.getSelectionModel().getSelectedItem());
                pwBox.getItems().clear();
            }
        }
    }

    /**function that deletes list items**/
    public void deletePW(ActionEvent actionEvent) {
        Node node = (Node) actionEvent.getSource();
        Stage stage = (Stage) node.getScene().getWindow();

        if (!listPW.getItems().isEmpty()) {
            if (listPW.getSelectionModel().getSelectedItem() != null) {
                int selectedID = listPW.getSelectionModel().getSelectedIndex();
                listPW.getItems().remove(selectedID);
            } else {
                Toast.errorMessage(stage, toastMsg2, toastMsgTime, fadeInTime, fadeOutTime);
            }
        }else{
            Toast.errorMessage(stage, toastMsg1, toastMsgTime, fadeInTime, fadeOutTime);
        }
    }

    /**open window to pw controller**/
    public void openWindowPW() {
        if (listPW.getItems().isEmpty()) {
            Toast.errorMessage(App.stageTemp, toastMsg1, toastMsgTime, fadeInTime, fadeOutTime);
        } else if (listPW.getSelectionModel().getSelectedItem() != null) {
            open.setOnMouseClicked(e -> {
                try {
                    FXMLLoader loader = new FXMLLoader(getClass().getResource("Window PW.fxml"));
                    Parent root = loader.load();
                    WindowPW pwPage = loader.getController();
                    //the function that catches the number in pw controller
                    pwPage.setFieldId(sendIdPW());
                    pwPage.setFieldPark(sendIdParkToPW());
                    pwPage.setParentPWController(this);
                    Stage stage = new Stage();
                    stage.setTitle("Window PW");
                    stage.setScene(new Scene(root));
                    stage.show();
                    stage.setResizable(false);
                } catch (IOException ex) {
                    ex.printStackTrace();
                }
            });
        }
    }

    public ArrayList<String> fetchIdsPW(){
        ArrayList<String> array = new ArrayList<>();
        String name;
        String sql = "SELECT name FROM PW";
        try{
            Statement statement = c.createStatement();
            ResultSet queryResult = statement.executeQuery(sql);

            while(queryResult.next()){
                name = queryResult.getString("name");
                array.add(name);
            }

        }catch (Exception e){
            e.printStackTrace();
            e.getCause();
        }
       return array;
    }

    public void generateIdsPW(){
        ObservableList<String> myObservableList;
        myObservableList = FXCollections.observableArrayList(fetchIdsPW());
        pwBox.setItems(myObservableList);
        pwBox.getSelectionModel().selectFirst();
    }

    public void setParentParkController(EditingWindow editingWindow) {
        this.editingWindow = editingWindow;
    }

    public void setField2( String selection ) {
    }
}