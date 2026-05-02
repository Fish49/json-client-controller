package net.paishofish49.jsonclientcontroller.commands.commandScheduler;

import com.google.gson.JsonObject;
import net.paishofish49.jsonclientcontroller.commands.Command;

public class TickRecurringScheduledCommand extends ScheduledCommand.AbstractTickScheduledCommand {
    /** -1 means run asap */
    private final long tickBegin;
    /** -1 means never stop, otherwise it's the first tick on which not to run the command (run from [tickBegin, tickEnd)) */
    private final long tickEnd;
    private boolean shouldDelete = false;
    public final ScheduleType scheduleType;
    private int seq = 0;

    public TickRecurringScheduledCommand(Command command, ScheduleType scheduleType, long tickBegin, long tickEnd) {
        super(command);
        this.scheduleType = scheduleType;
        this.tickBegin = tickBegin;
        this.tickEnd = tickEnd;
    }

    @Override
    public boolean shouldRun(long tick, ScheduleType event) {
        if (event != this.scheduleType) {
            return false;
        }
        boolean isAfterStart = (tick >= tickBegin) || (tickBegin < 0);
        boolean isBeforeEnd = (tick < tickEnd) || (tickEnd < 0);

        shouldDelete = !isBeforeEnd;

        return isAfterStart && isBeforeEnd;
    }

    @Override
    public boolean shouldDelete() {
        return shouldDelete || !command.getClientSocketConnection().isOpen();
    }

    @Override
    public void execute() {
        JsonObject ret = command.jsonExecute();
        ret.addProperty("seq", seq);
        command.getClientSocketConnection().safeWriteLine(ret.toString());
        seq++;
    }
}
