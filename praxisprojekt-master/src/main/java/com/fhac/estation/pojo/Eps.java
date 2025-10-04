package com.fhac.estation.pojo;

public class Eps {

    String token;
    String name;
    String simId;

    public Eps(String token, String name, String simId) {
        this.token = token;
        this.name = name;
        this.simId = simId;
    }

    public String getToken() {
        return token;
    }

    public String getName() {
        return name;
    }

    public String getSimId() {
        return simId;
    }
}
