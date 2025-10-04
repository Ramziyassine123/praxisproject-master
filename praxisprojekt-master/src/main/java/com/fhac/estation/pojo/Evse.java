package com.fhac.estation.pojo;

/**Evse Object Class**/
public class Evse {

    String  id;
    String name;
    String  stromtyp;
    String  steckerArt;
    String  ladeId;
    int     mengePhasen;
    float   stromStaerke;
    float   maximaleLadeleistung;


    public Evse( String id, int mengePhasen, float stromStaerke, String steckerArt, String ladeId,String stromtyp, float maximaleLadeleistung , String name) {
        this.id = id;
        this.name = name;
        this.stromtyp = stromtyp;
        this.steckerArt = steckerArt;
        this.ladeId = ladeId;
        this.mengePhasen = mengePhasen;
        this.stromStaerke = stromStaerke;
        this.maximaleLadeleistung = maximaleLadeleistung;
    }


    public String getName() {
        return name;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getId() {return id;}

    public String getStromtyp() {
        return stromtyp;
    }

    public int getMengePhasen() {
        return mengePhasen;
    }

    public float getMaximaleLadeleistung() {
        return maximaleLadeleistung;
    }

    public float getStromStaerke() {
        return stromStaerke;
    }

    public String getSteckerArt() {
        return steckerArt;
    }

    public String getLadeId() {
        return ladeId;
    }
}
