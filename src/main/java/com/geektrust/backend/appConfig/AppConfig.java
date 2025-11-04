package com.geektrust.backend.appConfig;

import com.geektrust.backend.commands.CommandInvoker;
import com.geektrust.backend.commands.CreateTrainCommand;
import com.geektrust.backend.commands.LoadRouteCommand;
import com.geektrust.backend.commands.MergeTrainCommand;
import com.geektrust.backend.commands.RunTrainTillMergingStationCommand;
import com.geektrust.backend.repositories.BogieRepository;
import com.geektrust.backend.repositories.EngineRepository;
import com.geektrust.backend.repositories.RouteRepository;
import com.geektrust.backend.repositories.StationRepository;
import com.geektrust.backend.repositories.TrainRepository;
import com.geektrust.backend.services.RouteService;
import com.geektrust.backend.services.TrainService;

public class AppConfig {

    //initialize repositories
    private final StationRepository stationRepository = new StationRepository();
    private final RouteRepository routeRepository = new RouteRepository();
    private final BogieRepository bogieRepository = new BogieRepository();
    private final EngineRepository engineRepository = new EngineRepository();
    private final TrainRepository trainRepository = new TrainRepository();

    //initialize services
    private final RouteService routeService = new RouteService(routeRepository, stationRepository);
    private final TrainService trainService = new TrainService(trainRepository, routeRepository, bogieRepository, engineRepository);

    //initialize commands
    private final LoadRouteCommand createRouteCommand = new LoadRouteCommand(routeService);
    private final CreateTrainCommand createTrainCommand = new CreateTrainCommand(trainService);
    private final RunTrainTillMergingStationCommand runTrainTillMergingStationCommand = new RunTrainTillMergingStationCommand(trainService);
    private final MergeTrainCommand mergeTrainCommand = new MergeTrainCommand(trainService);

    //initialize command invoker
    private final CommandInvoker commandInvoker = new CommandInvoker();

    public AppConfig() {
        //register commands with invoker
        commandInvoker.register("LOAD_ROUTE", createRouteCommand);
        commandInvoker.register("CREATE_TRAIN", createTrainCommand);
        commandInvoker.register("RUN_TRAIN_TILL_MERGING_STATION", runTrainTillMergingStationCommand);
        commandInvoker.register("MERGE_TRAINS_AT_MERGING_STATION", mergeTrainCommand);
    }

    public CommandInvoker getCommandInvoker() {
        return commandInvoker;
    }
    
}
