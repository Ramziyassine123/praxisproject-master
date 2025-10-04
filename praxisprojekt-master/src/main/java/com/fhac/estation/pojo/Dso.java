package com.fhac.estation.pojo;

public class Dso {

    String id;
    String name;
    String uri;
    String token;
    String simId;
    String capacityGroup;

    public Dso(String id, String name, String uri, String token, String simId, String capacityGroup) {
        this.id = id;
        this.name = name;
        this.uri = uri;
        this.token = token;
        this.simId = simId;
        this.capacityGroup = capacityGroup;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getUri() {
        return uri;
    }

    public String getToken() {
        return token;
    }

    public String getSimId() {
        return simId;
    }

    public String getCapacityGroup() {
        return capacityGroup;
    }
}
