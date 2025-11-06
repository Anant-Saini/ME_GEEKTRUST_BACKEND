package com.geektrust.backend.services;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

import com.geektrust.backend.entities.Route;
import com.geektrust.backend.entities.Station;
import com.geektrust.backend.exceptions.NoMergingOrDivergingStationFoundOnRouteException;
import com.geektrust.backend.repositories.RouteRepository;
import com.geektrust.backend.repositories.StationRepository;

public class RouteService {

    private final RouteRepository routeRepository;
    private final StationRepository stationRepository;

    public RouteService(RouteRepository routeRepository, StationRepository stationRepository) {
        this.routeRepository = routeRepository;
        this.stationRepository = stationRepository;
    }

    private InputStream getInputStream(String fileName) throws FileNotFoundException {
        InputStream fileInputStream = getClass().getClassLoader().getResourceAsStream(fileName);
        if (fileInputStream == null) {
            throw new FileNotFoundException("Resource file not found: "+fileName);
        }
        return fileInputStream;   
    }

    public Route create(String routeName, String fileName) {

        List<Station> stations = new ArrayList<>();
        Station mergingStation = null;
        Station divergingStation = null;

        try(BufferedReader br = new BufferedReader(new InputStreamReader(getInputStream(fileName))) ) {
            String line;
            //file parsing begins
            while((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                String stationName = parts[0];
                String stationCode = parts[1];
                String distanceFromSource = parts[2];
                Station station = stationRepository.save(new Station(stationName, stationCode, Integer.parseInt(distanceFromSource)));
                stations.add(station);
                if(parts.length == 4) {
                    String specialType = parts[3];
                    if(specialType.equalsIgnoreCase("MERGING STATION")) {
                        mergingStation = station;
                    } else if(specialType.equalsIgnoreCase("DIVERGING STATION")) {
                        divergingStation = station;
                    }
                }
            }
            if(mergingStation == null || divergingStation == null) {
                throw new NoMergingOrDivergingStationFoundOnRouteException("Both merging and diverging stations must be specified in the route file.");
            }

        } catch(FileNotFoundException e) {
            throw new RuntimeException("Route file not found "+ fileName, e);
        
        } catch(IOException e) {
            throw new RuntimeException("Error reading route file", e);
        }
        return routeRepository.save(new Route(routeName, stations, mergingStation, divergingStation));
        
    }
    
}
