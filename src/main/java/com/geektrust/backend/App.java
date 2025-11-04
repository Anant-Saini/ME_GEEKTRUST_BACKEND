package com.geektrust.backend;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

import com.geektrust.backend.appConfig.AppConfig;
import com.geektrust.backend.commands.CommandInvoker;
import com.geektrust.backend.commands.LoadRouteCommand;
import com.geektrust.backend.entities.Route;

public class App {

	public static void main(String[] args) {

        AppConfig appConfig = new AppConfig();
        CommandInvoker commandInvoker = appConfig.getCommandInvoker();
        Route routeA = ((LoadRouteCommand) commandInvoker.getCommand("LOAD_ROUTE")).execute("TRAIN_A", "src/main/resources/TrainARoute.csv");
        Route routeB = ((LoadRouteCommand) commandInvoker.getCommand("LOAD_ROUTE")).execute("TRAIN_B", "src/main/resources/TrainBRoute.csv");
        System.out.println(routeA);
        System.out.println(routeB);


        // try(BufferedReader br = new BufferedReader(new FileReader(args[0]))) {
            
        //     String line;
        //     while ((line = br.readLine()) != null) {
        //         String[] tokens = line.split("\\s+");


        //     }
            
        // } catch (IOException e) {
        //     e.printStackTrace();

        // } 

	}

}
