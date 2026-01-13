package net.paishofish49.jsonclientcontroller.commands.commandScheduler;

import net.paishofish49.jsonclientcontroller.commands.Command;

public class TickScheduledCommand extends ScheduledCommand.AbstractTickScheduledCommand {
    private final long tick; // -1 means run asap
    private boolean shouldDelete = false;
    public final ScheduleType scheduleType;

    public TickScheduledCommand(Command command, ScheduleType scheduleType, long tick) {
        super(command);
        this.scheduleType = scheduleType;
        this.tick = tick;
    }

    @Override
    public boolean shouldRun(long tick, ScheduleType event) {
        if (event != this.scheduleType) {
            return false;
        }
        if (this.tick < 0) {
            return true;
        }
        if (this.tick <= tick) {
            return true;
        }
        return false;
    }

    @Override
    public boolean shouldDelete() {
        return shouldDelete || !command.getClientSocketConnection().isOpen();
    }

    @Override
    public void execute() {
        super.execute();
        shouldDelete = true;
    }
}
