package com.geektrust.backend.entities;

public class Station extends BaseEntity{
    private String stationName;
    private String stationCode;
    private int distanceFromSource;

    public Station(String stationName, String stationCode, int distanceFromSource) {
        this(null, stationName, stationCode, distanceFromSource);
    }

    public Station(String id, String stationName, String stationCode, int distanceFromSource) {
        this.id = id;
        this.stationName = stationName;
        this.stationCode = stationCode;
        this.distanceFromSource = distanceFromSource;
    }
    public String getStationName() {
        return stationName;
    }
    public String getStationCode() {
        return stationCode; 
    }
    public int getDistanceFromSource() {
        return distanceFromSource;
    }

    @Override
    public String toString() {
        return "[stationName=" + stationName + ", stationCode=" + stationCode + ", distanceFromSource="
                + Integer.toString(distanceFromSource)+ "]"; 
    }
}
