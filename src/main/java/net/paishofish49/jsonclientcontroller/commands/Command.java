package net.paishofish49.jsonclientcontroller.commands;

import net.paishofish49.jsonclientcontroller.dataHelpers.ArgumentElement;

public abstract class Command {
    ArgumentElement args;

    public Command(ArgumentElement args) {
        this.args = args;
    }
}
