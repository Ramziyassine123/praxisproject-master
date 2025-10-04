package com.fhac.estation.database;

import com.fhac.estation.pojo.*;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;

public class FetchData {

    static Connection con = DataBaseSingleton.getInstance();

    public static ArrayList<Ladesaule> fetchBackLade (){
        ArrayList<Ladesaule> array = new ArrayList<>();

        String sql = "SELECT ID, ModellName, Hersteller, AnzahlLadepunktEVSE, simId, parkId, netzId FROM LadeSaule";
        try{
            Statement statement = con.createStatement();
            ResultSet queryResult = statement.executeQuery(sql);

            while(queryResult.next()){
                Ladesaule lade = new Ladesaule(queryResult.getString("ID"), queryResult.getString("ModellName"), queryResult.getString("Hersteller"), queryResult.getInt("AnzahlLadepunktEVSE"), queryResult.getString("simId"), queryResult.getString("parkId"), queryResult.getString("netzId"));
                array.add(lade);
                }

            }catch (Exception e){
            e.printStackTrace();
            e.getCause();
        }
        return array;
        }

    public static ArrayList<Evse> fetchBackEvse(){
        ArrayList<Evse> array = new ArrayList<>();

        String sql = "SELECT id, MengePhasen, StromStärke,SteckerArt, MaximaleLadeleistung,StromTyp, LadeId FROM Evse";
        try{
            Statement statement = con.createStatement();
            ResultSet queryResult = statement.executeQuery(sql);

            while(queryResult.next()){
                Evse e = new Evse(queryResult.getString("id"), queryResult.getInt("MengePhasen"), queryResult.getFloat("StromStärke"), queryResult.getString("SteckerArt"),
                        queryResult.getString("LadeId"), queryResult.getString("StromTyp"),queryResult.getFloat("MaximaleLadeleistung"), queryResult.getString("name"));
                array.add(e);
            }

        }catch (Exception e){
            e.printStackTrace();
            e.getCause();
        }
        return array;
    }

    public static ArrayList<Netzanschluss> fetchBackNetz(){
        ArrayList<Netzanschluss> array = new ArrayList<>();
        String sql = "SELECT ID, SimID FROM NetzAnschluss";
        try{
            Statement statement = con.createStatement();
            ResultSet queryResult = statement.executeQuery(sql);

            while(queryResult.next()){
                Netzanschluss netz = new Netzanschluss(queryResult.getString("ID"), queryResult.getString("SimId"));
                array.add(netz);
            }

        }catch (Exception e){
            e.printStackTrace();
            e.getCause();
        }
        return array;
    }

    public static ArrayList<ParkPlatz> fetchBackPark(){
        ArrayList<ParkPlatz> array = new ArrayList<>();
        String sql = "SELECT ID, Name, AnzahlPW, kartentyp, elektrifizierungsrate, faktor," +
                " anfangsmonat, ende, beschreibung, simId FROM Parkplatz";
        try{
            Statement statement = con.createStatement();
            try (ResultSet queryResult = statement.executeQuery(sql)) {

                while (queryResult.next()) {
                    ParkPlatz park = new ParkPlatz(queryResult.getString("ID"),
                            queryResult.getString("Name"),
                            queryResult.getInt("AnzahlPW"),queryResult.getString("kartentyp"),
                            queryResult.getFloat("elektrifizierungsrate"),
                            queryResult.getFloat("faktor"), queryResult.getString("anfangsmonat"),
                            queryResult.getString("ende"), queryResult.getString("beschreibung"),
                            queryResult.getString("simID"));
                    array.add(park);
                }
            }

        }catch (Exception e){
            e.printStackTrace();
            e.getCause();
        }
        return array;
    }

    public static ArrayList<User> fetchBackUser(){
        ArrayList<User> array = new ArrayList<>();
        String sql = "SELECT ID, Name, Password, Email FROM User ";
        try{
            Statement statement = con.createStatement();
            ResultSet queryResult = statement.executeQuery(sql);

            while(queryResult.next()){
                User user = new User(queryResult.getInt("ID"),queryResult.getString("Name"),queryResult.getString("Password"),
                        queryResult.getString("Email"));
                array.add(user);
            }

        }catch (Exception e){
            e.printStackTrace();
            e.getCause();
        }
        return array;
    }

    public static ArrayList<Simulation> fetchBackSim(){
        ArrayList<Simulation> array = new ArrayList<>();
        String sql = "SELECT * FROM Simulations";
        try{
            Statement statement = con.createStatement();
            ResultSet queryResult = statement.executeQuery(sql);

            while(queryResult.next()){
                Simulation sim = new Simulation(queryResult.getString("ID"),queryResult.getString("Name"),queryResult.getInt("UserId"),queryResult.getInt("duration"), queryResult.getInt("numberEp"));
                array.add(sim);
            }

        }catch (Exception e){
            e.printStackTrace();
            e.getCause();
        }
        return array;
    }

    public static ArrayList<Eps> fetchBackEp()  {
        ArrayList<Eps> array = new ArrayList<>();

        String sql = "SELECT token, name, simId FROM Eps";
        try{
            Statement statement = con.createStatement();
            ResultSet queryResult = statement.executeQuery(sql);

            while(queryResult.next()){
                Eps e = new Eps(queryResult.getString("token"),queryResult.getString("name"),queryResult.getString("simId"));
                array.add(e);
            }

        }catch (Exception e){
            e.printStackTrace();
            e.getCause();
        }
        return array;
    }

    public static ArrayList<Dso> fetchBackDso(){
        ArrayList<Dso> array = new ArrayList<>();
        String sql = "SELECT id, name, uri, token, simId, capacityGroup FROM Dso";
        try{
            Statement statement = con.createStatement();
            ResultSet queryResult = statement.executeQuery(sql);

            while(queryResult.next()){
                Dso d = new Dso(queryResult.getString("id"),queryResult.getString("name"),queryResult.getString("uri"), queryResult.getString("token"),queryResult.getString("simId"), queryResult.getString("capacityGroup"));
                array.add(d);
            }

        }catch (Exception e){
            e.printStackTrace();
            e.getCause();
        }
        return array;
    }

    public static ArrayList<PW> fetchBackPW() {
        ArrayList<PW> array = new ArrayList<>();
        String sql = "SELECT idPW, name, parkId, token FROM PW";
        try{
            Statement statement = con.createStatement();
            ResultSet queryResult = statement.executeQuery(sql);

            while(queryResult.next()){
                PW p = new PW(queryResult.getString("idPW"),queryResult.getString("name"), queryResult.getString("parkId"), queryResult.getString("token"));
                array.add(p);
            }

        }catch (Exception e){
            e.printStackTrace();
            e.getCause();
        }
        return array;
    }
}
