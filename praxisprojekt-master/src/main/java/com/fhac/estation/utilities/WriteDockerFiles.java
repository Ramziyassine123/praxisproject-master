package com.fhac.estation.utilities;

import com.fhac.estation.database.FetchData;
import com.fhac.estation.pojo.Dso;
import com.fhac.estation.pojo.Eps;
import com.fhac.estation.pojo.Ladesaule;
import com.fhac.estation.pojo.ParkPlatz;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

/**Class to generate Docker files**/

public class WriteDockerFiles {
    static String path = "C:\\Users\\ramzi\\OneDrive\\Dokumente\\praxisData\\fuer_Yassine\\fuer_Yassine\\test";
    static String fileName = "docker-compose.yml";
    static File file = new File(path+"\\"+fileName);
    static FileWriter myWriter;


    public static void writeDockerCompose(){
           if(createFile()) {
               writeDb();
               writeSmartChargingHub();
               writeCharginStation();
               writeMobSim();
               writeEp();
               writeDso();
               writeParking();
               System.out.println("done");
           } else{
               System.out.println("error");
           }
    }

    public static boolean createFile(){
        boolean result;
        try {

            if(!file.exists()){
                System.out.println("File created");
                myWriter = new FileWriter(path+"\\"+fileName);
                myWriter.write("version: \"3\"\n" + "services:\n");
                System.out.println("Successfully wrote to the file.");
                result = true;
            } else {
                System.out.println("File already exists.");
                result = false;
            }
        } catch (IOException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
            result = false;
        }
        return result;
    }

    public static void writeDb(){
        try {
                myWriter.append("  db:\n" +
                        "    container_name: sch-db\n" +
                        "    image: postgres:12-alpine\n" +
                        "    restart: always\n" +
                        "    environment:\n" +
                        "      - POSTGRES_USER=smala\n" +
                        "      - POSTGRES_PASSWORD=smala\n" +
                        "      - POSTGRES_DB=smala\n" +
                        "    #volumes:\n" +
                        "      - ./data/sch-pg:/var/lib/postgresql/data\n\n");
                System.out.println("Successfully wrote to the file.");
            } catch (IOException exception) {
            exception.printStackTrace();
        }
    }

    public static void writeSmartChargingHub(){
        try {
            myWriter.append("  smartcharginghub:\n" +
                    "    build: .\n" +
                    "    image: registry.git.fh-aachen.de/smarte_ladesaeulen/smartcharginghub:latest\n" +
                    "    container_name: SmartChargingHub\n" +
                    "    ports:\n" +
                    "      - \"9000:9000\" # http\n" +
                    "      - \"9001:9001\" # ocpp/ws\n" +
                    "    volumes:\n" +
                    "      # folders must exist with non root access pre start\n" +
                    "      - ./data:/data\n" +
                    "      - ./images:/static/images\n" +
                    "    environment:\n" +
                    "      FLASK_ENV: \"production\"\n" +
                    "      OCPP_PORT: 9001\n" +
                    "      HOST_URL: \"http://localhost:9000\"\n" +
                    "      DATABASE_URL: 'postgresql+psycopg2://smala:smala@db/smala'\n" +
                    "      LOG_LEVEL: \"INFO\"\n" +
                    "    depends_on:\n" +
                    "      - db\n\n\n");
            System.out.println("Successfully wrote to the file.");
        } catch (IOException exception) {
            exception.printStackTrace();
        }
    }

    public static void writeCharginStation(){
        ArrayList<Ladesaule> list = FetchData.fetchBackLade();
        try {
            for (Ladesaule lade : list) {
                myWriter.append("  chargingstation" + lade.getiD() + ":\n" +
                        "    image: registry.git.fh-aachen.de/nowum-energy/smarte-ladesaeulen/chargingstation_simulator:latest\n" +
                        "    #image: cs-image:latest\n" +
                        "    container_name: chargingstation" + lade.getModellName() + "              \n" +
                        "    volumes:\n" +
                        "      - ./conf/ladesaule" + lade.getiD() + ".json:/ladesaeule.json    \n" +
                        "    environment:\n" +
                        "      CP_VENDOR: \"" + lade.getHersteller() + "\"             \n" +
                        "      CP_MODEL: " + lade.getiD() + "           \n" +
                        "      CP_NAME: " + lade.getModellName() + "                   \n" +
                        "      LMS_HOST: smartcharginghub          \n" +
                        "      LMS_PORT: 9001                         \n" +
                        "      FAKETIME: \"$FAKETIME\"                  \n" +
                        "      LOG_LEVEL: \"INFO\"                      \n" +
                        "    depends_on:\n" +
                        "      - smartcharginghub    \n\n");
            }
            System.out.println("Successfully wrote to the file.");
        } catch (IOException exception) {
            exception.printStackTrace();
        }}

