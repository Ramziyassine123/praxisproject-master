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
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.sql.*;
import java.util.List;
import java.util.ResourceBundle;

public class WindowDso implements Initializable {

    EditingWindow editingWindow;
    Connection c = DataBaseSingleton.getInstance();

    static List<String> list;
    static String sId = "C:\\Users\\ramzi\\OneDrive\\Dokumente\\praxisData\\fuer_Yassine\\fuer_Yassine\\Weiteres\\new_nodes1.xlsx";
    static{
        try {
            list = ExcelWriterReader.read(sId, 0);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    @FXML
    Label idLabel;
    @FXML
    TextField name, uri, token;
    @FXML
    ComboBox<String> marktBox;
    @FXML
    Button fetch, save;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        uri.setText(RandomToken.getAlphaNumericString(43));
        token.setText(RandomToken.getAlphaNumericString(43));
    }
    /**get Dso id from Editing Window Controller**/
    public void setFieldId(String textLabel){
        idLabel.setText(textLabel);
    }

    /**get ids from Excel**/
    public void fetchCapacityGroups(){
        ObservableList<String> myObservableList;
        myObservableList = FXCollections.observableArrayList(list);
        marktBox.setItems(myObservableList);
        marktBox.getSelectionModel().selectFirst();
    }

    /**insert data to database**/
    public void insertToMarktBase(ActionEvent actionEvent) throws SQLException {
        String sql = "INSERT INTO Dso values(?,?,?,?,?,?);";
        PreparedStatement ps = c.prepareStatement(sql);
        ps.setString(1, idLabel.getText());
        ps.setString(2, name.getText());
        ps.setString(3, uri.getText());
        ps.setString(4, token.getText());
        ps.setString(5,  EditingWindow.rootId);
        ps.setString(6, String.valueOf(marktBox.getSelectionModel().getSelectedItem()));
        ps.execute();

        Node node = (Node) actionEvent.getSource();
        Stage stage = (Stage) node.getScene().getWindow();
        stage.close();
    }

    /**communicate with Editing Window Controller**/
    public void setParentMarktController(EditingWindow editingWindow) {
        this.editingWindow = editingWindow;
    }


}
