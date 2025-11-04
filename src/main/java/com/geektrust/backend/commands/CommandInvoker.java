package com.geektrust.backend.commands;

import java.util.HashMap;
import java.util.Map;

public class CommandInvoker {

    public final Map<String, ICommand> commandMap;

    public CommandInvoker() {
        this.commandMap = new HashMap<String, ICommand>();

    }

    public void register(String commandName, ICommand command) {
        this.commandMap.put(commandName, command);
    }
    
    public ICommand getCommand(String commandName) {
        return this.commandMap.get(commandName);
    }
    
}