    public static void writeMobSim(){
        try {
            myWriter.append("  mobsim:        \n" +
                    "    build:\n" +
                    "      context: ./\n" +
                    "      dockerfile: simulator.Dockerfile\n" +
                    "    image: registry.git.fh-aachen.de/nowum-energy/smarte-ladesaeulen/mobilitysimulator/simulator:latest\n" +
                    "    container_name: mobsim\n" +
                    "    volumes:\n" +
                    "      # folders must exist with non root access pre start\n" +
                    "      - ./scenarios:/app/scenarios\n" +
                    "      - ./conf/ocpi_creds.json:/app/conf/ocpi_creds.json\n" +
                    "    environment:\n" +
                    "      HUB_HOST: smartcharginghub     \n" +
                    "      HUB_PORT: 9000     \n" +
                    "      OCPI_HOST: mobsim    \n" +
                    "      OCPI_PORT: 5000     \n" +
                    "      FAKETIME: \"$FAKETIME\"     \n" +
                    "      #LOG_LEVEL: \"INFO\"   \n" +
                    "    ports:\n" +
                    "      - \"5000:5000\"\n" +
                    "    depends_on:\n" +
                    "      - smartcharginghub\n\n\n");
            System.out.println("Successfully wrote to the file.");
        } catch (IOException exception) {
            exception.printStackTrace();
        }
    }

    public static void writeEp(){
        ArrayList<Eps> list2 = FetchData.fetchBackEp();
        try {
            myWriter.append("  ep:\n");
            for (Eps ep : list2) {
                myWriter.append("    image: registry.git.fh-aachen.de/nowum-energy/smarte-ladesaeulen/ep-backend:latest \n" +
                        "    container_name: mobsim-ep" + ep.getName() + "      \n" +
                        "    ports:\n" +
                        "      - \"9003:9000\" \n" +
                        "    volumes:\n" +
                        "      - ./conf/ep" + ep.getName() + ".json:/app/ep.json            \n" +
                        "    environment:                         \n" +
                        "      HOST_URL: \"http://ep:9000\"    \n" +
                        "      LOG_LEVEL: \"INFO\"       \n" +
                        "      FAKETIME: \"$FAKETIME\"   \n\n");
            }
            System.out.println("Successfully wrote to the file.");
        } catch (IOException exception) {
            exception.printStackTrace();
        }
    }

    public static void writeDso() {
        ArrayList<Dso> list2 = FetchData.fetchBackDso();
        try {
            myWriter.append("  dso:\n");
            for (Dso dso : list2) {
                myWriter.append("    image: registry.git.fh-aachen.de/nowum-energy/smarte-ladesaeulen/dso-backend:latest       \n" +
                        "    container_name: mobsim-dso"+dso.getId()+"    \n" +
                        "    ports:\n" +
                        "      - \"9005:9000\" # http\n" +
                        "    volumes:\n" +
                        "      - ./conf/dso"+dso.getId()+".json:/app/dso.json      \n" +
                        "    environment:\n" +
                        "      HOST_URL: \"http://dso"+dso.getId()+":9000\"    \n" +
                        "      FORECAST_DAYS: 7          \n" +
                        "      #LOG_LEVEL: \"DEBUG\"       \n" +
                        "      FAKETIME: \"$FAKETIME\"       \n\n");
            }
            System.out.println("Successfully wrote to the file.");

        }catch(IOException exception){
            exception.printStackTrace();
        }
    }

    public static void writeParking(){
        ArrayList<ParkPlatz> list = FetchData.fetchBackPark();
        try {
            myWriter.append("  parking:\n");
            for(ParkPlatz park : list){
                myWriter.append("    image: registry.git.fh-aachen.de/nowum-energy/smarte-ladesaeulen/parkingprovider:latest       \n" +
                        "    container_name: mobsim-parking"+park.getId()+"    \n" +
                        "    ports:\n" +
                        "      - \"9004:9000\" # http    \n" +
                        "    volumes:\n" +
                        "      - ./conf/parking"+park.getId()+".json:/app/parking.json    \n" +
                        "    environment:\n" +
                        "      HOST_URL: \"http://parking:9000\"   \n" +
                        "      FAKETIME: \"$FAKETIME\"   \n" +
                        "      LOG_LEVEL: \"INFO\"             \n\n");
            }
            myWriter.close();
            System.out.println("Successfully wrote to the file.");
        } catch (IOException exception) {
            exception.printStackTrace();
        }
    }

}
