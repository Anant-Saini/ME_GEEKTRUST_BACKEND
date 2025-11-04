package com.geektrust.backend.commands;

import com.geektrust.backend.entities.Train;
import com.geektrust.backend.services.TrainService;

public class RunTrainTillMergingStationCommand implements ICommand {

    private final TrainService trainService;

    public RunTrainTillMergingStationCommand(TrainService trainService) {
        this.trainService = trainService;
    }

    public Train execute(Train train) {
        try {
            return trainService.runTillMergingStation(train);
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Failed to run train till merging station for train: " + train.getName(), e);
        }
    }


    
}
