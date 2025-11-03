package com.geektrust.backend.entities;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Arrays;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class RouteTest {

    @Test
    @DisplayName("distanceBetweenTwoStationOnRoute returns correct absolute distance for two stations")
    public void testDistanceBetweenTwoStations() {
        // Arrange
        Station a = new Station("A", "A", 0);
        Station b = new Station("B", "B", 10);
        Route route = new Route("R1", Arrays.asList(a, b), a, b);

        // Act
        int distance = route.distanceBetweenTwoStationOnRoute("A", "B");

        // Assert
        assertEquals(10, distance);
    }

    @Test
    @DisplayName("distanceBetweenTwoStationOnRoute returns zero when same station provided twice")
    public void testDistanceBetweenSameStationIsZero() {
        // Arrange
        Station a = new Station("A", "A", 5);
        Route route = new Route("R2", Arrays.asList(a), a, a);

        // Act
        int distance = route.distanceBetweenTwoStationOnRoute("A", "A");

        // Assert
        assertEquals(0, distance);
    }

    @Test
    @DisplayName("distanceBetweenTwoStationOnRoute throws when a station is not found on route")
    public void testDistanceBetweenStationNotFoundThrows() {
        // Arrange
        Station a = new Station("A", "A", 0);
        Route route = new Route("R3", Arrays.asList(a), a, a);

        // Act & Assert
        assertThrows(IllegalArgumentException.class, () -> route.distanceBetweenTwoStationOnRoute("A", "B"));
    }

    @Test
    @DisplayName("distanceOfStationFromMergingStation returns correct distance")
    public void testDistanceOfStationFromMergingStation() {
        // Arrange
        Station merge = new Station("M", "M", 2);
        Station b = new Station("B", "B", 12);
        Route route = new Route("R4", Arrays.asList(merge, b), merge, null);

        // Act
        int distance = route.distanceOfStationFromMergingStation("B");

        // Assert
        assertEquals(10, distance);
    }

    @Test
    @DisplayName("distanceOfStationFromMergingStation throws when station missing")
    public void testDistanceOfStationFromMergingStationThrows() {
        // Arrange
        Station merge = new Station("M", "M", 0);
        Route route = new Route("R5", Arrays.asList(merge), merge, null);

        // Act & Assert
        assertThrows(IllegalArgumentException.class, () -> route.distanceOfStationFromMergingStation("X"));
    }
}
