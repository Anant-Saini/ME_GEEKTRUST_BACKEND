package com.geektrust.backend.entities;

public abstract class TrainUnit extends BaseEntity {
    protected String name;
    protected String trainName;

    public String getName() {
        return name;
    }
    public String getTrainName() {
        return trainName;
    }
}
