package com.geektrust.backend.entities;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class TrainTest {

    @Test
    @DisplayName("addTrainUnit adds units and removeBogieFromTrainByStationName removes matching bogies")
    public void testAddAndRemoveBogie() {
        // Arrange
        List<TrainUnit> units = new ArrayList<>();
        Train train = new Train("T1", units, null);
        Engine engine = new Engine("TrainX");
        Bogie bogie = new Bogie("S1", "TrainX");
        train.addTrainUnit(engine);
        train.addTrainUnit(bogie);

        // Act
        train.removeBogieFromTrainByStationName("S1");

        // Assert
        assertTrue(train.getTrainUnits().stream().noneMatch(u -> u instanceof Bogie && ((Bogie) u).getStationCode().equals("S1")));
    }

    @Test
    @DisplayName("removeBogieFromTrainByStationName does nothing when no matching bogie exists")
    public void testRemoveNonExistingBogieDoesNothing() {
        // Arrange
        List<TrainUnit> units = new ArrayList<>();
        Train train = new Train("T2", units, null);
        Bogie bogie = new Bogie("S2", "TrainY");
        train.addTrainUnit(bogie);

        // Act
        train.removeBogieFromTrainByStationName("S1");

        // Assert
        assertEquals(1, train.getTrainUnits().size());
    }

    @Test
    @DisplayName("removeBogieFromTrainByStationName removes multiple bogies with same station code")
    public void testRemoveMultipleBogiesWithSameStation() {
        // Arrange
        List<TrainUnit> units = new ArrayList<>();
        Train train = new Train("T3", units, null);
        train.addTrainUnit(new Bogie("S3", "TrainZ"));
        train.addTrainUnit(new Bogie("S3", "TrainZ"));
        train.addTrainUnit(new Engine("TrainZ"));

        // Act
        train.removeBogieFromTrainByStationName("S3");

        // Assert
        assertTrue(train.getTrainUnits().stream().noneMatch(u -> u instanceof Bogie));
    }
}
