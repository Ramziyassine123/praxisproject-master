package com.fhac.estation.pojo;

public class PW {

    String idPw;
    String parkId;
    String name;
    String token;


    public PW(String idPw, String parkId, String name, String token) {
        this.idPw = idPw;
        this.parkId = parkId;
        this.name = name;
        this.token = token;
    }

    public String getToken() {
        return token;
    }

    public String getParkId() {
        return parkId;
    }

    public String getIdPw() {
        return idPw;
    }

    public String getName() {
        return name;
    }
}
