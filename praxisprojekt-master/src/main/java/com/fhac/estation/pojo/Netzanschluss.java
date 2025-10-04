package com.fhac.estation.pojo;

/**Netz Object Class**/
public class Netzanschluss {

    String iD;
    String simId;

    public String getSimId() {
        return simId;
    }

    public String getiD() {
        return iD;
    }

    public Netzanschluss(String iD, String simId) {
        this.iD = iD;
        this.simId = simId;
    }
}
