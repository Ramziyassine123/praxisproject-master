package com.fhac.estation.openjfx;

import com.fhac.estation.database.DataBaseSingleton;
import com.fhac.estation.utilities.ExcelWriterReader;
import com.fhac.estation.utilities.RandomToken;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.sql.*;
import java.util.List;
import java.util.ResourceBundle;

/**Contoller class to manage the PWs**/
public class WindowPW implements Initializable {

    @FXML
    Button save, fetch;
    @FXML
    ChoiceBox<String> parkhaus;

    String token;
    WindowPark windowPark;
    Connection c = DataBaseSingleton.getInstance();
    String idPW;
    String idPark;

    static List<String> list2;
    static String sParkHaus = "C:\\Users\\ramzi\\OneDrive\\Dokumente\\praxisData\\fuer_Yassine\\fuer_Yassine\\Weiteres\\ParkHausModels1.xlsx";
    static {
        try {
            list2 = ExcelWriterReader.read(sParkHaus, 0);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void initialize( URL url, ResourceBundle resourceBundle) {
        ObservableList<String> myObservableList1;
        myObservableList1 = FXCollections.observableArrayList(list2);
        parkhaus.setItems(myObservableList1);
        parkhaus.getSelectionModel().selectFirst();

        token = RandomToken.getAlphaNumericString(43);
    }
    /**
     * show the ids on the gui
     **/
    public void generateParkHaus() {

    }

    /**get number of pws and park id from park Controller**/
    public void setFieldId(String sendIdPW){
        idPW = sendIdPW;
    }

    public void setFieldPark(String sendIdPark) {
        idPark = sendIdPark;
    }



    /**database function**/
    public void insertToPwBase(ActionEvent actionEvent) {
        try {
            String sql = "INSERT INTO PW values(?,?,?,?);";
            PreparedStatement ps = c.prepareStatement(sql);
            ps.setString(1, idPW);
            ps.setString(2, parkhaus.getSelectionModel().getSelectedItem());
            ps.setString(3, idPark);
            ps.setString(4, token);
            ps.execute();

        } catch (SQLException e) {
            e.printStackTrace();
        }

        Node node = (Node) actionEvent.getSource();
        Stage stage = (Stage) node.getScene().getWindow();
        stage.close();
    }

    public void setParentPWController(WindowPark windowPark) {
        this.windowPark = windowPark;
    }

}
