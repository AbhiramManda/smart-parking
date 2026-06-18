package com.smartparking.demo.command;

import org.springframework.stereotype.Component;

@Component
public class CommandInvoker {

    public void execute(Command command) {
        command.execute();
    }
}