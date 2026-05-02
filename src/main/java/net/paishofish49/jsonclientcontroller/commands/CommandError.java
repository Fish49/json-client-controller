package net.paishofish49.jsonclientcontroller.commands;

public class CommandError extends RuntimeException {
    public final CommandErrorType type;
    public String details;
    public CommandError(String message, CommandErrorType type) {
        super(message);
        this.type = type;
    }

    public void setDetails(String details) {
        this.details = details;
    }

    @Override
    public String getMessage() {
        if (details == null || details.equals("")) {
            return getMessage();
        }
        return getMessage() + "\n" + details;
    }

    public enum CommandErrorType {
        NO_WORLD("no world"),
        NO_NETWORK_HANDLER("no network handler"),
        NO_INTERACTION_MANAGER("no interaction manager"),
        NO_CURRENT_SCREEN("no current screen"),
        ENTITY_DOES_NOT_EXIST("entity does not exist"),
        WRONG_TARGET("wrong target"),
        BLOCK_HAS_NO_BLOCK_ENTITY("block has no block entity"),
        COMMAND_DOES_NOT_EXIST("command does not exist"),
        MISSING_REQUIRED_ARGUMENT("missing required argument"),
        WRONG_TYPE_FOR_REQUIRED_ARGUMENT("wrong type for required argument"),
        CUSTOM("custom error"),
        NO_HIT_TARGET("no hit target"),
        NO_PLAYER("no player"),
        UNSPECIFIED_ENVIRONMENT("unspecified environment"),
        INVALID_ENVIRONMENT("invalid environment"),
        COMMAND_NOT_AVAILABLE_IN_ENVIRONMENT("command not available in environment"),
        INVALID_JSON("invalid json");

        private final String message;
        CommandErrorType(String message) {
            this.message = message;
        }

        public CommandError create() {
            return new CommandError(message, this);
        }

        public static CommandError custom(String message) {
            return new CommandError(message, CUSTOM);
        }
    }
}
