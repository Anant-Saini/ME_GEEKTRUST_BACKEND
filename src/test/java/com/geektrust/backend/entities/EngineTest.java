package com.geektrust.backend.entities;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class EngineTest {

    @Test
    @DisplayName("Engine has name ENGINE and exposes train name")
    public void testEngineNameAndTrainName() {
        // Arrange
        Engine engine = new Engine("TrainQ");

        // Act & Assert
        assertEquals("ENGINE", engine.getName());
        assertEquals("TrainQ", engine.getTrainName());
    }

    @Test
    @DisplayName("Engine retains provided id when constructed with id")
    public void testEngineConstructedWithIdHasId() {
        // Arrange
        Engine engine = new Engine("10", "TrainW");

        // Act & Assert
        assertEquals("10", engine.getId());
    }
}
