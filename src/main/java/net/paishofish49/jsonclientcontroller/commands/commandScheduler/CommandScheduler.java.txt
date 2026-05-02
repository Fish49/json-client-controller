package net.paishofish49.jsonclientcontroller.commands.commandScheduler;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class CommandScheduler {
    private final Set<ScheduledCommand.AbstractTickScheduledCommand> tickScheduledCommands = new HashSet<ScheduledCommand.AbstractTickScheduledCommand>();
    private final Set<ScheduledCommand.AbstractFrameScheduledCommand> frameScheduledCommands = new HashSet<ScheduledCommand.AbstractFrameScheduledCommand>();

    public CommandScheduler() {}

    public void schedule(ScheduledCommand command) {
        if (command instanceof ScheduledCommand.AbstractTickScheduledCommand) {
            tickScheduledCommands.add((ScheduledCommand.AbstractTickScheduledCommand) command);
        } else if (command instanceof ScheduledCommand.AbstractFrameScheduledCommand) {
            frameScheduledCommands.add((ScheduledCommand.AbstractFrameScheduledCommand) command);
        }
    }

    public void tickBegin(long tick) {
        List<ScheduledCommand.AbstractTickScheduledCommand> commandList = tickScheduledCommands.stream().toList();
        for (ScheduledCommand.AbstractTickScheduledCommand command : commandList){
            if (command.shouldRun(tick, ScheduledCommand.ScheduleType.BEGIN)) {
                command.execute();
            }
            if (command.shouldDelete()) {
                tickScheduledCommands.remove(command);
            }
        }
    }

    public void tickEnd(long tick) {
        List<ScheduledCommand.AbstractTickScheduledCommand> commandList = tickScheduledCommands.stream().toList();
        for (ScheduledCommand.AbstractTickScheduledCommand command : commandList){
            if (command.shouldRun(tick, ScheduledCommand.ScheduleType.END)) {
                command.execute();
            }
            if (command.shouldDelete()) {
                tickScheduledCommands.remove(command);
            }
        }
    }

    public void frameBegin() {
        List<ScheduledCommand.AbstractFrameScheduledCommand> commandList = frameScheduledCommands.stream().toList();
        for (ScheduledCommand.AbstractFrameScheduledCommand command : commandList){
            if (command.shouldRun(ScheduledCommand.ScheduleType.BEGIN)) {
                command.execute();
            }
            if (command.shouldDelete()) {
                frameScheduledCommands.remove(command);
            }
        }
    }

    public void frameEnd() {
        List<ScheduledCommand.AbstractFrameScheduledCommand> commandList = frameScheduledCommands.stream().toList();
        for (ScheduledCommand.AbstractFrameScheduledCommand command : commandList){
            if (command.shouldRun(ScheduledCommand.ScheduleType.END)) {
                command.execute();
            }
            if (command.shouldDelete()) {
                frameScheduledCommands.remove(command);
            }
        }
    }

    public ArrayList<Integer> getScheduledCommands() {
        ArrayList<Integer> scheduledCommandSyns = new ArrayList<>();
        for (ScheduledCommand.AbstractTickScheduledCommand tickScheduledCommand : tickScheduledCommands) {
            scheduledCommandSyns.add(tickScheduledCommand.command.getSyn());
        }
        for (ScheduledCommand.AbstractFrameScheduledCommand frameScheduledCommand : frameScheduledCommands) {
            scheduledCommandSyns.add(frameScheduledCommand.command.getSyn());
        }
        return scheduledCommandSyns;
    }

    public void removeCommands(int syn) {
        List<ScheduledCommand.AbstractTickScheduledCommand> tickCommandList = tickScheduledCommands.stream().toList();
        List<ScheduledCommand.AbstractFrameScheduledCommand> frameCommandList = frameScheduledCommands.stream().toList();
        for (ScheduledCommand.AbstractTickScheduledCommand tickScheduledCommand : tickCommandList) {
            if (tickScheduledCommand.command.getSyn() == syn) {
                tickScheduledCommands.remove(tickScheduledCommand);
            }
        }
        for (ScheduledCommand.AbstractFrameScheduledCommand frameScheduledCommand : frameCommandList) {
            if (frameScheduledCommand.command.getSyn() == syn) {
                frameScheduledCommands.remove(frameScheduledCommand);
            }
        }
    }
}
