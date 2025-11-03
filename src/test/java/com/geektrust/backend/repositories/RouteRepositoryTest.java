package com.geektrust.backend.repositories;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.geektrust.backend.entities.Route;
import com.geektrust.backend.entities.Station;

public class RouteRepositoryTest {
    
    private RouteRepository routeRepository;

    @BeforeEach
    void setup() {
        routeRepository = new RouteRepository();
    }

    @Test
    void shouldSaveRoute_WhenIdIsNull() {
        // Arrange
        String id = null;
        String routeName = "R1";
        List<Station> stations = new ArrayList<>();
        stations.add(new Station("1", "Hyderabad", "HYB", 0));
        Station mergingStation = new Station("2", "Bangalore", "BLR", 100);
        Station divergingStation = new Station("3", "Chennai", "CHN", 200);
        Route route = new Route(id, routeName, stations, mergingStation, divergingStation);

        // Act
        Route savedRoute = routeRepository.save(route);

        // Assert
        assertEquals("1", savedRoute.getId());
        assertEquals(stations, savedRoute.getStations());
        assertEquals(mergingStation, savedRoute.getMergingStation());
        assertEquals(divergingStation, savedRoute.getDivergingStation());
        assertEquals(routeName, savedRoute.getRouteName());
    }

    @Test
    void shouldSaveRoute_WhenIdIsProvided() {
        // Arrange
        String id = "1";
        String routeName = "R1";
        List<Station> stations = new ArrayList<>();
        stations.add(new Station("1", "Hyderabad", "HYB", 0));
        Station mergingStation = new Station("2", "Bangalore", "BLR", 100);
        Station divergingStation = new Station("3", "Chennai", "CHN", 200);
        Route route = new Route(id, routeName, stations, mergingStation, divergingStation);

        // Act
        Route savedRoute = routeRepository.save(route);

        // Assert
        assertEquals(id, savedRoute.getId());
        assertEquals(routeName, savedRoute.getRouteName());
        assertEquals(stations, savedRoute.getStations());
        assertEquals(mergingStation, savedRoute.getMergingStation());
        assertEquals(divergingStation, savedRoute.getDivergingStation());
    }

    @Test
    void shouldFindRouteById_WhenRouteExists() {
        // Arrange
        String id = "1";
        String routeName = "R1";
        List<Station> stations = new ArrayList<>();
        stations.add(new Station("1", "Hyderabad", "HYB", 0));
        Station mergingStation = new Station("2", "Bangalore", "BLR", 100);
        Station divergingStation = new Station("3", "Chennai", "CHN", 200);
        Route route = new Route(id, routeName, stations, mergingStation, divergingStation);
        routeRepository.save(route);

        // Act
        Optional<Route> foundRoute = routeRepository.findById(id);

        // Assert
        assertTrue(foundRoute.isPresent());
        assertEquals(id, foundRoute.get().getId());
        assertEquals(stations, foundRoute.get().getStations());
    }

    @Test
    void shouldFindRouteByName_WhenRouteExists() {
        // Arrange
        String id = "1";
        String routeName = "R1";
        List<Station> stations = new ArrayList<>();
        stations.add(new Station("1", "Hyderabad", "HYB", 0));
        Station mergingStation = new Station("2", "Bangalore", "BLR", 100);
        Station divergingStation = new Station("3", "Chennai", "CHN", 200);
        Route route = new Route(id, routeName, stations, mergingStation, divergingStation);
        routeRepository.save(route);

        // Act
        Optional<Route> foundRoute = routeRepository.findByName(routeName);


        // Assert
        assertTrue(foundRoute.isPresent());
        assertEquals(routeName, foundRoute.get().getRouteName());
    }

    @Test
    void shouldInitializeWithProvidedMap() {
        // Arrange
        Map<String, Route> routeMap = new HashMap<>();
        String id = "1";
        String routeName = "R1";
        List<Station> stations = new ArrayList<>();
        stations.add(new Station("1", "Hyderabad", "HYB", 0));
        Station mergingStation = new Station("2", "Bangalore", "BLR", 100);
        Station divergingStation = new Station("3", "Chennai", "CHN", 200);
        routeMap.put(id, new Route(id, routeName, stations, mergingStation, divergingStation));

        // Act
        RouteRepository repository = new RouteRepository(routeMap);
        Optional<Route> foundRoute = repository.findById(id);

        // Assert
        assertTrue(foundRoute.isPresent());
        assertEquals(id, foundRoute.get().getId());
        assertEquals(stations, foundRoute.get().getStations());
    }
}