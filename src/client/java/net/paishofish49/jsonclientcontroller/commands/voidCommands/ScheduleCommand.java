package net.paishofish49.jsonclientcontroller.commands.voidCommands;

import net.minecraft.client.MinecraftClient;
import net.paishofish49.jsonclientcontroller.ClientSocketConnection;
import net.paishofish49.jsonclientcontroller.ServerContext;
import net.paishofish49.jsonclientcontroller.commands.Command;
import net.paishofish49.jsonclientcontroller.commands.CommandHelpers;
import net.paishofish49.jsonclientcontroller.commands.commandScheduler.*;
import net.paishofish49.jsonclientcontroller.dataHelpers.ArgumentElement;

public class ScheduleCommand {
    public static class ScheduleTickCommand extends VoidCommand{
        public ScheduleTickCommand(ClientSocketConnection clientSocketConnection, MinecraftClient client, ArgumentElement args, int syn) {
            super(clientSocketConnection, client, args, syn);
        }

        @Override
        protected void voidExecute() {
            ArgumentElement a = new ArgumentElement(args.easyGet("target", "object").getAsJsonObject());
            long tick = args.easyGet("tick", "long").getAsLong();
            boolean relative = args.has("relative", "boolean") && args.easyGet("relative", "boolean").getAsBoolean();
            ScheduledCommand.ScheduleType s = args.easyGet("when", "string").getAsString().equals("end")?
                    ScheduledCommand.ScheduleType.END : ScheduledCommand.ScheduleType.BEGIN;

            Command c = ServerContext.REGISTRY.getCommand(a, clientSocketConnection, client);
            TickScheduledCommand sc;
            if (relative) {
                CommandHelpers.assertWorld(client);
                sc = new TickScheduledCommand(c, s, client.world.getTime() + tick);
            } else {
                sc = new TickScheduledCommand(c, s, tick);
            }
            ServerContext.COMMAND_SCHEDULER.schedule(sc);
        }
    }

    public static class ScheduleTickRecurringCommand extends VoidCommand{
        public ScheduleTickRecurringCommand(ClientSocketConnection clientSocketConnection, MinecraftClient client, ArgumentElement args, int syn) {
            super(clientSocketConnection, client, args, syn);
        }

        @Override
        protected void voidExecute() {
            ArgumentElement a = new ArgumentElement(args.easyGet("target", "object").getAsJsonObject());
            long tickBegin = args.easyGet("tickBegin", "long").getAsLong();
            long tickEnd = args.easyGet("tickEnd", "long").getAsLong();
            boolean relative = args.has("relative", "boolean") && args.easyGet("relative", "boolean").getAsBoolean();
            ScheduledCommand.ScheduleType s = args.easyGet("when", "string").getAsString().equals("end")?
                    ScheduledCommand.ScheduleType.END : ScheduledCommand.ScheduleType.BEGIN;

            Command c = ServerContext.REGISTRY.getCommand(a, clientSocketConnection, client);
            TickRecurringScheduledCommand sc;
            if (relative) {
                CommandHelpers.assertWorld(client);
                long time = client.world.getTime();
                sc = new TickRecurringScheduledCommand(c, s, time + tickBegin, time + tickEnd);
            } else {
                sc = new TickRecurringScheduledCommand(c, s, tickBegin, tickEnd);
            }
            ServerContext.COMMAND_SCHEDULER.schedule(sc);
        }
    }

    public static class ScheduleFrameCommand extends VoidCommand{
        public ScheduleFrameCommand(ClientSocketConnection clientSocketConnection, MinecraftClient client, ArgumentElement args, int syn) {
            super(clientSocketConnection, client, args, syn);
        }

        @Override
        protected void voidExecute() {
            ArgumentElement a = new ArgumentElement(args.easyGet("target", "object").getAsJsonObject());
            long frame = args.easyGet("frame", "long").getAsLong();
            ScheduledCommand.ScheduleType s = args.easyGet("when", "string").getAsString().equals("end")?
                    ScheduledCommand.ScheduleType.END : ScheduledCommand.ScheduleType.BEGIN;

            Command c = ServerContext.REGISTRY.getCommand(a, clientSocketConnection, client);
            ServerContext.COMMAND_SCHEDULER.schedule(new FrameScheduledCommand(c, s, frame));
        }
    }

    public static class ScheduleFrameRecurringCommand extends VoidCommand{
        public ScheduleFrameRecurringCommand(ClientSocketConnection clientSocketConnection, MinecraftClient client, ArgumentElement args, int syn) {
            super(clientSocketConnection, client, args, syn);
        }

        @Override
        protected void voidExecute() {
            ArgumentElement a = new ArgumentElement(args.easyGet("target", "object").getAsJsonObject());
            long frameBegin = args.easyGet("frameBegin", "long").getAsLong();
            long frameEnd = args.easyGet("frameEnd", "long").getAsLong();
            ScheduledCommand.ScheduleType s = args.easyGet("when", "string").getAsString().equals("end")?
                    ScheduledCommand.ScheduleType.END : ScheduledCommand.ScheduleType.BEGIN;

            Command c = ServerContext.REGISTRY.getCommand(a, clientSocketConnection, client);
            ServerContext.COMMAND_SCHEDULER.schedule(new FrameRecurringScheduledCommand(c, s, frameBegin, frameEnd));
        }
    }
}
