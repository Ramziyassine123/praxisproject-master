package com.fhac.estation.utilities;

import com.fhac.estation.database.DataBaseSingleton;
import com.fhac.estation.database.FetchData;
import com.fhac.estation.pojo.Ladesaule;
import com.fhac.estation.pojo.ParkPlatz;
import com.fhac.estation.pojo.Simulation;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;

import java.io.FileWriter;
import java.io.IOException;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;

public class JsonConfig {

    public static void writeFiles(String name, JSONObject jsonObject) throws IOException {
        Gson gson = new GsonBuilder().setPrettyPrinting().create();
        JsonElement je = JsonParser.parseString(jsonObject.toString());
        String prettyJsonString = gson.toJson(je);
        FileWriter file = new FileWriter("C:\\Users\\ramzi\\OneDrive\\Dokumente\\praxisData\\fuer_Yassine\\fuer_Yassine\\"+name+".json");
        file.write(prettyJsonString);
        file.close();

        System.out.println("done");
    }

    public static JSONArray configHelpFunction1(){
        Connection con = DataBaseSingleton.getInstance();
        ArrayList<ParkPlatz> list2 = FetchData.fetchBackPark();
        JSONArray array = new JSONArray();
        for (ParkPlatz park : list2) {
            String sql = "SELECT name FROM PW where parkId ='"+park.getId()+"'";
        try{
            Statement statement = con.createStatement();
            try (ResultSet queryResult = statement.executeQuery(sql)) {
                while (queryResult.next()) {
                    JSONObject objRates = new JSONObject();
                    objRates.put("rate_from_which_parking_spot", queryResult.getString("name"));
                    float er = park.getElektrifizierungsrate() * park.getFaktor();
                    objRates.put("electrification_ratio", er);
                    array.add(objRates);
                }
            }
        }catch (Exception e){
            e.printStackTrace();
            e.getCause();
        }
        }
        return array;
    }

    public static JSONArray configHelpFunction2(){
        ArrayList<ParkPlatz> list = FetchData.fetchBackPark();
        JSONArray array = new JSONArray();
        for (ParkPlatz park : list) {
            JSONObject objLocation = new JSONObject();
            objLocation.put("id", park.getId());
            objLocation.put("rates", configHelpFunction1());
            array.add(objLocation);
        }
        return array;
    }

    /**Config Preprocessor**/
    public static void getConfigPrep() throws IOException {
        Connection con = DataBaseSingleton.getInstance();
        JSONObject jsonObject = new JSONObject();
        ArrayList<Simulation> simList = FetchData.fetchBackSim();
        String s = "";

        for (int i = 0; i < simList.size(); i++) {
            Simulation sim = simList.get(i);
            String sql = "SELECT Name FROM Parkplatz where simId ='" + sim.getId() + "'";
            try {
                Statement statement = con.createStatement();
                try (ResultSet queryResult = statement.executeQuery(sql)) {
                    while (queryResult.next()) {
                        s = queryResult.getString("Name");
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
                e.getCause();
            }
            jsonObject.put("scenario_name", sim.getName());
            jsonObject.put("period_of_the_scenario_in_days", sim.getDuration());
            jsonObject.put("reservation_rate_in_percentage", 100);
            jsonObject.put("db_name", s);
            jsonObject.put("overwrite_db", false);
            jsonObject.put("waitingqueue_limit", 5);
            jsonObject.put("reservation_average_time_before_arrival_in_min", 60);
            jsonObject.put("reservation_min_time_before_arrival_in_min", 3);
            jsonObject.put("locations", configHelpFunction2());

            writeFiles("config_preprocessor"+i+"",jsonObject);
        }

    }

    /**Config Simulator**/
    public static void getConfigSim() throws IOException {
        JSONObject jsonObject = new JSONObject();
        ArrayList<Simulation> simList = FetchData.fetchBackSim();

        for (int i = 0; i < simList.size(); i++) {
            Simulation sim = simList.get(i);
            jsonObject.put("scenario_name", sim.getName());
            jsonObject.put("waitingqueue_limit", 5);
            jsonObject.put("cs_server_listening", "127.0.0.1");
            jsonObject.put("cs_server_port", 65431);
            jsonObject.put("smartcharginghub_host", "smartcharginghub");
            jsonObject.put("smartcharginghub_port", 9000);

            writeFiles("config_simulator "+i+"", jsonObject);
        }
    }

    public static JSONArray mobsimHelpFunction(){
        Connection con = DataBaseSingleton.getInstance();
        ArrayList<Ladesaule> list2 = FetchData.fetchBackLade();
        JSONArray array = new JSONArray();
        for (Ladesaule lade : list2) {
            String sql = "SELECT ID FROM LadeSaule where parkId ='"+lade.getParkId()+"'";
            try{
                Statement statement = con.createStatement();
                try (ResultSet queryResult = statement.executeQuery(sql)) {
                    while (queryResult.next()) {
                        JSONObject objChargingStations = new JSONObject();
                        objChargingStations.put("cs_id", queryResult.getString("ID"));
                        array.add(objChargingStations);
                    }
                }
            }catch (Exception e){
                e.printStackTrace();
                e.getCause();
            }
        }
        return array;
    }

    public static JSONArray mobsimHelpFunction2(){
        ArrayList<ParkPlatz> list = FetchData.fetchBackPark();
        JSONArray array = new JSONArray();
        for (ParkPlatz park : list) {
            JSONObject objLocation = new JSONObject();
            objLocation.put("spot_id", park.getId());
            objLocation.put("chargingstations", mobsimHelpFunction());
            array.add(objLocation);
        }
        return array;
    }

    /**Mobsim_ParkingSpot**/
    public static void getMobsimParkingSpot() throws IOException {
        JSONObject jsonObject = new JSONObject();
        jsonObject.put("parkingspots", mobsimHelpFunction2());

        writeFiles("mobsim_parkingspot-cs", jsonObject);
    }

}