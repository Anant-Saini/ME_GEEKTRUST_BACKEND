package com.geektrust.backend.comparators;

import java.util.Comparator;

import com.geektrust.backend.entities.Bogie;
import com.geektrust.backend.entities.Route;
import com.geektrust.backend.entities.Station;
import com.geektrust.backend.entities.Train;
import com.geektrust.backend.entities.TrainUnit;
import com.geektrust.backend.repositories.RouteRepository;
import com.geektrust.backend.repositories.TrainRepository;

import java.util.Optional;

public class BogieComparator implements Comparator<TrainUnit> {

    private TrainRepository trainRepository;
    private RouteRepository routeRepository;

    public BogieComparator(TrainRepository trainRepository, RouteRepository routeRepository) {
        this.trainRepository = trainRepository;
        this.routeRepository = routeRepository;
    }

    private int getDistanceFromMergingStation(Bogie bogie) {
        try {
            Train train = trainRepository.findByName(bogie.getTrainName()).orElseThrow(() -> 
                new IllegalArgumentException("Train not found: " + bogie.getTrainName()));
            Route primaryRoute = train.getRoute();
            String bogieStationCode = bogie.getStationCode();
            //checking whether bogie's station exists on route
            Optional<Station> station = primaryRoute.getStationByCode(bogieStationCode);
            //if not found, check in other route which shares same merging station
            if (station.isEmpty()) {
                String mergingStationCode = primaryRoute.getMergingStation().getStationCode();
                Route secondaryRoute = routeRepository.findRouteWithStationCodeAndMergingStationCode(bogieStationCode, mergingStationCode)
                    .orElseThrow(() -> new IllegalArgumentException("Station with code " + bogieStationCode + 
                    " not found on any possible route"));
                return secondaryRoute.distanceOfStationFromMergingStation(bogieStationCode);
                
            }
            //if found on primary route
            return primaryRoute.distanceOfStationFromMergingStation(bogieStationCode);
            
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
