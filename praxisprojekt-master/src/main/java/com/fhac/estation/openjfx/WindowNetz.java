package com.fhac.estation.openjfx;

import com.fhac.estation.database.DataBaseSingleton;
import com.fhac.estation.inputoutput.AutoCompleteBox;
import com.fhac.estation.utilities.ExcelWriterReader;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import java.io.IOException;
import com.fhac.estation.pojo.Netzanschluss;

import java.net.URL;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

/**Class to manage the nets**/
public class WindowNetz implements Initializable {

    EditingWindow editingWindow;
    Connection c = DataBaseSingleton.getInstance();
    @FXML
    Button sendExcel, sendBack;
    @FXML
    ComboBox<String> ids;

    /**
     * fetch the nets ids from excel
     **/
    static List<String> list1;
    static String sNetzId = "C:\\Users\\ramzi\\OneDrive\\Dokumente\\praxisData\\fuer_Yassine\\fuer_Yassine\\Weiteres\\new_nodes1.xlsx";

    static {
        try {
            list1 = ExcelWriterReader.read(sNetzId, 0);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    /**
     * show the ids on the gui
     **/

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        ObservableList<String> myObservableList2;
        myObservableList2 = FXCollections.observableArrayList(list1);
        ids.setItems(myObservableList2);
        new AutoCompleteBox( ids );
    }

    /**
     * communicate with the edit controller
     **/
    public void setParentNetzController(EditingWindow editingWindow) {
        this.editingWindow = editingWindow;
    }

    /**Save up the parks in arrays**/
    public ArrayList<String> saveDataNetz() {
        ArrayList<String> listNetz = new ArrayList<>();
        String id = ids.getSelectionModel().getSelectedItem();
        listNetz.add(id);

        return listNetz;
    }


    /**
     * send the data to excel
     **/
    public void insertToExcel() {
        String simID = EditingWindow.rootId;
        ArrayList<Netzanschluss> arrayList = new ArrayList<>();
        arrayList.add(new Netzanschluss(ids.getSelectionModel().getSelectedItem(),
               simID));
        try {
            ExcelWriterReader.writeNetz(arrayList);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Functions to insert the data to the database
     **/
    public void insertToNetzBase(ActionEvent actionEvent) {
        try {
            ArrayList<String> listNetz;
            listNetz = saveDataNetz();

            String simID = EditingWindow.rootId;

                String sql = "INSERT INTO NetzAnschluss values(?,?);";
                PreparedStatement ps = c.prepareStatement(sql);
                ps.setString(1, listNetz.get(0));
                ps.setString(2, String.valueOf(simID));
                ps.execute();
            } catch (SQLException e) {
                e.printStackTrace();
            }
            Node node = (Node) actionEvent.getSource();
            Stage stage = (Stage) node.getScene().getWindow();
            stage.close();

    }

    public void setField( String selection ) {
    }
}