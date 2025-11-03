package com.geektrust.backend.entities;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Arrays;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class StationTest {

    @Test
    @DisplayName("Station participates in route distance calculations")
    public void testStationUsedInRouteDistance() {
        // Arrange
        Station a = new Station("A", "A", 3);
        Station b = new Station("B", "B", 8);
        Route route = new Route("R6", Arrays.asList(a, b), a, null);

        // Act
        int distance = route.distanceBetweenTwoStationOnRoute("A", "B");

        // Assert
        assertEquals(5, distance);
    }

    @Test
    @DisplayName("Station with negative distance still computes absolute route distances")
    public void testStationWithNegativeDistanceWorksInRoute() {
        // Arrange
        Station a = new Station("A", "A", -5);
        Station b = new Station("B", "B", 5);
        Route route = new Route("R7", Arrays.asList(a, b), a, null);

        // Act
        int distance = route.distanceBetweenTwoStationOnRoute("A", "B");

        // Assert
        assertEquals(10, distance);
    }
}
