package com.geektrust.backend.comparators;

import java.util.Comparator;

import com.geektrust.backend.entities.Bogie;
import com.geektrust.backend.entities.Route;
import com.geektrust.backend.entities.Train;
import com.geektrust.backend.entities.TrainUnit;
import com.geektrust.backend.repositories.TrainRepository;

public class BogieComparator implements Comparator<TrainUnit> {

    private TrainRepository trainRepository;

    public BogieComparator(TrainRepository trainRepository) {
        this.trainRepository = trainRepository;
    }

    private int getDistanceFromMergingStation(Bogie bogie) {
        try {
            Train train = trainRepository.findByName(bogie.getTrainName()).orElseThrow(() -> 
                new IllegalArgumentException("Train not found: " + bogie.getTrainName()));
            Route route = train.getRoute();
            return route.distanceOfStationFromMergingStation(bogie.getStationCode());
        } catch (Exception e) {
            System.out.println("Error getting distance from merging station: " + e.getMessage());
            e.printStackTrace();
            throw e;
        }
    }

    @Override
    public int compare(TrainUnit b1, TrainUnit b2) {
        try {
            if (!(b1 instanceof Bogie) || !(b2 instanceof Bogie)) {
                throw new IllegalArgumentException("BogieComparator can only compare Bogie instances");
            }
            
            int distanceFromMergingStation1 = getDistanceFromMergingStation((Bogie) b1);
            int distanceFromMergingStation2 = getDistanceFromMergingStation((Bogie) b2);
            
            return Integer.compare(distanceFromMergingStation2, distanceFromMergingStation1);

        } catch (Exception e) {
            System.out.println("Error in BogieComparator: " + e.getMessage());
            e.printStackTrace();
            throw e;
        }
    }
    
}
