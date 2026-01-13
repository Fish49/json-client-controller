package net.paishofish49.jsonclientcontroller.commands.commandScheduler;

import net.paishofish49.jsonclientcontroller.commands.Command;

public class FrameScheduledCommand extends ScheduledCommand.AbstractFrameScheduledCommand {
    /** on each frame: if 0, run, otherwise decrement. */
    private long frame;
    private boolean shouldDelete = false;
    public final ScheduleType scheduleType;

    public FrameScheduledCommand(Command command, ScheduleType scheduleType, long frame) {
        super(command);
        this.scheduleType = scheduleType;
        this.frame = frame;
    }

    @Override
    public boolean shouldRun(ScheduleType event) {
        System.out.println(frame);
        if (event != scheduleType) {
            return false;
        }
        if (frame <= 0) {
            return true;
        }
        frame--;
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
