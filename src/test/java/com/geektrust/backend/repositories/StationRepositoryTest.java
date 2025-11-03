package com.geektrust.backend.repositories;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.geektrust.backend.entities.Station;

public class StationRepositoryTest {
    
    private StationRepository stationRepository;

    @BeforeEach
    void setup() {
        stationRepository = new StationRepository();
    }

    @Test
    void shouldSaveStation_WhenIdIsNull() {
        // Arrange
        String stationName = "Hyderabad";
        String stationCode = "HYB";
        int distanceFromSource = 0;
        Station station = new Station(null, stationName, stationCode, distanceFromSource);

        // Act
        Station savedStation = stationRepository.save(station);

        // Assert
        assertEquals("1", savedStation.getId());
        assertEquals(stationName, savedStation.getStationName());
        assertEquals(stationCode, savedStation.getStationCode());
        assertEquals(distanceFromSource, savedStation.getDistanceFromSource());
    }

    @Test
    void shouldSaveStation_WhenIdIsProvided() {
        // Arrange
        String id = "S1";
        String stationName = "Hyderabad";
        String stationCode = "HYB";
        int distanceFromSource = 0;
        Station station = new Station(id, stationName, stationCode, distanceFromSource);

        // Act
        Station savedStation = stationRepository.save(station);

        // Assert
        assertEquals(id, savedStation.getId());
        assertEquals(stationName, savedStation.getStationName());
        assertEquals(stationCode, savedStation.getStationCode());
        assertEquals(distanceFromSource, savedStation.getDistanceFromSource());
    }

    @Test
    void shouldFindStationById_WhenStationExists() {
        // Arrange
        String id = "S1";
        String stationName = "Hyderabad";
        String stationCode = "HYB";
        int distanceFromSource = 0;
        Station station = new Station(id, stationName, stationCode, distanceFromSource);
        stationRepository.save(station);

        // Act
        Optional<Station> foundStation = stationRepository.findById(id);

        // Assert
        assertTrue(foundStation.isPresent());
        assertEquals(id, foundStation.get().getId());
        assertEquals(stationName, foundStation.get().getStationName());
    }

    @Test
    void shouldFindStationByName_WhenStationExists() {
        // Arrange
        String id = "S1";
        String stationName = "Hyderabad";
        String stationCode = "HYB";
        int distanceFromSource = 0;
        Station station = new Station(id, stationName, stationCode, distanceFromSource);
        stationRepository.save(station);

        // Act
        Optional<Station> foundStation = stationRepository.findByName(stationName);

        // Assert
        assertTrue(foundStation.isPresent());
        assertEquals(stationName, foundStation.get().getStationName());
    }

    @Test
    void shouldInitializeWithProvidedMap() {
        // Arrange
        Map<String, Station> stationMap = new HashMap<>();
        String id = "S1";
        String stationName = "Hyderabad";
        String stationCode = "HYB";
        int distanceFromSource = 0;
        stationMap.put(id, new Station(id, stationName, stationCode, distanceFromSource));

        // Act
        StationRepository repository = new StationRepository(stationMap);
        Optional<Station> foundStation = repository.findById(id);

        // Assert
        assertTrue(foundStation.isPresent());
        assertEquals(id, foundStation.get().getId());
        assertEquals(stationName, foundStation.get().getStationName());
    }
}