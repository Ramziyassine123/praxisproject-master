package com.fhac.estation.pojo;

/**Ladesaule Object Class**/
public class Ladesaule {

    String  iD;
    String  hersteller;
    String  modellName;
    int     mengeEvse;
    String  simId;
    String  parkId;
    String  netzId;

    public Ladesaule(String iD, String modellName, String hersteller, int mengeEvse, String simId, String parkId, String netzId) {
        this.iD = iD;
        this.hersteller = hersteller;
        this.modellName = modellName;
        this.mengeEvse = mengeEvse;
        this.simId = simId;
        this.parkId = parkId;
        this.netzId = netzId;
    }

    public String getNetzId() {
        return netzId;
    }

    public String getSimId() {
        return simId;
    }

    public String getParkId() {
        return parkId;
    }

    public String getiD() {
        return iD;
    }

    public String getHersteller() {
        return hersteller;
    }

    public String getModellName() {return modellName; }

    public int getMengeEvse() {
        return mengeEvse;
    }


}
