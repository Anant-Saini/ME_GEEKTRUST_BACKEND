package com.geektrust.backend.entities;

import java.util.List;

public class Train extends BaseEntity {
    
    private String name;
    private List<TrainUnit> trainUnits;
    private Route route;
    
    public Train(String name, List<TrainUnit> trainUnits, Route route) {
        this(null, name, trainUnits, route);
    }
    
    public Train(String id, String name, List<TrainUnit> trainUnits, Route route) {
        this.id = id;
        this.name = name;
        this.trainUnits = trainUnits;
        this.route = route;
    }
    
    public String getName() {
        return name;
    }

    public List<TrainUnit> getTrainUnits() {
        return trainUnits;
    }

    public Route getRoute() {
        return route;
    }

    public void addTrainUnit(TrainUnit trainUnit) {
        this.trainUnits.add(trainUnit);
    }

    public void removeBogieFromTrainByStationName(String stationName) {
        this.trainUnits.removeIf(trainUnit -> 
            trainUnit instanceof Bogie && 
            ((Bogie) trainUnit).getStationCode().equals(stationName)
        );
    }

    
}
