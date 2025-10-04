package com.fhac.estation.pojo;


/**Park Object Class**/
public class ParkPlatz {

    String id;
    String anfang;
    String ende;
    String beschreibung;
    String name;
    String cardType;
    String simId;
    int    anzahlPW;
    float  elektrifizierungsrate;
    float  faktor;

    public ParkPlatz(String id, String name , int anzahlPW, String cardType, float elektrifizierungsrate,
                     float faktor, String anfang, String ende, String beschreibung, String simId) {
        this.id = id;
        this.name = name;
        this.anzahlPW = anzahlPW;
        this.cardType = cardType;
        this.elektrifizierungsrate = elektrifizierungsrate;
        this.faktor = faktor;
        this.anfang = anfang;
        this.ende = ende;
        this.beschreibung = beschreibung;
        this.simId = simId;
    }

    public int getAnzahlPW() {
        return anzahlPW;
    }

    public String getId() {
        return id;
    }

    public float getElektrifizierungsrate() {
        return elektrifizierungsrate;
    }

    public float getFaktor() {
        return faktor;
    }

    public String getAnfang() {
        return anfang;
    }

    public String getEnde() {
        return ende;
    }

    public String getBeschreibung() {
        return beschreibung;
    }

    public String getName() {
        return name;
    }

    public String getCardType() {
        return cardType;
    }

    public String getSimId() {
        return simId;
    }

}
