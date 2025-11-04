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
import com.geektrust.backend.services.TrainService;

@ExtendWith(MockitoExtension.class)
public class RunTrainTillMergingStationCommandTest {

    @Mock
    private TrainService trainService;

    private RunTrainTillMergingStationCommand command;

    @BeforeEach
    void setUp() {
        command = new RunTrainTillMergingStationCommand(trainService);
    }

    @Test
    void execute_returnsTrain_whenServiceSucceeds() {
        // Arrange
        String trainName = "TRAIN_RUN";
        Route route = createSampleRoute("TRAIN_RUN");
        Train input = new Train(trainName, Arrays.asList(new Engine(trainName), new Bogie("A", trainName)), route);
        Train expected = new Train(trainName, Arrays.asList(new Engine(trainName)), route);
        when(trainService.runTillMergingStation(input)).thenReturn(expected);

        // Act
        Train result = command.execute(input);

        // Assert
        assertEquals(expected.getTrainUnits().size(), result.getTrainUnits().size());
        verify(trainService).runTillMergingStation(input);
    }

    @Test
    void execute_wrapsExceptionsInRuntimeException_withTrainNameInMessage() {
        // Arrange
        String trainName = "TRAIN_ERR";
        Route route = createSampleRoute("R2");
        Train input = new Train(trainName, Arrays.asList(new Engine(trainName), new Bogie("A", trainName)), route);
        when(trainService.runTillMergingStation(input)).thenThrow(new RuntimeException("boom"));

        // Act & Assert
        RuntimeException ex = assertThrows(RuntimeException.class, () -> command.execute(input));
        assertEquals("Failed to run train till merging station for train: " + trainName, ex.getMessage());
        verify(trainService).runTillMergingStation(input);
    }

    private Route createSampleRoute(String name) {
        Station s1 = new Station("A", "A", 0);
        Station s2 = new Station("B", "B", 100);
        Station s3 = new Station("C", "C", 200);
        return new Route(name, Arrays.asList(s1, s2, s3), s2, s3);
    }
}
