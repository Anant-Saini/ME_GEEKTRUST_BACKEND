package com.geektrust.backend.repositories;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.geektrust.backend.entities.Engine;

public class EngineRepositoryTest {
    
    private EngineRepository engineRepository;

    @BeforeEach
    void setup() {
        engineRepository = new EngineRepository();
    }

    @Test
    void shouldSaveEngine_WhenIdIsNull() {
        // Arrange
        String trainName = "TRAIN_A";
        Engine engine = new Engine(null, trainName);

        // Act
        Engine savedEngine = engineRepository.save(engine);

        // Assert
        assertEquals("1", savedEngine.getId());
        assertEquals(trainName, savedEngine.getTrainName());
    }

    @Test
    void shouldSaveEngine_WhenIdIsProvided() {
        // Arrange
        String id = "E1";
        String trainName = "TRAIN_A";
        Engine engine = new Engine(id, trainName);

        // Act
        Engine savedEngine = engineRepository.save(engine);

        // Assert
        assertEquals(id, savedEngine.getId());
        assertEquals(trainName, savedEngine.getTrainName());
    }

    @Test
    void shouldFindEngineById_WhenEngineExists() {
        // Arrange
        String id = "E1";
        String trainName = "TRAIN_A";
        Engine engine = new Engine(id, trainName);
        engineRepository.save(engine);

        // Act
        Optional<Engine> foundEngine = engineRepository.findById(id);

        // Assert
        assertTrue(foundEngine.isPresent());
        assertEquals(id, foundEngine.get().getId());
        assertEquals(trainName, foundEngine.get().getTrainName());
    }

    @Test
    void shouldFindEngineByTrainName_WhenEngineExists() {
        // Arrange
        String id = "E1";
        String trainName = "TRAIN_A";
        Engine engine = new Engine(id, trainName);
        engineRepository.save(engine);

        // Act
        Optional<Engine> foundEngine = engineRepository.findByName(trainName);

        // Assert
        assertTrue(foundEngine.isPresent());
        assertEquals(trainName, foundEngine.get().getTrainName());
    }

    @Test
    void shouldInitializeWithProvidedMap() {
        // Arrange
        Map<String, Engine> engineMap = new HashMap<>();
        String id = "E1";
        String trainName = "TRAIN_A";
        engineMap.put(id, new Engine(id, trainName));

        // Act
        EngineRepository repository = new EngineRepository(engineMap);
        Optional<Engine> foundEngine = repository.findById(id);

        // Assert
        assertTrue(foundEngine.isPresent());
        assertEquals(id, foundEngine.get().getId());
        assertEquals(trainName, foundEngine.get().getTrainName());
    }
}