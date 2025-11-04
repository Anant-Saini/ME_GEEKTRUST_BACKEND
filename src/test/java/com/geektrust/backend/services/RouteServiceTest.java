package com.geektrust.backend.services;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.geektrust.backend.entities.Route;
import com.geektrust.backend.entities.Station;
import com.geektrust.backend.exceptions.NoMergingOrDivergingStationFoundOnRouteException;
import com.geektrust.backend.repositories.RouteRepository;
import com.geektrust.backend.repositories.StationRepository;

@ExtendWith(MockitoExtension.class)
public class RouteServiceTest {

    @Mock
    private RouteRepository routeRepository;

    @Mock
    private StationRepository stationRepository;

    private RouteService routeService;

    @BeforeEach
    void setup() {
        routeService = new RouteService(routeRepository, stationRepository);
    }

    @Test
    void shouldCreateRoute_WhenValidFileProvided() {
        // Arrange
        String routeName = "TRAIN_A";
        String filename = "src/main/resources/TrainARoute.csv";
        Station station1 = new Station("HYB", "HYDERABAD", 0);
        Station station2 = new Station("NGP", "NAGPUR", 400);
        Station station3 = new Station("ITJ", "ITARSI", 700);
        Station station4 = new Station("BPL", "BHOPAL", 800);
        Station station5 = new Station("AGA", "AGRA", 2500);
        Station station6 = new Station("NDL", "NEW DELHI", 2700);

        when(stationRepository.save(any(Station.class)))
                .thenReturn(station1)
                .thenReturn(station2)
                .thenReturn(station3)
                .thenReturn(station4)
                .thenReturn(station5)
                .thenReturn(station6);

        Route expectedRoute = new Route(routeName, 
            List.of(station1, station2, station3, station4, station5, station6),
            station4, // BPL as merging station
            station5); // AGA as diverging station

        when(routeRepository.save(any(Route.class))).thenReturn(expectedRoute);

        // Act
        Route actualRoute = routeService.create(routeName, filename);

        // Assert
        assertEquals(expectedRoute.getRouteName(), actualRoute.getRouteName());
        assertEquals(expectedRoute.getStations(), actualRoute.getStations());
        assertEquals(expectedRoute.getMergingStation(), actualRoute.getMergingStation());
        assertEquals(expectedRoute.getDivergingStation(), actualRoute.getDivergingStation());
    }

    @Test
    void shouldThrowException_WhenMergingStationNotFound() {
        // Arrange
        String routeName = "TEST_TRAIN";
        String filename = "src/test/java/com/geektrust/backend/resources/TestRouteNoMerging.csv";

        // Act & Assert
        assertThrows(NoMergingOrDivergingStationFoundOnRouteException.class, 
            () -> routeService.create(routeName, filename));
    }

    @Test
    void shouldThrowException_WhenDivergingStationNotFound() {
        // Arrange
        String routeName = "TEST_TRAIN";
        String filename = "src/test/java/com/geektrust/backend/resources/TestRouteNoDiverging.csv";

        // Act & Assert
        assertThrows(NoMergingOrDivergingStationFoundOnRouteException.class, 
            () -> routeService.create(routeName, filename));
    }

    @Test
    void shouldThrowException_WhenFileNotFound() {
        // Arrange
        String routeName = "TEST_TRAIN";
        String filename = "nonexistent.csv";

        // Act & Assert
        assertThrows(RuntimeException.class, 
            () -> routeService.create(routeName, filename));
    }
}