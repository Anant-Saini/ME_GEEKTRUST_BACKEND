package com.geektrust.backend.repositories;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import com.geektrust.backend.entities.Engine;

public class EngineRepository implements ICrudRepository<Engine, String> {
    
    private Map<String, Engine> EngineMap;
    private int autoIncrement;

    public EngineRepository() {
        this.EngineMap = new HashMap<String, Engine>();
        this.autoIncrement = 0;
    }

    public EngineRepository(Map<String, Engine> EngineMap) {
        this.EngineMap = EngineMap;
        this.autoIncrement = EngineMap.size();
    }

    @Override
    public Engine save(Engine entity) {
        if (entity.getId() == null || entity.getId().isEmpty()) {
            autoIncrement++;
            Engine savedEngine = new Engine(String.valueOf(autoIncrement), entity.getTrainName());
            EngineMap.put(savedEngine.getId(), savedEngine);
            return savedEngine;
        }
        EngineMap.put(entity.getId(), entity);
        return entity;
    }

    @Override
    public Optional<Engine> findById(String id) {
        return Optional.ofNullable(EngineMap.get(id));
    }

    @Override
    public Optional<Engine> findByName(String trainName) {
        //searching Engines by the associated train's name
        return EngineMap.values().stream()
                .filter(eng -> eng.getTrainName().equalsIgnoreCase(trainName))
                .findFirst();
    }
    
}
