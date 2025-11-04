package com.geektrust.backend.commands;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.geektrust.backend.entities.Route;
import com.geektrust.backend.entities.Station;
import com.geektrust.backend.services.RouteService;
import com.geektrust.backend.exceptions.NoMergingOrDivergingStationFoundOnRouteException;

@ExtendWith(MockitoExtension.class)
public class LoadRouteCommandTest {

    @Mock
    private RouteService routeService;

    private LoadRouteCommand loadRouteCommand;

    @BeforeEach
    void setUp() {
        loadRouteCommand = new LoadRouteCommand(routeService);
    }

    @Test
    void execute_returnsRoute_whenRouteServiceSucceeds() {
        // Arrange
        String routeName = "ROUTE_1";
        String filename = "route.csv";
        Route route = createSampleRoute(routeName);
        when(routeService.create(routeName, filename)).thenReturn(route);

        // Act
        Route result = loadRouteCommand.execute(routeName, filename);

        // Assert
        assertEquals(route.getRouteName(), result.getRouteName());
        verify(routeService).create(routeName, filename);
    }

    @Test
    void execute_propagatesNoMergingOrDivergingStationFoundException() {
        // Arrange
        String routeName = "ROUTE_2";
        String filename = "bad.csv";
        when(routeService.create(routeName, filename)).thenThrow(new NoMergingOrDivergingStationFoundOnRouteException("no merge/diverge"));

        // Act & Assert
        assertThrows(NoMergingOrDivergingStationFoundOnRouteException.class, () -> loadRouteCommand.execute(routeName, filename));
        verify(routeService).create(routeName, filename);
    }

    @Test
    void execute_wrapsOtherExceptionsInRuntimeException() {
        // Arrange
        String routeName = "ROUTE_3";
        String filename = "ioerror.csv";
        when(routeService.create(routeName, filename)).thenThrow(new RuntimeException("io failure"));

        // Act & Assert
        RuntimeException ex = assertThrows(RuntimeException.class, () -> loadRouteCommand.execute(routeName, filename));
        // The thrown RuntimeException message should include the filename as per implementation
        assertEquals("Failed to load route from file: " + filename, ex.getMessage());
        verify(routeService).create(routeName, filename);
    }

    // small helper to create a valid Route instance for tests
    private Route createSampleRoute(String name) {
        List<Station> stations = Arrays.asList(
            new Station("A", "A", 0),
            new Station("B", "B", 100)
        );
        return new Route(name, stations, stations.get(0), stations.get(1));
    }
}
