package com.geektrust.backend.commands;

import com.geektrust.backend.entities.Train;
import com.geektrust.backend.exceptions.NoEngineFoundException;
import com.geektrust.backend.services.TrainService;

public class MergeTrainCommand implements ICommand {

    private final TrainService trainService;

    public MergeTrainCommand(TrainService trainService) {
        this.trainService = trainService;
    }

    public Train execute(Train train1, Train train2, String newTrainName) {
        try {
            return trainService.mergeTrainAtMergingStation(train1, train2, newTrainName);
            
        } catch (NoEngineFoundException e) {
            System.out.println("Error merging trains: " + e.getMessage());
            e.printStackTrace();
            throw e;
        } catch (Exception e) {
            System.out.println("Unexpected error merging trains: " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("Unexpected error merging trains", e);
        }
        
    }
    
}
