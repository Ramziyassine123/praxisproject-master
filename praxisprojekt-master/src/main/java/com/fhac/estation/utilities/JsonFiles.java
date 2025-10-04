package com.fhac.estation.utilities;

import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import com.fhac.estation.database.FetchData;
import com.fhac.estation.pojo.*;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;

/**Class to generate Json files**/

public class JsonFiles {

    public static void writeFiles2(String name, JSONObject jsonObject) throws IOException {
        Gson gson = new GsonBuilder().setPrettyPrinting().create();
        JsonElement je = JsonParser.parseString(jsonObject.toString());
        String prettyJsonString = gson.toJson(je);
        FileWriter file = new FileWriter("C:\\Users\\ramzi\\OneDrive\\Dokumente\\praxisData\\" +
                "fuer_Yassine\\fuer_Yassine\\test\\"+name+".json");
        file.write(prettyJsonString);
        file.close();
        System.out.println("done");
    }

    /**ladeSäule**/
    public static JSONArray ladeHelpFunction() {
        ArrayList<Evse> list2 = FetchData.fetchBackEvse();
        JSONArray array = new JSONArray();

        for (Evse value : list2) {
            JSONObject jsonObject3 = new JSONObject();
            Evse evse = value;
            jsonObject3.put("id", evse.getLadeId());
            jsonObject3.put("evse_id", evse.getId());
            jsonObject3.put("connector_type", evse.getSteckerArt());
            jsonObject3.put("power_type", evse.getStromtyp());  // AC oder DC
            jsonObject3.put("max_voltage", evse.getMaximaleLadeleistung());
            jsonObject3.put("voltage", "");
            if (evse.getStromtyp().equals("DC")) {
                jsonObject3.put("kW", "none");
                jsonObject3.put("A", 0);
                jsonObject3.put("NrPhases", "no Phases");
            } else if (evse.getStromtyp().equals("AC")) {
                float kw = evse.getStromStaerke() * evse.getMengePhasen() * 220;
                jsonObject3.put("A", evse.getStromStaerke());
                jsonObject3.put("NrPhases", evse.getMengePhasen());
                jsonObject3.put("kW", kw);
            }
            array.add(jsonObject3);
        }
        return array;
    }

    public static void convertLadeToJson() throws IOException {
        ArrayList<Ladesaule> list = FetchData.fetchBackLade();
        JSONObject jsonObject = new JSONObject();
        JSONObject jsonObject2 = new JSONObject();
        JSONArray jsonArray = new JSONArray();

        for (int c = 0; c < list.size(); c++){
            Ladesaule lade = list.get(c);
            jsonObject.put("vendor", lade.getHersteller());
            jsonObject.put("model", lade.getModellName());
            jsonObject.put("max_net_load_kw", 1000);
            jsonObject.put("variables", jsonObject2);
            jsonObject2.put("MessageTimeout", 30);
            jsonObject2.put("FileTransferProtocols", jsonArray);
            jsonArray.add(0, "HTTP");
            jsonObject.put("connectors", ladeHelpFunction());

            writeFiles2("Ladesaule"+c+"", jsonObject);
        }
    }

    /**DSO = distribution system operator = Verteilnetzbetreiber**/
    public static JSONArray dsoHelpFunction() throws IOException {
        String sNetzId = "C:\\Users\\ramzi\\OneDrive\\Dokumente\\praxisData\\fuer_Yassine\\fuer_Yassine\\Weiteres\\new_nodes1.xlsx";
        List<String> list = ExcelWriterReader.read(sNetzId, 0);
        JSONArray array = new JSONArray();
        for (String s : list) {
            array.add(s);
        }
        return array;
    }

    public static void convertDsoToJson() throws IOException {
        ArrayList<Dso> listDso = FetchData.fetchBackDso();
       for (int i = 0; i < listDso.size(); i++) {
            JSONObject jsonObject = new JSONObject();
            JSONObject jsonObject2 = new JSONObject();
            Dso dso = listDso.get(i);
            jsonObject.put(""+dso.getToken()+":", jsonObject2);
            jsonObject2.put("endpoint_uri", "http://dso"+i+1+":5000/oscp/cp/2.0/");
            jsonObject2.put("version", "2.0");
            jsonObject2.put("group_ids", dsoHelpFunction());

            writeFiles2("TESCI_scenario_Dso"+i+1+"", jsonObject);
        }
    }

    /**EP**/
    public static void convertEpToJson() throws IOException {
        ArrayList<Eps> list2 = FetchData.fetchBackEp();
        for (int i = 0; i < list2.size() ; i++ ){
            Eps ep = list2.get(i);
            JSONObject jsonObject = new JSONObject();
            jsonObject.put("id", i+1);
            jsonObject.put("name", ep.getName());
            jsonObject.put("endpoint_uri", "http://ep"+i+":9000/oscp/ep/2.0/");
            jsonObject.put("token", ep.getToken());

            writeFiles2("ep "+i+1+"", jsonObject);
        }
    }

    /**OCPI**/
    public static void convertOcpiToJson() throws IOException {
        JSONObject jsonObject = new JSONObject();
        JSONObject jsonObject2 = new JSONObject();
        JSONArray jsonArray = new JSONArray();
        jsonObject.put("MOBILITAET", jsonObject2);
        jsonObject2.put("client_url", "");
        jsonObject2.put("client_token", "");
        jsonObject2.put("FileTransferProtocols", jsonArray);

        Gson gson = new GsonBuilder().setPrettyPrinting().create();
        JsonElement je = JsonParser.parseString(jsonObject.toString());
        String prettyJsonString = gson.toJson(je);
        FileWriter file = new FileWriter("C:\\Users\\ramzi\\OneDrive\\Dokumente\\praxisData\\fuer_Yassine\\fuer_Yassine\\fuer_YassineTESCI_scenario_"+SpeicherData.fetchSimulName()+"\\ocpi_creds.json");
        file.append(prettyJsonString);
        file.close();
    }

