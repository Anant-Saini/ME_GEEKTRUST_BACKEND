package com.geektrust.backend.services;

import java.util.ArrayList;
import java.util.List;

import com.geektrust.backend.comparators.BogieComparator;
import com.geektrust.backend.entities.Bogie;
import com.geektrust.backend.entities.Engine;
import com.geektrust.backend.entities.Route;
import com.geektrust.backend.entities.Station;
import com.geektrust.backend.entities.Train;
import com.geektrust.backend.entities.TrainUnit;
import com.geektrust.backend.exceptions.NoEngineFoundException;
import com.geektrust.backend.exceptions.RouteNotFoundException;
import com.geektrust.backend.repositories.BogieRepository;
import com.geektrust.backend.repositories.EngineRepository;
import com.geektrust.backend.repositories.RouteRepository;
import com.geektrust.backend.repositories.TrainRepository;

public class TrainService {

    private final TrainRepository trainRepository;
    private final RouteRepository routeRepository;
    private final BogieRepository bogieRepository;
    private final EngineRepository engineRepository;
    private final BogieComparator bogieComparator;

    public TrainService(TrainRepository trainRepository, RouteRepository routeRepository, BogieRepository bogieRepository, EngineRepository engineRepository) {
        this.trainRepository = trainRepository;
        this.routeRepository = routeRepository;
        this.bogieRepository = bogieRepository;
        this.engineRepository = engineRepository;
        this.bogieComparator = new BogieComparator(trainRepository, routeRepository);
    }

    public Train create(String trainName, List<String> trainUnitSymbols) {

        Route route = routeRepository.findByName(trainName).orElseThrow(() -> 
            new RouteNotFoundException("Route with name "+trainName+" not found!")
        );
        List<TrainUnit> trainUnits = new ArrayList<>();
        for(String symbol : trainUnitSymbols) {
            if(symbol.equalsIgnoreCase("ENGINE")) {
                trainUnits.add(engineRepository.save(new Engine(trainName)) );
            } else {
                trainUnits.add(bogieRepository.save(new Bogie(symbol, trainName)) );
            }
        }
        return trainRepository.save(new Train(trainName, trainUnits, route));
        
    }

    public Train runTillMergingStation(Train train) {
        Route route = train.getRoute();
        for(Station station : route.getStations()) {
            if(station.getStationCode().equalsIgnoreCase(route.getMergingStation().getStationCode())) {
                break;
            }
            train.removeBogieFromTrainByStationName(station.getStationCode());
        } 
        return train;
    }

    public Train mergeTrainAtMergingStation(Train trainA, Train trainB, String newTrainName) {
        //removing bogies of merging station from both trains
        trainA = removeMergingStationBogies(trainA);
        trainB = removeMergingStationBogies(trainB);
        //adding engines of both trains into new train
        List<TrainUnit> mergedTrainUnits = new ArrayList<>();
        Engine engineA = removeEngineFromTrain(trainA);
        mergedTrainUnits.add(engineA);
        Engine engineB = removeEngineFromTrain(trainB);
        mergedTrainUnits.add(engineB);
        
        //adding remaining bogies of both trains into new train and sorting them by distance
        List<TrainUnit> mergedBogies = new ArrayList<>(trainA.getTrainUnits());
        mergedBogies.addAll(trainB.getTrainUnits());
        mergedBogies.sort(bogieComparator);
        mergedTrainUnits.addAll(mergedBogies);
        //creating new train with merged train units
        
        return trainRepository.save(new Train(newTrainName, mergedTrainUnits, trainA.getRoute()));
    }

    private Train removeMergingStationBogies(Train train) {
        Route route = train.getRoute();
        Station mergingStation = route.getMergingStation();
        train.removeBogieFromTrainByStationName(mergingStation.getStationCode());
        return train;
    }

    private Engine removeEngineFromTrain(Train train) {
        List<TrainUnit> units = train.getTrainUnits();
        for(int i = 0; i < units.size(); i++) {
            TrainUnit tu = units.get(i);
            if(tu instanceof Engine) {
                units.remove(i);
                return (Engine) tu;
            }
        }
        throw new NoEngineFoundException("No engine found in train " + train.getName());
    }

}
