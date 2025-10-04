package com.fhac.estation.utilities;

import com.fhac.estation.database.DataBaseSingleton;
import com.fhac.estation.openjfx.EditingWindow;

import java.io.File;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

/**Class to save generate and save files/folders**/

public class SpeicherData {

    public static String fetchSimulName() {
        String name = "";

        Connection con = DataBaseSingleton.getInstance();
        String id = "SELECT Name FROM Simulations WHERE ID ='" + EditingWindow.rootId + "'";
        try {
            Statement statement = con.createStatement();
            ResultSet queryResult = statement.executeQuery(id);
            while (queryResult.next()) {
                name = queryResult.getString("Name");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return name;
    }

    public static void makeDir(String path) {
        String dirName = "TESCI_scenario_" + fetchSimulName();
        String dirName2 = "conf";

        File dir = new File(path + "\\" + dirName);

        File dir2 = new File(path + "\\" + dirName2);

        if (!dir.exists()) {
            if (dir.mkdirs()) {
                System.out.println("Ordner Tesci erstellt ");
                if (!dir2.exists()) {
                    if (dir2.mkdirs()) {
                        System.out.println("Ordner conf erstellt ");
                    } else {
                        System.out.println("Ordner conf konnte nicht erstellt werden ");
                    }
                } else {
                    System.out.println("Ordner conf schon erstellt");
                }
            } else {
                System.out.println("Ordner Tesci konnte nicht erstellt werden");
            }
        } else {
            System.out.println("Ordner Tesci ist schon erstellt");
        }
    }
}