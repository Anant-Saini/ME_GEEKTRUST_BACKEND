package com.geektrust.backend.entities;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class BogieTest {

    @Test
    @DisplayName("Bogie exposes station code and train name correctly")
    public void testBogieStationCodeAndTrainName() {
        // Arrange
        Bogie bogie = new Bogie("STN1", "TrainA");

        // Act & Assert
        assertEquals("STN1", bogie.getStationCode());
        assertEquals("TrainA", bogie.getTrainName());
    }

    @Test
    @DisplayName("Bogie retains provided id when constructed with id")
    public void testBogieConstructedWithIdHasId() {
        // Arrange
        Bogie bogie = new Bogie("5", "STN2", "TrainB");

        // Act
        String id = bogie.getId();

        // Assert
        assertNotNull(id);
        assertEquals("5", id);
    }
}
