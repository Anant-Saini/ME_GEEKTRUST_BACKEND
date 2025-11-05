package com.geektrust.backend.repositories;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import com.geektrust.backend.entities.Route;

public class RouteRepository implements ICrudRepository<Route, String>  {

    private Map<String, Route> routeMap;   
    private int autoIncrement;
    
    public RouteRepository(Map<String, Route> routeMap) {
        this.routeMap = routeMap;
        this.autoIncrement = routeMap.size();
    }
    public RouteRepository() {
        this.routeMap = new HashMap<String, Route>();
        this.autoIncrement = 0;
    }
    
    

    @Override
    public Route save(Route entity) {

        if (entity.getId() == null || entity.getId().isEmpty()) {
            this.autoIncrement++;
            Route savedRoute = new Route(String.valueOf(this.autoIncrement), entity.getRouteName(), entity.getStations(), entity.getMergingStation(), entity.getDivergingStation());
            routeMap.put(savedRoute.getId(), savedRoute);
            return savedRoute;
        }
        routeMap.put(entity.getId(), entity);
        return entity;
    }

    @Override
    public Optional<Route> findById(String id) {
        return Optional.ofNullable(routeMap.get(id));
    }

    @Override
    public Optional<Route> findByName(String name) {
        return routeMap.values().stream()
                .filter(route -> route.getRouteName().equalsIgnoreCase(name))
                .findFirst();
    }

    public Optional<Route> findRouteWithStationCodeAndMergingStationCode(String stationCode, String mergingStationCode) {
        return routeMap.values().stream()
                .filter(route -> route.getStationByCode(stationCode).isPresent() && route.getMergingStation().getStationCode().equals(mergingStationCode))
                .findFirst();
    }
    
}
