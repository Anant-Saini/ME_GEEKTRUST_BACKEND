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

import com.geektrust.backend.entities.Train;
import com.geektrust.backend.entities.TrainUnit;
import com.geektrust.backend.entities.Route;
import com.geektrust.backend.entities.Station;

public class TrainRepositoryTest {
    
    private TrainRepository trainRepository;

    @BeforeEach
    void setup() {
        trainRepository = new TrainRepository();
    }

    @Test
    void shouldSaveTrain_WhenIdIsNull() {
        // Arrange
        String trainName = "TRAIN_A";
        List<TrainUnit> trainUnits = new ArrayList<>();
        List<Station> stations = new ArrayList<>();
        stations.add(new Station("1", "Hyderabad", "HYB", 0));
        Station mergingStation = new Station("2", "Bangalore", "BLR", 100);
        Station divergingStation = new Station("3", "Chennai", "CHN", 200);
        Route route = new Route("R1", stations, mergingStation, divergingStation);
        Train train = new Train(null, trainName, trainUnits, route);

        // Act
        Train savedTrain = trainRepository.save(train);

        // Assert
        assertEquals("1", savedTrain.getId());
        assertEquals(trainName, savedTrain.getName());
        assertEquals(trainUnits, savedTrain.getTrainUnits());
        assertEquals(route, savedTrain.getRoute());
    }

    @Test
    void shouldSaveTrain_WhenIdIsProvided() {
        // Arrange
        String id = "T1";
        String trainName = "TRAIN_A";
        List<TrainUnit> trainUnits = new ArrayList<>();
        List<Station> stations = new ArrayList<>();
        stations.add(new Station("1", "Hyderabad", "HYB", 0));
        Station mergingStation = new Station("2", "Bangalore", "BLR", 100);
        Station divergingStation = new Station("3", "Chennai", "CHN", 200);
        Route route = new Route("R1", stations, mergingStation, divergingStation);
        Train train = new Train(id, trainName, trainUnits, route);

        // Act
        Train savedTrain = trainRepository.save(train);

        // Assert
        assertEquals(id, savedTrain.getId());
        assertEquals(trainName, savedTrain.getName());
        assertEquals(trainUnits, savedTrain.getTrainUnits());
        assertEquals(route, savedTrain.getRoute());
    }

    @Test
    void shouldFindTrainById_WhenTrainExists() {
        // Arrange
        String id = "T1";
        String trainName = "TRAIN_A";
        List<TrainUnit> trainUnits = new ArrayList<>();
        List<Station> stations = new ArrayList<>();
        stations.add(new Station("1", "Hyderabad", "HYB", 0));
        Station mergingStation = new Station("2", "Bangalore", "BLR", 100);
        Station divergingStation = new Station("3", "Chennai", "CHN", 200);
        Route route = new Route("R1", stations, mergingStation, divergingStation);
        Train train = new Train(id, trainName, trainUnits, route);
        trainRepository.save(train);

        // Act
        Optional<Train> foundTrain = trainRepository.findById(id);

        // Assert
        assertTrue(foundTrain.isPresent());
        assertEquals(id, foundTrain.get().getId());
        assertEquals(trainName, foundTrain.get().getName());
    }

    @Test
    void shouldFindTrainByName_WhenTrainExists() {
        // Arrange
        String id = "T1";
        String trainName = "TRAIN_A";
        List<TrainUnit> trainUnits = new ArrayList<>();
        List<Station> stations = new ArrayList<>();
        stations.add(new Station("1", "Hyderabad", "HYB", 0));
        Station mergingStation = new Station("2", "Bangalore", "BLR", 100);
        Station divergingStation = new Station("3", "Chennai", "CHN", 200);
        Route route = new Route("R1", stations, mergingStation, divergingStation);
        Train train = new Train(id, trainName, trainUnits, route);
        trainRepository.save(train);

        // Act
        Optional<Train> foundTrain = trainRepository.findByName(trainName);

        // Assert
        assertTrue(foundTrain.isPresent());
        assertEquals(trainName, foundTrain.get().getName());
    }

    @Test
    void shouldInitializeWithProvidedMap() {
        // Arrange
        Map<String, Train> trainMap = new HashMap<>();
        String id = "T1";
        String trainName = "TRAIN_A";
        List<TrainUnit> trainUnits = new ArrayList<>();
        List<Station> stations = new ArrayList<>();
        stations.add(new Station("1", "Hyderabad", "HYB", 0));
        Station mergingStation = new Station("2", "Bangalore", "BLR", 100);
        Station divergingStation = new Station("3", "Chennai", "CHN", 200);
        Route route = new Route("R1", stations, mergingStation, divergingStation);
        trainMap.put(id, new Train(id, trainName, trainUnits, route));

        // Act
        TrainRepository repository = new TrainRepository(trainMap);
        Optional<Train> foundTrain = repository.findById(id);

        // Assert
        assertTrue(foundTrain.isPresent());
        assertEquals(id, foundTrain.get().getId());
        assertEquals(trainName, foundTrain.get().getName());
    }
}