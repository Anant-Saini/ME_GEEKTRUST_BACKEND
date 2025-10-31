package com.geektrust.backend.repositories;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import com.geektrust.backend.entities.Station;

public class StationRepository implements ICrudRepository<Station, String> {

    private Map<String, Station> stationMap;
    private int autoIncrement;

    public StationRepository() {
        this.stationMap = new HashMap<String, Station>();
        this.autoIncrement = 0;
    }
    
    public StationRepository(Map<String, Station> stationMap) {
        this.stationMap = stationMap;
        this.autoIncrement = stationMap.size();
    }

    @Override
    public Station save(Station entity) {
        if(entity.getId() == null || entity.getId().isEmpty()) {
            autoIncrement++;
            Station savedStation = new Station(Integer.toString(autoIncrement), entity.getStationName(), entity.getStationCode(), entity.getDistanceFromSource());
            stationMap.put(savedStation.getId(), savedStation);
            return savedStation;
        }
        stationMap.put(entity.getId(), entity);
        return entity;
    }

    @Override
    public Optional<Station> findById(String id) {
        return Optional.ofNullable(stationMap.get(id));
    }

    @Override
    public Optional<Station> findByName(String name) {
        return stationMap.values().stream()
                .filter(station -> station.getStationName().equalsIgnoreCase(name))
                .findFirst();
    }
  
    
}
