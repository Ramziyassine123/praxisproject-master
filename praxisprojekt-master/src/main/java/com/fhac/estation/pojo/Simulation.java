package com.fhac.estation.pojo;

public class Simulation {

    String id;
    String name;
    int userId;
    int duration;
    int numberEp;

    public Simulation(String id,String name, int userId,int duration,int numberEp) {
        this.id = id;
        this.name = name;
        this.userId = userId;
        this.duration = duration;
        this.numberEp = numberEp;
    }

    public int getNumberEp() {
        return numberEp;
    }

    public String getId() {
        return id;
    }

    public int getDuration() {return duration;}

    public String getName() {
        return name;
    }

    public int getUserId() {
        return userId;
    }
}
