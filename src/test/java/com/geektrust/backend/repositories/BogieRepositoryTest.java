package com.geektrust.backend.repositories;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.geektrust.backend.entities.Bogie;

public class BogieRepositoryTest {
    
    private BogieRepository bogieRepository;

    @BeforeEach
    void setup() {
        bogieRepository = new BogieRepository();
    }

    @Test
    void shouldSaveBogie_WhenIdIsNull() {
        // Arrange
        String stationCode = "HYB";
        String trainName = "TRAIN_A";
        Bogie bogie = new Bogie(null, stationCode, trainName);

        // Act
        Bogie savedBogie = bogieRepository.save(bogie);

        // Assert
        assertEquals("1", savedBogie.getId());
        assertEquals(stationCode, savedBogie.getStationCode());
        assertEquals(trainName, savedBogie.getTrainName());
    }

    @Test
    void shouldSaveBogie_WhenIdIsProvided() {
        // Arrange
        String id = "B1";
        String stationCode = "HYB";
        String trainName = "TRAIN_A";
        Bogie bogie = new Bogie(id, stationCode, trainName);

        // Act
        Bogie savedBogie = bogieRepository.save(bogie);

        // Assert
        assertEquals(id, savedBogie.getId());
        assertEquals(stationCode, savedBogie.getStationCode());
        assertEquals(trainName, savedBogie.getTrainName());
    }

    @Test
    void shouldFindBogieById_WhenBogieExists() {
        // Arrange
        String id = "B1";
        String stationCode = "HYB";
        String trainName = "TRAIN_A";
        Bogie bogie = new Bogie(id, stationCode, trainName);
        bogieRepository.save(bogie);

        // Act
        Optional<Bogie> foundBogie = bogieRepository.findById(id);

        // Assert
        assertTrue(foundBogie.isPresent());
        assertEquals(id, foundBogie.get().getId());
        assertEquals(stationCode, foundBogie.get().getStationCode());
    }

    @Test
    void shouldFindBogieByStationCode_WhenBogieExists() {
        // Arrange
        String id = "B1";
        String stationCode = "HYB";
        String trainName = "TRAIN_A";
        Bogie bogie = new Bogie(id, stationCode, trainName);
        bogieRepository.save(bogie);

        // Act
        Optional<Bogie> foundBogie = bogieRepository.findByName(stationCode);

        // Assert
        assertTrue(foundBogie.isPresent());
        assertEquals(stationCode, foundBogie.get().getStationCode());
    }

    @Test
    void shouldInitializeWithProvidedMap() {
        // Arrange
        Map<String, Bogie> bogieMap = new HashMap<>();
        String id = "B1";
        String stationCode = "HYB";
        String trainName = "TRAIN_A";
        bogieMap.put(id, new Bogie(id, stationCode, trainName));

        // Act
        BogieRepository repository = new BogieRepository(bogieMap);
        Optional<Bogie> foundBogie = repository.findById(id);

        // Assert
        assertTrue(foundBogie.isPresent());
        assertEquals(id, foundBogie.get().getId());
        assertEquals(stationCode, foundBogie.get().getStationCode());
    }
}