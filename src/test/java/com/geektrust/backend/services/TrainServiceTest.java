package com.geektrust.backend.services;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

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
import com.geektrust.backend.entities.TrainUnit;
import com.geektrust.backend.exceptions.NoEngineFoundException;
import com.geektrust.backend.exceptions.RouteNotFoundException;
import com.geektrust.backend.repositories.BogieRepository;
import com.geektrust.backend.repositories.EngineRepository;
import com.geektrust.backend.repositories.RouteRepository;
import com.geektrust.backend.repositories.TrainRepository;

@ExtendWith(MockitoExtension.class)
public class TrainServiceTest {

    @Mock
    private TrainRepository trainRepository;

    @Mock
    private RouteRepository routeRepository;

    @Mock
    private BogieRepository bogieRepository;

    @Mock
    private EngineRepository engineRepository;

    private TrainService trainService;

    @BeforeEach
    void setup() {
        trainService = new TrainService(trainRepository, routeRepository, bogieRepository, engineRepository);
    }

    @Test
    void shouldCreateTrain_WhenValidInputsProvided() {
        // Arrange
        String trainName = "TRAIN_A";
        List<String> trainUnitSymbols = Arrays.asList("ENGINE", "NDL", "GHY", "NJP", "PTA");
        
        Route route = createSampleRoute(trainName);
        when(routeRepository.findByName(trainName)).thenReturn(Optional.of(route));
        
        Engine engine = new Engine(trainName);
        when(engineRepository.save(any(Engine.class))).thenReturn(engine);

        // Make bogieRepository.save return the same bogie instance that was passed in.
        when(bogieRepository.save(any(Bogie.class))).thenAnswer(invocation -> invocation.getArgument(0));

        List<TrainUnit> expectedUnits = new ArrayList<>();
        expectedUnits.add(engine);

        for (int i = 1; i < trainUnitSymbols.size(); i++) {
            Bogie bogie = new Bogie(trainUnitSymbols.get(i), trainName);
            expectedUnits.add(bogie);
        }
        
        Train expectedTrain = new Train(trainName, expectedUnits, route);
        when(trainRepository.save(any(Train.class))).thenReturn(expectedTrain);

        // Act
        Train actualTrain = trainService.create(trainName, trainUnitSymbols);

        // Assert
        assertEquals(expectedTrain.getName(), actualTrain.getName());
        assertEquals(expectedTrain.getTrainUnits().size(), actualTrain.getTrainUnits().size());
        assertEquals(expectedTrain.getRoute(), actualTrain.getRoute());
    }

    @Test
    void shouldThrowRouteNotFoundException_WhenRouteNotFound() {
        // Arrange
        String trainName = "NONEXISTENT_TRAIN";
        List<String> trainUnitSymbols = Arrays.asList("ENGINE", "NDL");
        when(routeRepository.findByName(trainName)).thenReturn(Optional.empty());

        // Act & Assert
        assertThrows(RouteNotFoundException.class, 
            () -> trainService.create(trainName, trainUnitSymbols));
    }

    @Test
    void shouldRunTillMergingStation_AndRemoveIntermediateStationBogies() {
        // Arrange
        String trainName = "TRAIN_A";
        Route route = createSampleRoute(trainName);
        List<TrainUnit> units = createSampleTrainUnits(trainName);
        Train train = new Train(trainName, units, route);

        // Act
        Train resultTrain = trainService.runTillMergingStation(train);

        // Assert
        // Verify bogies before merging station are removed
        assertEquals(2, resultTrain.getTrainUnits().size()); // Engine + bogies after merging station
    }

    @Test
    void shouldMergeTrains_Successfully() {
        // Arrange
        String trainAName = "TRAIN_A";
        String trainBName = "TRAIN_B";
        String mergedTrainName = "MERGED_TRAIN";
        
        Route routeA = createSampleRoute(trainAName);
        Route routeB = createSampleRoute(trainBName);

        // Create trains with sorted bogies
        List<TrainUnit> unitsA = new ArrayList<>(Arrays.asList(
            new Engine(trainAName),
            new Bogie("BPL", trainAName), // 0 distance from merging station
            new Bogie("AGA", trainAName)  // 1700 distance from merging station
        ));
        
        List<TrainUnit> unitsB = new ArrayList<>(Arrays.asList(
            new Engine(trainBName),
            new Bogie("BPL", trainBName), // 0 distance from merging station
            new Bogie("AGA", trainBName)  // 1700 distance from merging station
        ));
        
        Train trainA = new Train(trainAName, unitsA, routeA);
        Train trainB = new Train(trainBName, unitsB, routeB);
        
        List<TrainUnit> mergedUnits = new ArrayList<>();
        mergedUnits.add(trainA.getEngine());
        mergedUnits.add(trainB.getEngine());
        // Add bogies sorted by distance from merging station
        mergedUnits.add(new Bogie("AGA", trainAName)); // 1700 distance
        mergedUnits.add(new Bogie("AGA", trainBName)); // 1700 distance

        Train expectedTrain = new Train(mergedTrainName, mergedUnits, routeA);
        when(trainRepository.findByName(trainAName)).thenReturn(Optional.of(trainA));
        when(trainRepository.findByName(trainBName)).thenReturn(Optional.of(trainB));
        
        when(trainRepository.save(any(Train.class))).thenReturn(expectedTrain);

        // Act
        Train mergedTrain = trainService.mergeTrainAtMergingStation(trainA, trainB, mergedTrainName);

        // Assert
        assertEquals(mergedTrainName, mergedTrain.getName());
        assertEquals(expectedTrain.getTrainUnits().size(), mergedTrain.getTrainUnits().size());
        assertEquals(((Bogie) expectedTrain.getTrainUnits().get(3)).getStationCode(), ((Bogie)mergedTrain.getTrainUnits().get(3)).getStationCode());
    }

    @Test
    void shouldThrowNoEngineFoundException_WhenTrainHasNoEngine() {
        // Arrange
        String trainName = "TRAIN_A";
        Route route = createSampleRoute(trainName);
        List<TrainUnit> units = new ArrayList<>();
        units.add(new Bogie("NDL", trainName)); // Only bogie, no engine
        Train train = new Train(trainName, units, route);

        // Act & Assert
        assertThrows(NoEngineFoundException.class, 
            () -> trainService.mergeTrainAtMergingStation(train, train, "MERGED"));
    }

    private Route createSampleRoute(String routeName) {
        // Station constructor expects (stationName, stationCode, distance)
        List<Station> stations = Arrays.asList(
            new Station("Hyderabad", "HYB", 0),
            new Station("Nagpur", "NGP", 400),
            new Station("Itarsi", "ITJ", 700),
            new Station("Bhopal", "BPL", 800),
            new Station("Agra", "AGA", 2500)
        );
        return new Route(routeName, stations, stations.get(3), stations.get(4));
    }

    private List<TrainUnit> createSampleTrainUnits(String trainName) {
        List<TrainUnit> units = new ArrayList<>();
        units.add(new Engine(trainName));
        units.add(new Bogie("HYB", trainName));
        units.add(new Bogie("NGP", trainName));
        units.add(new Bogie("ITJ", trainName));
        units.add(new Bogie("BPL", trainName));
        return units;
    }
}