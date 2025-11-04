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

import com.geektrust.backend.entities.Bogie;
import com.geektrust.backend.entities.Engine;
import com.geektrust.backend.entities.Route;
import com.geektrust.backend.entities.Station;
import com.geektrust.backend.entities.Train;
import com.geektrust.backend.exceptions.RouteNotFoundException;
import com.geektrust.backend.services.TrainService;

@ExtendWith(MockitoExtension.class)
public class CreateTrainCommandTest {

    @Mock
    private TrainService trainService;

    private CreateTrainCommand createTrainCommand;

    @BeforeEach
    void setUp() {
        createTrainCommand = new CreateTrainCommand(trainService);
    }

    @Test
    void execute_returnsTrain_whenServiceSucceeds() {
        // Arrange
        String trainName = "TRAIN_X";
        List<String> symbols = Arrays.asList("ENGINE", "ABC", "DEF");
        Route route = createSampleRoute("TRAIN_X");
        Train expected = new Train(trainName, Arrays.asList(new Engine(trainName), new Bogie("ABC", trainName)), route);

        when(trainService.create(trainName, symbols)).thenReturn(expected);

        // Act
        Train result = createTrainCommand.execute(trainName, symbols);

        // Assert
        assertEquals(expected.getName(), result.getName());
        verify(trainService).create(trainName, symbols);
    }

    @Test
    void execute_propagatesRouteNotFoundException() {
        // Arrange
        String trainName = "TRAIN_Y";
        List<String> symbols = Arrays.asList("ENGINE", "ABC");
        when(trainService.create(trainName, symbols)).thenThrow(new RouteNotFoundException("not found"));

        // Act & Assert
        assertThrows(RouteNotFoundException.class, () -> createTrainCommand.execute(trainName, symbols));
        verify(trainService).create(trainName, symbols);
    }

    @Test
    void execute_wrapsOtherExceptionsInRuntimeException() {
        // Arrange
        String trainName = "TRAIN_Z";
        List<String> symbols = Arrays.asList("ENGINE");
        when(trainService.create(trainName, symbols)).thenThrow(new RuntimeException("db down"));

        // Act & Assert
        RuntimeException ex = assertThrows(RuntimeException.class, () -> createTrainCommand.execute(trainName, symbols));
        assertEquals("Failed to create train: " + trainName, ex.getMessage());
        verify(trainService).create(trainName, symbols);
    }

    private Route createSampleRoute(String name) {
        Station s1 = new Station("A", "A", 0);
        Station s2 = new Station("B", "B", 100);
        return new Route(name, Arrays.asList(s1, s2), s1, s2);
    }
}
