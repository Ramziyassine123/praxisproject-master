package com.fhac.estation.openjfx;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import java.io.IOException;

/**
 * JavaFX App main class
 */
public class App extends Application {

    private static Scene  scene;
    public static Stage stageTemp;

    @Override
    public void start(Stage primaryStage) throws Exception {
        //Choose which Fxml window to start with when running the app
        scene = new Scene(loadFXML("WelcomeWindow"));
        primaryStage.setTitle("Electric Cars Simulator");
        primaryStage.setResizable(false);
        primaryStage.initStyle(StageStyle.DECORATED);
        primaryStage.setScene(scene);
        primaryStage.show();
        stageTemp = primaryStage;
    }

    public static void setRoot(String fxml) throws IOException {
        scene.setRoot(loadFXML(fxml));
    }

    private static Parent loadFXML(String fxml) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource(fxml + ".fxml"));
        return fxmlLoader.load();
    }

    public static void main(String[] args) throws IOException {
        launch(args);
    }

}