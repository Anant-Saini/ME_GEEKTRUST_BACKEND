package com.geektrust.backend.commands;

import com.geektrust.backend.entities.Route;
import com.geektrust.backend.exceptions.NoMergingOrDivergingStationFoundOnRouteException;
import com.geektrust.backend.services.RouteService;

public class LoadRouteCommand implements ICommand {

    private final RouteService routeService;
       
    public LoadRouteCommand(RouteService routeService) {
        this.routeService = routeService;
    }

    public Route execute(String routeName, String filename) {

        try {
            return routeService.create(routeName, filename);
            
        } catch (NoMergingOrDivergingStationFoundOnRouteException e) {
        
            throw e;
            
        } catch (Exception e) {
            
            throw new RuntimeException("Failed to load route from file: "+ filename, e);
        }
        
    }
    
}
