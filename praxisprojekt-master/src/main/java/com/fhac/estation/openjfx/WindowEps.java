package com.fhac.estation.openjfx;

import com.fhac.estation.database.DataBaseSingleton;
import com.fhac.estation.utilities.RandomToken;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.net.URL;
import java.sql.*;
import java.util.ResourceBundle;


public class WindowEps implements Initializable {
    @FXML
    TextField epName, epToken;
    @FXML
    Button save;

    Connection c = DataBaseSingleton.getInstance();
    Exporter exporter;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        epToken.setText(getToken());
    }

    /**create a random 43 alphanumeric characters token**/
    public String getToken(){
        return RandomToken.getAlphaNumericString(43);
    }

    public void insertToEpsBase(ActionEvent actionEvent) throws SQLException {
        String simId = EditingWindow.rootId;

        String sql = "INSERT INTO Eps values(?,?,?,?);";
        PreparedStatement ps = c.prepareStatement(sql);
        ps.setString(1, epToken.getText());
        ps.setString(2, epName.getText());
        ps.setString(3, simId);
        ps.setString(4, RandomToken.getAlphaNumericString(43));

        ps.execute();

        Node node = (Node) actionEvent.getSource();
        Stage stage = (Stage) node.getScene().getWindow();
        stage.close();
    }

    public void setParentEpsController(Exporter exporter) {
        this.exporter = exporter;
    }
}
