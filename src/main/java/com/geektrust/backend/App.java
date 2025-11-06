package com.geektrust.backend;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import com.geektrust.backend.appConfig.AppConfig;
import com.geektrust.backend.commands.CommandInvoker;
import com.geektrust.backend.commands.CreateTrainCommand;
import com.geektrust.backend.commands.LoadRouteCommand;
import com.geektrust.backend.commands.MergeTrainCommand;
import com.geektrust.backend.commands.RunTrainTillMergingStationCommand;
import com.geektrust.backend.entities.Train;

public class App {

	public static void main(String[] args) {

                String inputFilePath = args[0];
                App app = new App();
                app.run(inputFilePath);

	}

        public void run(String inputFilePath) {

                AppConfig appConfig = new AppConfig();
                CommandInvoker commandInvoker = appConfig.getCommandInvoker();
                String routeAName = "TRAIN_A";
                String routeBName = "TRAIN_B"; 
                String routeAFileName = "TrainARoute.csv";
                String routeBFileName = "TrainBRoute.csv"; 

                ((LoadRouteCommand) commandInvoker.getCommand("LOAD_ROUTE")).execute(routeAName, routeAFileName);
                ((LoadRouteCommand) commandInvoker.getCommand("LOAD_ROUTE")).execute(routeBName, routeBFileName);
                List<Train> createdTrains = new ArrayList<>();

                try(BufferedReader br = new BufferedReader(new FileReader(inputFilePath))) {
                
                String line;
                while ((line = br.readLine()) != null) {

                        if(line.trim().isEmpty()) continue;
                        String[] tokens = line.split("\\s+");
                        String trainName = tokens[0];
                        List<String> trainUnitSymbols = List.of(tokens).subList(1, tokens.length);
                        Train train = ((CreateTrainCommand) commandInvoker.getCommand("CREATE_TRAIN")).execute(trainName, trainUnitSymbols);
                        createdTrains.add(train);
                }
                
                } catch (IOException e) {
                e.printStackTrace();

                }
                //Final Application Output 
                Train trainA_arrival = ((RunTrainTillMergingStationCommand) commandInvoker.getCommand("RUN_TRAIN_TILL_MERGING_STATION")).execute(createdTrains.get(0));
                System.out.println("ARRIVAL "+trainA_arrival.toString());
                Train trainB_arrival = ((RunTrainTillMergingStationCommand) commandInvoker.getCommand("RUN_TRAIN_TILL_MERGING_STATION")).execute(createdTrains.get(1));
                System.out.println("ARRIVAL "+trainB_arrival.toString());
                Train trainAB_departure = ((MergeTrainCommand) commandInvoker.getCommand("MERGE_TRAINS_AT_MERGING_STATION")).execute(trainA_arrival, trainB_arrival, "TRAIN_AB");
                System.out.println("DEPARTURE "+trainAB_departure.toString());
        }

}
