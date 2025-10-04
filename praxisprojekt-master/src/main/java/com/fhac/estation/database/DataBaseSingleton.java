package com.fhac.estation.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Singleton Class to create the connection instance
 * **/
public class DataBaseSingleton {

    private static Connection connection = null;

    public static void createConnection() {
        try {
            String url = "jdbc:sqlite:C:/Users/ramzi/OneDrive/Desktop/SQLite/mydatabse.db";
            connection = DriverManager.getConnection(url);
            System.out.println("connected");
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public static Connection getInstance(){
            try {
                if (connection == null || connection.isClosed()) {
                    createConnection();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
            return connection;
    }
}
