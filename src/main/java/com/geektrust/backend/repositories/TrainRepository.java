package com.geektrust.backend.repositories;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import com.geektrust.backend.entities.Train;

public class TrainRepository implements ICrudRepository<Train, String>  {

    private Map<String, Train> trainMap;
    private int autoIncrement;

    public TrainRepository() {
        this.trainMap = new HashMap<String, Train>();
        this.autoIncrement = 0;
    }

    public TrainRepository(Map<String, Train> trainMap) {
        this.trainMap = trainMap;
        this.autoIncrement = trainMap.size();
    }

    @Override
    public Train save(Train entity) {
        if (entity.getId() == null || entity.getId().isEmpty()) {
            autoIncrement++;
            Train savedTrain = new Train(String.valueOf(autoIncrement), entity.getName(), entity.getTrainUnits(), entity.getRoute());
            trainMap.put(savedTrain.getId(), savedTrain);
            return savedTrain;
        }
        trainMap.put(entity.getId(), entity);
        return entity;
    }

    @Override
    public Optional<Train> findById(String id) {
        return Optional.ofNullable(trainMap.get(id));
    }

    @Override
    public Optional<Train> findByName(String name) {
        return trainMap.values().stream()
                .filter(train -> train.getName().equalsIgnoreCase(name))
                .findFirst();
    }

}
