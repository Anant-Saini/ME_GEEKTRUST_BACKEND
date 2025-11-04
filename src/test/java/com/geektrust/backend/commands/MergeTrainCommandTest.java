package com.geektrust.backend.commands;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Arrays;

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
import com.geektrust.backend.exceptions.NoEngineFoundException;
import com.geektrust.backend.services.TrainService;

@ExtendWith(MockitoExtension.class)
public class MergeTrainCommandTest {

    @Mock
    private TrainService trainService;

    private MergeTrainCommand command;

    @BeforeEach
    void setUp() {
        command = new MergeTrainCommand(trainService);
    }

    @Test
    void execute_returnsMergedTrain_whenServiceSucceeds() {
        // Arrange
        String trainAName = "TRAIN_A";
        String trainBName = "TRAIN_B";
        String mergedName = "MERGED";

        Route route = createSampleRoute("R1");
        Train trainA = new Train(trainAName, Arrays.asList(new Engine(trainAName)), route);
        Train trainB = new Train(trainBName, Arrays.asList(new Engine(trainBName)), route);

        Train expected = new Train(mergedName, Arrays.asList(new Engine(trainAName), new Engine(trainBName)), route);
        when(trainService.mergeTrainAtMergingStation(trainA, trainB, mergedName)).thenReturn(expected);

        // Act
        Train result = command.execute(trainA, trainB, mergedName);

        // Assert
        assertEquals(expected.getName(), result.getName());
        verify(trainService).mergeTrainAtMergingStation(trainA, trainB, mergedName);
    }

    @Test
    void execute_propagatesNoEngineFoundException() {
        // Arrange
        String mergedName = "MERGED";
        Route route = createSampleRoute("R2");
        Train t1 = new Train("T1", Arrays.asList(new Bogie("X", "T1")), route);
        Train t2 = new Train("T2", Arrays.asList(new Bogie("Y", "T2")), route);

        when(trainService.mergeTrainAtMergingStation(t1, t2, mergedName)).thenThrow(new NoEngineFoundException("no engine"));

        // Act & Assert
        assertThrows(NoEngineFoundException.class, () -> command.execute(t1, t2, mergedName));
        verify(trainService).mergeTrainAtMergingStation(t1, t2, mergedName);
    }

    @Test
    void execute_wrapsOtherExceptionsInRuntimeException() {
        // Arrange
        String mergedName = "MERGED";
        Route route = createSampleRoute("R3");
        Train t1 = new Train("T1", Arrays.asList(new Engine("T1")), route);
        Train t2 = new Train("T2", Arrays.asList(new Engine("T2")), route);

        when(trainService.mergeTrainAtMergingStation(t1, t2, mergedName)).thenThrow(new RuntimeException("boom"));

        // Act & Assert
        RuntimeException ex = assertThrows(RuntimeException.class, () -> command.execute(t1, t2, mergedName));
        assertEquals("Unexpected error merging trains", ex.getMessage());
        verify(trainService).mergeTrainAtMergingStation(t1, t2, mergedName);
    }

    private Route createSampleRoute(String name) {
        Station s1 = new Station("A", "A", 0);
        Station s2 = new Station("B", "B", 100);
        return new Route(name, Arrays.asList(s1, s2), s1, s2);
    }
}
