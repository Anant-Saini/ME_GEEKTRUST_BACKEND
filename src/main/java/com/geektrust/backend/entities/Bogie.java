package com.geektrust.backend.entities;

public class Bogie extends TrainUnit {

    private String stationCode;
    
    public Bogie(String stationCode, String trainName) {
        this(null, stationCode, trainName);
    }
    
    public Bogie(String id, String stationCode, String trainName) {
        this.id = id;
        this.name = "BOGIE";
        this.stationCode = stationCode;
        this.trainName = trainName;
    }
    public String getStationCode() {
        return stationCode;
    }
    
}
