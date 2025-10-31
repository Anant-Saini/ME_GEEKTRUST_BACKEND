package com.geektrust.backend.entities;

import java.util.List;
import java.util.Optional;

public class Route extends BaseEntity {

    private String routeName;
    private List<Station> stations;
    private Station mergingStation;
    private Station divergingStation;

    public Route(String routeName, List<Station> stations, Station mergingStation, Station divergingStation) {
        this(null, routeName, stations, mergingStation, divergingStation);
    }   
    public Route(String id, String routeName, List<Station> stations, Station mergingStation, Station divergingStation) {
        this.id = id;
        this.routeName = routeName;
        this.stations = stations;
        this.mergingStation = mergingStation;
        this.divergingStation = divergingStation;
    }
    public String getRouteName() {
        return routeName;
    }
    public List<Station> getStations() {
        return stations;
    }
    public Station getMergingStation() {
        return mergingStation;  
    }
    public Station getDivergingStation() {
        return divergingStation;
    }
    public int distanceBetweenTwoStationOnRoute(String stationNameA, String stationNameB) {
        Station stationA = getStationByName(stationNameA).orElseThrow(() -> new IllegalArgumentException("Station " + stationNameA + " not found on route " + routeName));
        Station stationB = getStationByName(stationNameB).orElseThrow(() -> new IllegalArgumentException("Station " + stationNameB + " not found on route " + routeName));
        return Math.abs(stationA.getDistanceFromSource() - stationB.getDistanceFromSource());
    
    }

    public Optional<Station> getStationByName(String stationName) {
        return stations.stream()
                .filter(station -> station.getStationName().equals(stationName))
                .findFirst();
    }
    
    public int distanceOfStationFromMergingStation(String stationName) {
        Station station = getStationByName(stationName).orElseThrow(() -> new IllegalArgumentException("Station " + stationName + " not found on route " + routeName));
        return Math.abs(station.getDistanceFromSource() - mergingStation.getDistanceFromSource());
    }
}
