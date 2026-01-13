package net.paishofish49.jsonclientcontroller.dataHelpers;

import com.google.gson.JsonElement;
import net.paishofish49.jsonclientcontroller.commands.CommandError;

import java.util.ArrayList;

public class ArgumentElement implements BranchChecker {
    public final JsonElement args;
    public final ArrayList<Branch<?>> path;
    public ArgumentElement(JsonElement args, ArrayList<Branch<?>> path) {
        this.args = args;
        this.path = path;
    }

    public ArgumentElement(JsonElement args) {
        this(args, new ArrayList<>());
    }

    public static boolean isCorrectType(String target, JsonElement element) {
        switch (target) {
            case "object": return element.isJsonObject();
            case "array": return element.isJsonArray();
            case "null": return element.isJsonNull();
            case "primitive": return element.isJsonPrimitive();
            case "string": try {element.getAsString();} catch (Exception e) {return false;} break;
            case "integer": try {element.getAsInt();} catch (Exception e) {return false;} break;
            case "long": try {element.getAsLong();} catch (Exception e) {return false;} break;
            case "boolean": try {element.getAsBoolean();} catch (Exception e) {return false;} break;
            case "byte": try {element.getAsByte();} catch (Exception e) {return false;} break;
            case "short": try {element.getAsShort();} catch (Exception e) {return false;} break;
            case "float": try {element.getAsFloat();} catch (Exception e) {return false;} break;
            case "double": try {element.getAsDouble();} catch (Exception e) {return false;} break;
            case "bigInteger": try {element.getAsBigInteger();} catch (Exception e) {return false;} break;
            case "bigDecimal": try {element.getAsBigDecimal();} catch (Exception e) {return false;} break;
            case "number": try {element.getAsNumber();} catch (Exception e) {return false;} break;
            default: return false;
        }
        return true;
    }

    public ArgumentElement get(Branch<?> branch, String type) {
        if (!isCorrectType(branch.containerType(), args)) {
            CommandError error = CommandError.CommandErrorType.WRONG_TYPE_FOR_REQUIRED_ARGUMENT.create();
            error.setDetails("wrong type for " + pathToString());
            throw error;
        }

        JsonElement result;
        if (args.isJsonObject()) {
            if (!args.getAsJsonObject().has(branch.asString())) {
                CommandError error = CommandError.CommandErrorType.MISSING_REQUIRED_ARGUMENT.create();
                error.setDetails("missing element \"" + branch.asString() + "\" at " + pathToString());
                throw error;
            }
            result = args.getAsJsonObject().get(branch.asString());
        } else {
            if (args.getAsJsonArray().size() <= branch.asInt()) {
                CommandError error = CommandError.CommandErrorType.MISSING_REQUIRED_ARGUMENT.create();
                error.setDetails("missing element at index " + branch.asInt() + " at " + pathToString());
                throw error;
            }
            result = args.getAsJsonArray().get(branch.asInt());
        }

        ArrayList<Branch<?>> newPath = new ArrayList<>(path);
        newPath.add(branch);
        ArgumentElement ret = new ArgumentElement(result, newPath);
        if (!isCorrectType(type, result)) {
            CommandError error = CommandError.CommandErrorType.WRONG_TYPE_FOR_REQUIRED_ARGUMENT.create();
            error.setDetails("wrong type for " + ret.pathToString());
            throw error;
        }

        return ret;
    }

    @Override
    public BranchChecker has(Branch<?> branch, String type) {
        if (!isCorrectType(branch.containerType(), args)) {
            return EmptyBranchChecker.INSTANCE;
        }

        JsonElement result;
        if (args.isJsonObject()) {
            if (!args.getAsJsonObject().has(branch.asString())) {
                return EmptyBranchChecker.INSTANCE;
            }
            result = args.getAsJsonObject().get(branch.asString());
        } else {
            if (args.getAsJsonArray().size() <= branch.asInt()) {
                return EmptyBranchChecker.INSTANCE;
            }
            result = args.getAsJsonArray().get(branch.asInt());
        }

        ArrayList<Branch<?>> newPath = new ArrayList<>(path);
        newPath.add(branch);
        ArgumentElement ret = new ArgumentElement(result, newPath);
        if (!isCorrectType(type, result)) {
            return EmptyBranchChecker.INSTANCE;
        }

        return ret;
    }

    @Override
    public boolean hasLast(Branch<?> branch, String type) {
        BranchChecker ret = has(branch, type);
        if (ret == EmptyBranchChecker.INSTANCE) {
            return false;
        }
        return true;
    }

    public static JsonElement staticGet(Branch<?>[] path, String type, JsonElement element) {
        ArgumentElement current = new ArgumentElement(element, new ArrayList<>());
        for (int i = 0; i < path.length; i++) {
            if (i == path.length - 1) {
                return current.get(path[i], type).args;
            }
            current = current.get(path[i], path[i + 1].containerType());
        }
        return null;
    }

    public static boolean staticHas(Branch<?>[] path, String type, JsonElement element) {
        BranchChecker current = new ArgumentElement(element, new ArrayList<>());
        for (int i = 0; i < path.length; i++) {
            if (i == path.length - 1) {
                return current.hasLast(path[i], type);
            }
            current = current.has(path[i], path[i + 1].containerType());
        }
        return false;
    }

    public String pathToString() {
        StringBuilder ret = new StringBuilder();
        for (Branch<?> branch : path) {
            ret.append("/");
            ret.append(branch.toString());
        }
        return ret.toString();
    }

    public JsonElement easyGet(String memberName, String type) {
        return get(Branch.create(memberName), type).args;
    }
    public JsonElement easyGet(Integer index, String type) {
        return get(Branch.create(index), type).args;
    }

    public ArgumentElement get(String memberName, String type) {
        return get(Branch.create(memberName), type);
    }
    public ArgumentElement get(Integer index, String type) {
        return get(Branch.create(index), type);
    }

    public boolean has(String memberName, String type) {
        return hasLast(Branch.create(memberName), type);
    }
    public boolean has(Integer index, String type) {
        return hasLast(Branch.create(index), type);
    }

    public static class Branch <T> {
        T index;
        public static Branch<Integer> create(Integer index) {
            return new Branch<>(index);
        }

        public static Branch<String> create(String memberName) {
            return new Branch<>(memberName);
        }

        private Branch(T index) {
            this.index = index;
        }

        public String asString() {
            if (index instanceof String) {
                return (String) index;
            }
            return null;
        }

        public Integer asInt() {
            if (index instanceof Integer) {
                return (Integer) index;
            }
            return null;
        }

        public String toString() {
            if (index instanceof String) {
                return (String) index;
            } else if (index instanceof Integer) {
                return ((Integer) index).toString();
            }
            return null;
        }

        public String containerType() {
            if (index instanceof String) {
                return "object";
            } else if (index instanceof Integer) {
                return "array";
            }
            return null;
        }
    }

    public static class EmptyBranchChecker implements BranchChecker {
        public static final EmptyBranchChecker INSTANCE = new EmptyBranchChecker();
        private EmptyBranchChecker(){}

        @Override
        public BranchChecker has(Branch<?> branch, String type) {
            return INSTANCE;
        }

        @Override
        public boolean hasLast(Branch<?> branch, String type) {
            return false;
        }
    }
}
