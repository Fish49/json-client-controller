package net.paishofish49.jsonclientcontroller.commands.commandScheduler;

import net.paishofish49.jsonclientcontroller.commands.Command;

abstract public class ScheduledCommand {
    protected final Command command;

    public ScheduledCommand(Command command) {
        this.command = command;
    }

    public void execute() {
        command.execute();
    }

    abstract public boolean shouldDelete();

    public enum ScheduleType {
        /** Schedules an event for the beginning of a frame or tick. */
        BEGIN,
        /** Schedules an event for the end of a frame or tick. */
        END
    }

    abstract public static class AbstractTickScheduledCommand extends ScheduledCommand {
        public AbstractTickScheduledCommand(Command command) {
            super(command);
        }
        abstract public boolean shouldRun(long tick, ScheduledCommand.ScheduleType event);
    }

    abstract public static class AbstractFrameScheduledCommand extends ScheduledCommand {
        public AbstractFrameScheduledCommand(Command command) {
            super(command);
        }
        abstract public boolean shouldRun(ScheduledCommand.ScheduleType event);
    }
}
