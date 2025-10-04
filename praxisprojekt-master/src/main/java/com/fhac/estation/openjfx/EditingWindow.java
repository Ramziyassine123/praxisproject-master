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

import java.io.IOException;
import java.net.URL;
import java.util.*;

/**
 *  Class to edit delete and manage the treeview and Simulations components (parks, nets and ladesaüle)
 * **/
public class EditingWindow implements Initializable {
    /** FXML components**/
    @FXML
    ListView<String> listDso;
    @FXML
    TreeView<String> treeView;
    @FXML
    Label alerteRouge;
    @FXML
    Button addItems, addDso, buttonDelete, buttonDelete2, newWindowButton, fetch, dsoButton, back;
    @FXML
    TextField numberItems, numberDso;
    @FXML
    ChoiceBox<String> models;
    @FXML
    RadioButton parkChoice, netzChoice, ladeChoice;
    @FXML
    ToggleGroup toggleGroup;

    /** Toast error animation components **/
    String toastMsg1          = "Please select an item in the View";
    String toastMsg3          = "Ladesäule cant be added here";
    String toastMsg4          = "The root cannot be deleted";
    String toastMsg5          = "You can only add a netz";
    String toastMsg6          = "You can only add a park";
    String toastMsg7          = "You can only add a Lade";
    String toastMsg8          = "Please select a type";
    String toastMsg9          = "the List is empty";
    int toastMsgTime          = 3000; //2 seconds
    int fadeInTime            = 250; //0.25 seconds
    int fadeOutTime           = 250; //0.25 seconds

    static String selection;
    /**Root Variables**/
    public static String rootId      = String.valueOf(UUID.randomUUID());
    static TreeItem<String> treeRoot = new TreeItem<>("Root");

    /**Maps Variables**/
    static TreeMap<String, Object> rootMap = new TreeMap<>();
    static TreeMap<String, Object> map1 = new TreeMap<>();

    /** Path Variables**/
    static String sNetz = "C:\\Users\\ramzi\\OneDrive\\Dokumente\\praxisData\\fuer_Yassine\\fuer_Yassine\\Weiteres\\NetzModels.xlsx";
    static String sPark = "C:\\Users\\ramzi\\OneDrive\\Dokumente\\praxisData\\fuer_Yassine\\fuer_Yassine\\Weiteres\\ParkModels1.xlsx";
    static String sLade = "C:\\Users\\ramzi\\OneDrive\\Dokumente\\praxisData\\fuer_Yassine\\fuer_Yassine\\Weiteres\\LadeModels.xlsx";