    /**Parking**/
    public static void convertParkingToJson() throws IOException {
        JSONObject jsonObject = new JSONObject();
        ArrayList<PW> pwList = FetchData.fetchBackPW();
        for (int i = 0; i < pwList.size(); i++) {
            PW pw = pwList.get(i);
            jsonObject.put("id", pw.getIdPw());
            jsonObject.put("name", pw.getName());
            jsonObject.put("endpoint_uri", 1000);
            jsonObject.put("token", "7HRIM_9oVs_5aQsDNHwTucYtpwH0zZ5x9HTCu3gmS9Y");
            jsonObject.put("party_id", pw.getParkId());
            jsonObject.put("country_code", "DE");

            writeFiles2("parking"+i+"", jsonObject);
        }
    }

/***
 *   SmartCharging
 ****/

    public static JSONArray chargeHelpFunction() {
        JSONArray array = new JSONArray();
        ArrayList<ParkPlatz> parkList = FetchData.fetchBackPark();
        for (ParkPlatz parkPlatz : parkList) {
            JSONObject jsonObject = new JSONObject();
            jsonObject.put("id", parkPlatz.getId());
            jsonObject.put("name", parkPlatz.getName());
            jsonObject.put("country", "DE");
            jsonObject.put("party", "FHA");
            jsonObject.put("address", "Heinrich-Mussmann-Straße 1");
            jsonObject.put("city", "Aachen");
            jsonObject.put("postal_code", "52005");
            jsonObject.put("country_code", "DE");
            jsonObject.put("latitude", 50.93661);
            jsonObject.put("longitude", 6.37512);
            array.add(jsonObject);
        }
        return array;
    }

    public static JSONArray chargeHelpFunction2() {
        JSONArray array = new JSONArray();
        ArrayList<Ladesaule> ladeList = FetchData.fetchBackLade();
        for (Ladesaule ladesaule : ladeList) {
            JSONObject jsonObject = new JSONObject();
            jsonObject.put("name", ladesaule.getModellName());
            jsonObject.put("location_id", ladesaule.getParkId()); // zugeordneter Parkplatz
            jsonObject.put("capacity_group", ladesaule.getNetzId()); // zugeordneter Netzanschlusspunkt
            array.add(jsonObject);
        }
        return array;
    }

    public static JSONArray chargeHelpFunction3(){
        ArrayList<String> dsoIds = new ArrayList<>();
        JSONArray array = new JSONArray();
        ArrayList<Dso> dsoList = FetchData.fetchBackDso();
        for (Dso dso : dsoList) {
            JSONObject jsonObject = new JSONObject();
            dsoIds.add(dso.getId());
            jsonObject.put("id", dso.getId());
            jsonObject.put("name", dso.getName());
            jsonObject.put("uri", "http://dso:9000/oscp/cp/2.0/");
            jsonObject.put("token", dso.getToken());
            jsonObject.put("capacity_groups", dso.getCapacityGroup());
            jsonObject.put("green", true);
            array.add(jsonObject);
        }
        return array;
    }

    public static JSONArray chargeHelpFunction4() {
        ArrayList<String> dsoIds = new ArrayList<>();
        JSONArray array = new JSONArray();
        ArrayList<Eps> epList = FetchData.fetchBackEp();
        for (Eps ep : epList) {
            JSONObject jsonObject = new JSONObject();
            jsonObject.put("name", ep.getName());
            jsonObject.put("uri", "http://ep:9000/oscp/ep/2.0/");
            jsonObject.put("token", ep.getToken());
            jsonObject.put("dsos", dsoIds);
            array.add(jsonObject);
        }
        return array;
    }

    public static JSONArray chargeHelpFunction5() {
        JSONArray array = new JSONArray();
        ArrayList<PW> pwlist = FetchData.fetchBackPW();
        for (int i = 0; i < pwlist.size(); i++) {
            PW pw = pwlist.get(i);
            JSONObject jsonObject = new JSONObject();
            jsonObject.put("name", pw.getName());
            jsonObject.put("uri", "http://parking"+i+":9000/ocpi");
            jsonObject.put("token", pw.getToken());
            jsonObject.put("locations", pw.getParkId()); //Zuordnung welche Parkplätze dem parkingProvider gehören
            array.add(jsonObject);
        }
        return array;
    }

    public static JSONArray chargeHelpFunction6() {
        JSONObject jsonObject = new JSONObject();
        JSONArray array = new JSONArray();
        jsonObject.put("id", "TESTUSERTOKEN");
        jsonObject.put("valid", true);
        jsonObject.put("visual_number", "1234");
        jsonObject.put("language", "DE");
        array.add(jsonObject);
        return array;
    }

    public static void convertChargingToJson() throws IOException {
        JSONObject jsonObjectUpper= new JSONObject();
        jsonObjectUpper.put("locations", chargeHelpFunction());
        jsonObjectUpper.put("charging_stations", chargeHelpFunction2());
        jsonObjectUpper.put("dso", chargeHelpFunction3());
        jsonObjectUpper.put("ep", chargeHelpFunction4());
        jsonObjectUpper.put("pb", chargeHelpFunction5());
        jsonObjectUpper.put("tokens", chargeHelpFunction6());

        writeFiles2("smartcharginghub", jsonObjectUpper);
    }

}