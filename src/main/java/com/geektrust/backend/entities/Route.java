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

    public Optional<Station> getStationByCode(String stationCode) {
        return stations.stream()
                .filter(station -> station.getStationCode().equals(stationCode))
                .findFirst();
    }
    
    public int distanceOfStationFromMergingStation(String stationCode) {
        Station station = getStationByCode(stationCode).orElseThrow(() -> new IllegalArgumentException("Station with code " + stationCode + " not found on route " + routeName));
        return Math.abs(station.getDistanceFromSource() - mergingStation.getDistanceFromSource());
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Route Name: ").append(routeName).append("\n");
        sb.append("Stations: \n");
        for (Station station : stations) {
            sb.append(station.toString()).append("\n");     
        }
        sb.append("Merging Station: ").append(mergingStation.toString()).append("\n");
        sb.append("Diverging Station: ").append(divergingStation.toString()).append("\n");
        return sb.toString();
    }
}
