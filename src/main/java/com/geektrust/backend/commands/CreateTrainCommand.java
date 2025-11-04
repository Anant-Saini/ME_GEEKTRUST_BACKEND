package com.geektrust.backend.commands;

import java.util.List;

import com.geektrust.backend.entities.Train;
import com.geektrust.backend.exceptions.RouteNotFoundException;
import com.geektrust.backend.services.TrainService;

public class CreateTrainCommand implements ICommand {

    private final TrainService trainService;
    
    public CreateTrainCommand(TrainService trainService) {
        this.trainService = trainService;
    }
    
    public Train execute(String trainName, List<String> trainUnitSymbols) {

        try {
            return trainService.create(trainName, trainUnitSymbols);
            
        } catch (RouteNotFoundException e) {
            e.printStackTrace();
            throw e;
            
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Failed to create train: " + trainName, e);
        }
        
    }
    
}
