package com.geektrust.backend.repositories;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import com.geektrust.backend.entities.Bogie;

public class BogieRepository implements ICrudRepository<Bogie, String> {

    private Map<String, Bogie> bogieMap;
    private int autoIncrement;

    public BogieRepository() {
        this.bogieMap = new HashMap<String, Bogie>();
        this.autoIncrement = 0;
    }

    public BogieRepository(Map<String, Bogie> bogieMap) {
        this.bogieMap = bogieMap;
        this.autoIncrement = bogieMap.size();
    }

    @Override
    public Bogie save(Bogie entity) {
        if (entity.getId() == null || entity.getId().isEmpty()) {
            autoIncrement++;
            Bogie savedBogie = new Bogie(String.valueOf(autoIncrement), entity.getStationCode(), entity.getTrainName());
            bogieMap.put(savedBogie.getId(), savedBogie);
            return savedBogie;
        }
        bogieMap.put(entity.getId(), entity);
        return entity;
    }

    @Override
    public Optional<Bogie> findById(String id) {
        return Optional.ofNullable(bogieMap.get(id));
    }

    @Override
    public Optional<Bogie> findByName(String stationCode) {
        //searching bogies by the associated station code
        return bogieMap.values().stream()
                .filter(bogie -> bogie.getStationCode().equalsIgnoreCase(stationCode))
                .findFirst();
    }

}