    static boolean isAlready;
    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        treeView.setRoot(treeRoot);
        rootMap.put(treeRoot.getValue(), map1);
    }

    /**Functions that fetches the ids of the data from the Excel file**/
    public void fetch(String path){
        List<String> list1 = null;
        try {
            list1 = ExcelWriterReader.read(path, 1);

        } catch (IOException e) {
            e.printStackTrace();
        }
        ObservableList<String> myObservableList;
        myObservableList = FXCollections.observableArrayList(list1);
        models.setItems(myObservableList);
        models.getSelectionModel().selectFirst();
    }

    /**Functions that generates the ids to the choicebox**/
    public void generateIds(){
        if (getChoice().equals("Parkplatz")){
            fetch(sPark);
        }else if (getChoice().equals("NetzAnschluss")){
            fetch(sNetz);
        }else if (getChoice().equals("LadeSäule")){
            fetch(sLade);
        } else{
            Toast.errorMessage(App.stageTemp, toastMsg8, toastMsgTime, fadeInTime, fadeOutTime);
        }
    }

    /**Function that returns the selected tree item on the treelist view **/
    public TreeItem<String> getSelectedItem() {
        TreeItem<String> selectedItem;
        selectedItem = treeView.getSelectionModel().getSelectedItem();
        return selectedItem == null ? null : selectedItem;
    }

    /**Return radiobutton choice**/
    public String getChoice(){
    String s = " ";
    String toggle= String.valueOf(toggleGroup.getSelectedToggle());
        if (toggle.contains("Parkplatz")){
             s = "Parkplatz";
        }else if (toggle.contains("NetzAnschluss")){
            s = "NetzAnschluss";
        }else if (toggle.contains("LadeSäule")){
            s = "LadeSäule";
        }
    return s;
}

    /**Function creates the nodes**/
    public void createChildren(String input) {
        TreeItem<String> leaf = new TreeItem<>(input);
        if(getSelectedItem().getValue().contains("Root")) {
            if (leaf.getValue().contains("LadeSäule")){
                Toast.errorMessage(App.stageTemp, toastMsg3, toastMsgTime, fadeInTime, fadeOutTime);
            } else {
                getSelectedItem().getChildren().add(leaf);
            }
        } else if(getSelectedItem().getValue().contains("Parkplatz")){
            if (getSelectedItem().getParent().getValue().contains("Root")){
                if(leaf.getValue().contains("Parkplatz")){
                    Toast.errorMessage(App.stageTemp, toastMsg5, toastMsgTime, fadeInTime, fadeOutTime);
                } else if(leaf.getValue().contains("NetzAnschluss")){
                    getSelectedItem().getChildren().add(leaf);
                } else if (leaf.getValue().contains("LadeSäule")){
                    Toast.errorMessage(App.stageTemp, toastMsg3, toastMsgTime, fadeInTime, fadeOutTime);
                }
            } else {
                if (leaf.getValue().contains("LadeSäule")){
                    getSelectedItem().getChildren().add(leaf);
                } else {
                    Toast.errorMessage(App.stageTemp, toastMsg7, toastMsgTime, fadeInTime, fadeOutTime);
                }
            }
        } else if (getSelectedItem().getValue().contains("NetzAnschluss")){
            if (getSelectedItem().getParent().getValue().contains("Root")){
                if(leaf.getValue().contains("NetzAnschluss")){
                    Toast.errorMessage(App.stageTemp, toastMsg6, toastMsgTime, fadeInTime, fadeOutTime);
                } else if(leaf.getValue().contains("Parkplatz")){
                    getSelectedItem().getChildren().add(leaf);
                } else if (leaf.getValue().contains("LadeSäule")){
                    Toast.errorMessage(App.stageTemp, toastMsg3, toastMsgTime, fadeInTime, fadeOutTime);
                }
            } else {
                if (leaf.getValue().contains("LadeSäule")){
                    getSelectedItem().getChildren().add(leaf);
                } else {
                    Toast.errorMessage(App.stageTemp, toastMsg7, toastMsgTime, fadeInTime, fadeOutTime);
                }
            }
        } else {
            Toast.errorMessage(App.stageTemp, toastMsg8, toastMsgTime, fadeInTime, fadeOutTime);
        }

    }

    /**Function adds the nodes to the tree**/
    public void addTreeChildren(){
        if (getSelectedItem() != null) {
            if (!numberItems.getText().equals("")) {
                for (int i = 0; i < Integer.parseInt(numberItems.getText()); i++) {
                    if (models.getSelectionModel().getSelectedItem() == null){
                        String uuid = UUID.randomUUID().toString().replace("-", "");
                        createChildren(getChoice()+" "+uuid);
                    } else {
                        createChildren(getChoice()+" "+models.getSelectionModel().getSelectedItem());
                    }
                }
                selection = models.getSelectionModel().getSelectedItem();
                models.getItems().clear();

            } else {
                if (models.getSelectionModel().getSelectedItem() == null){
                    String uuid = UUID.randomUUID().toString().replace("-", "");
                    createChildren(getChoice()+" "+uuid);
                } else {
                    createChildren(getChoice()+" "+models.getSelectionModel().getSelectedItem());
                    selection = models.getSelectionModel().getSelectedItem();
                    models.getItems().clear();
                }
            }
        } else{
            Toast.errorMessage(App.stageTemp, toastMsg1, toastMsgTime, fadeInTime, fadeOutTime);
        }
    }


    /**function that deletes tree items**/
    public void delete() {
        if (getSelectedItem() == null) {
            Toast.errorMessage(App.stageTemp, toastMsg1, toastMsgTime, fadeInTime, fadeOutTime);
        } else if (getSelectedItem().getValue().contains("Root")) {
            Toast.errorMessage(App.stageTemp, toastMsg4, toastMsgTime, fadeInTime, fadeOutTime);
        } else if (getSelectedItem().toString().contains("NetzAnschluss")) {
            getSelectedItem().getParent().getChildren().remove(getSelectedItem());
        } else if (getSelectedItem().toString().contains("Parkplatz")) {
            getSelectedItem().getParent().getChildren().remove(getSelectedItem());
        } else if (getSelectedItem().toString().contains("LadeSäule")) {
            getSelectedItem().getParent().getChildren().remove(getSelectedItem());
        }
    }

    public boolean compareIfAlready(){

        return isAlready;
    }

    /**Send ids to the corresponding controller**/
    public String sendId(){
        return treeView.getSelectionModel().getSelectedItem().getValue().substring(10);
    }

    public ArrayList<String> sendIdParents(){
        ArrayList<String> arrayId = new ArrayList<>();
        if (treeView.getSelectionModel().getSelectedItem().getParent().getValue().contains("Parkplatz")){
            arrayId.add("park");
            arrayId.add( treeView.getSelectionModel().getSelectedItem().getParent().getValue().substring(10));
            arrayId.add( treeView.getSelectionModel().getSelectedItem().getParent().getParent().getValue().substring(14));

        } else {
            arrayId.add("netz");
            arrayId.add( treeView.getSelectionModel().getSelectedItem().getParent().getValue().substring(14));
            arrayId.add( treeView.getSelectionModel().getSelectedItem().getParent().getParent().getValue().substring(10));
        }
        return arrayId;
    }



    /**function that opens the specific window to the button clicked**/
    public void openWindows() {
        if (getSelectedItem() != null) {
            if (getSelectedItem().getValue().contains("Parkplatz")) {
                if (!compareIfAlready()){
                    newWindowButton.setOnMouseClicked(e -> {
                        try {
                            FXMLLoader loader = new FXMLLoader(getClass().getResource("Window Park.fxml"));
                            Parent root = loader.load();
                            WindowPark parkPage = loader.getController();
                            parkPage.setField(sendId());
                            parkPage.setField2(selection);
                            parkPage.setParentParkController(this);
                            Stage stage = new Stage();
                            stage.setTitle("Window Park");
                            stage.setScene(new Scene(root));
                            stage.show();
                            stage.setResizable(false);
                        } catch (IOException ex) {
                            ex.printStackTrace();
                        }
                    });
                } else {
                    System.out.println("no way");
                }
            } else if (getSelectedItem().getValue().contains("NetzAnschluss")) {
                newWindowButton.setOnMouseClicked(e -> {
                    try {
                        FXMLLoader loader = new FXMLLoader(getClass().getResource("Window Netz.fxml"));
                        Parent root = loader.load();
                        WindowNetz netPage = loader.getController();
                        netPage.setParentNetzController(this);
                        netPage.setField(selection);
                        Stage stage = new Stage();
                        stage.setTitle("Window Netz");
                        stage.setScene(new Scene(root));
                        stage.show();
                        stage.setResizable(false);
                    } catch (IOException ex) {
                        ex.printStackTrace();
                    }
                });
            } else if (getSelectedItem().getValue().contains("LadeSäule")) {
                newWindowButton.setOnMouseClicked(e -> {
                    try {
                        FXMLLoader loader = new FXMLLoader(getClass().getResource("Window Lade.fxml"));
                        Parent root = loader.load();
                        WindowLade ladePage = loader.getController();
                        ladePage.setField(sendId());
                        ladePage.setIdParents(sendIdParents());
                        ladePage.setField2(selection);
                        ladePage.setParentLadeController(this);
                        Stage stage = new Stage();
                        stage.setTitle("Window Lade");
                        stage.setScene(new Scene(root));
                        stage.show();
                        stage.setResizable(false);
                    } catch (IOException ex) {
                        ex.printStackTrace();
                    }
                });
            }
        }
    }

    /**function that adds DSOs to the list view**/
    public void addDso() {
        String id;
        if (!Objects.equals(numberDso.getText(), "")) {
            for (int i = 0; i < Integer.parseInt(numberDso.getText()); i++) {
                id = String.valueOf(UUID.randomUUID());
                listDso.getItems().add("Dso " +id);
            }
        } else {
            id = String.valueOf(UUID.randomUUID());
            listDso.getItems().add("Dso " +id);
        }
    }

    /**function that deletes list items**/
    public void deleteDso() {
        if (!listDso.getItems().isEmpty()) {
            if (listDso.getSelectionModel().getSelectedItem() != null) {
                int selectedID = listDso.getSelectionModel().getSelectedIndex();
                listDso.getItems().remove(selectedID);
            } else {
                Toast.errorMessage(App.stageTemp, toastMsg1, toastMsgTime, fadeInTime, fadeOutTime);
            }
        }else{
            Toast.errorMessage(App.stageTemp, toastMsg9, toastMsgTime, fadeInTime, fadeOutTime);
        }
        }

    /**function to send the id to the Dso controller**/
    public String sendIdDso(){
        return listDso.getSelectionModel().getSelectedItem().substring(4);
    }

    /**function that opens the DSO window**/
    public void openDsoWindow(){
        if(listDso.getItems() == null){
            Toast.errorMessage(App.stageTemp, toastMsg9, toastMsgTime, fadeInTime, fadeOutTime);
        } else if (listDso.getSelectionModel().getSelectedItem() != null){
            dsoButton.setOnMouseClicked(e -> {
                try {
                    FXMLLoader loader = new FXMLLoader(getClass().getResource("Window Dso.fxml"));
                    Parent root = loader.load();
                    WindowDso dsoPage = loader.getController();
                    dsoPage.setFieldId(sendIdDso());
                    dsoPage.setParentMarktController(this);
                    Stage stage = new Stage();
                    stage.setTitle("Window Dso");
                    stage.setScene(new Scene(root));
                    stage.show();
                    stage.setResizable(false);
                } catch (IOException ex) {
                    ex.printStackTrace();
                }
            });
        }else{
            Toast.errorMessage(App.stageTemp, toastMsg1, toastMsgTime, fadeInTime, fadeOutTime);
        }

    }

    /**Functions to switch scenes**/

    @FXML
    public void switchToSimulation(ActionEvent actionEvent) throws IOException {
        Scene scene = new Scene(loadFXML("Simulation"));
        Node node = (Node) actionEvent.getSource();
        Stage stage = (Stage) node.getScene().getWindow();
        stage.setScene(scene);
        stage.setResizable(false);
    }

    @FXML
    public void switchToNext(ActionEvent actionEvent) throws IOException {
        System.out.println(rootMap);
        Scene scene = new Scene(loadFXML("Json Exporter"));
        Node node = (Node) actionEvent.getSource();
        Stage stage = (Stage) node.getScene().getWindow();
        stage.setScene(scene);
        stage.setResizable(false);
    }
    private static Parent loadFXML(String fxml) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource(fxml + ".fxml"));
        return fxmlLoader.load();
    }
}
