package com.geektrust.backend.entities;

public class Engine extends TrainUnit {

    public Engine(String trainName) {
        this(null, trainName);
    }
    
    public Engine(String id, String trainName) {
        this.id = id;
        this.name = "ENGINE";
        this.trainName = trainName;
    }
    
}
