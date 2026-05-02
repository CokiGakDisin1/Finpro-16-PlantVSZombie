package com.reinathan.frontend.command;

public class CommandInvoker {
    private Command currentCommand;

    public void setCommand(Command command) {
        this.currentCommand = command;
    }

    public void executeCommand() {
        if (currentCommand != null) {
            currentCommand.execute();
        }
    }
}
