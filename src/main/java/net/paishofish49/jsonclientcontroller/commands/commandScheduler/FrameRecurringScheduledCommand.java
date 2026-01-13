package net.paishofish49.jsonclientcontroller.commands.commandScheduler;

import com.google.gson.JsonObject;
import net.paishofish49.jsonclientcontroller.commands.Command;

public class FrameRecurringScheduledCommand extends ScheduledCommand.AbstractFrameScheduledCommand {
    /** runs if 0 or less. decrementation happens after checking. */
    private long frameBegin;
    /** stops running and marks for deletion if 0. If negative, never stop. */
    private long frameEnd;
    private boolean shouldDelete = false;
    public final ScheduleType scheduleType;
    private int seq = 0;

    public FrameRecurringScheduledCommand(Command command, ScheduleType scheduleType, long frameBegin, long frameEnd) {
        super(command);
        this.scheduleType = scheduleType;
        this.frameBegin = frameBegin;
        this.frameEnd = frameEnd;
    }

    @Override
    public boolean shouldRun(ScheduleType event) {
        System.out.println(frameEnd);
        if (event != scheduleType) {
            return false;
        }
        boolean isAfterStart = (frameBegin <= 0);
        boolean isBeforeEnd = (frameEnd != 0);

        shouldDelete = !isBeforeEnd;

        frameBegin--;
        frameEnd--;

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
