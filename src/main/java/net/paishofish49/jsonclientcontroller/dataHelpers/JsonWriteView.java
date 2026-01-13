package net.paishofish49.jsonclientcontroller.dataHelpers;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.mojang.serialization.*;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.storage.WriteView;
import net.minecraft.util.ErrorReporter;
import org.jetbrains.annotations.Nullable;

public class JsonWriteView implements WriteView {
    private final ErrorReporter reporter;
    private final DynamicOps<JsonElement> ops;
    private final JsonObject jsonObject;

    JsonWriteView(ErrorReporter reporter, DynamicOps<JsonElement> ops, JsonObject jsonObject) {
        this.reporter = reporter;
        this.ops = ops;
        this.jsonObject = jsonObject;
    }

    public static JsonWriteView create(ErrorReporter reporter, RegistryWrapper.WrapperLookup registries) {
        return new JsonWriteView(reporter, registries.getOps(JsonOps.INSTANCE), new JsonObject());
    }

    public static JsonWriteView create(ErrorReporter reporter) {
        return new JsonWriteView(reporter, JsonOps.INSTANCE, new JsonObject());
    }

    @Override
    public <T> void put(String key, Codec<T> codec, T value) {
        switch (codec.encodeStart(this.ops, value)) {
            case DataResult.Success<JsonElement> success:
                this.jsonObject.add(key, success.value());
                break;
            case DataResult.Error<JsonElement> error:
                this.reporter.report(new JsonWriteView.EncodeFieldError(key, value, error));
                error.partialValue().ifPresent(partialValue -> this.jsonObject.add(key, partialValue));
                break;
            default:
                throw new MatchException(null, null);
        }
    }

    @Override
    public <T> void putNullable(String key, Codec<T> codec, @Nullable T value) {
        if (value != null) {
            this.put(key, codec, value);
        }
    }

    @Override
    public <T> void put(MapCodec<T> codec, T value) {
        switch (codec.encoder().encodeStart(this.ops, value)) {
            case DataResult.Success<JsonElement> success:
                copyFrom(this.jsonObject, (JsonObject) success.value());
                break;
            case DataResult.Error<JsonElement> error:
                this.reporter.report(new JsonWriteView.MergeError(value, error));
                error.partialValue().ifPresent(partialValue -> copyFrom(this.jsonObject, (JsonObject)partialValue));
                break;
            default:
                throw new MatchException(null, null);
        }
    }

    public JsonObject copyFrom(JsonObject original, JsonObject source) {
        for (String string : source.keySet()) {
            JsonElement jsonElement = source.get(string);
            if (jsonElement instanceof JsonObject jsonObject && original.get(string) instanceof JsonObject jsonObject2) {
                original.add(string, copyFrom(jsonObject2, jsonObject));
            } else {
                original.add(string, jsonElement.deepCopy());
            }
        }

        return original;
    }

    @Override
    public void putBoolean(String key, boolean value) {
        this.jsonObject.addProperty(key, value);
    }

    @Override
    public void putByte(String key, byte value) {
        this.jsonObject.addProperty(key, value);
    }

    @Override
    public void putShort(String key, short value) {
        this.jsonObject.addProperty(key, value);
    }

    @Override
    public void putInt(String key, int value) {
        this.jsonObject.addProperty(key, value);
    }

    @Override
    public void putLong(String key, long value) {
        this.jsonObject.addProperty(key, value);
    }

    @Override
    public void putFloat(String key, float value) {
        this.jsonObject.addProperty(key, value);
    }

    @Override
    public void putDouble(String key, double value) {
        this.jsonObject.addProperty(key, value);
    }

    @Override
    public void putString(String key, String value) {
        this.jsonObject.addProperty(key, value);
    }

    @Override
    public void putIntArray(String key, int[] value) {
        JsonArray arr = new JsonArray();
        for (int i : value) {
            arr.add(i);
        }
        this.jsonObject.add(key, arr);
    }

    private ErrorReporter makeChildReporter(String key) {
        return this.reporter.makeChild(new ErrorReporter.MapElementContext(key));
    }

    @Override
    public WriteView get(String key) {
        JsonObject jsonObject = new JsonObject();
        this.jsonObject.add(key, jsonObject);
        return new JsonWriteView(this.makeChildReporter(key), this.ops, jsonObject);
    }

    @Override
    public WriteView.ListView getList(String key) {
        JsonArray jsonList = new JsonArray();
        this.jsonObject.add(key, jsonList);
        return new JsonWriteView.JsonListView(key, this.reporter, this.ops, jsonList);
    }

    @Override
    public <T> WriteView.ListAppender<T> getListAppender(String key, Codec<T> codec) {
        JsonArray jsonList = new JsonArray();
        this.jsonObject.add(key, jsonList);
        return new JsonWriteView.JsonListAppender<>(this.reporter, key, this.ops, codec, jsonList);
    }

    @Override
    public void remove(String key) {
        this.jsonObject.remove(key);
    }

    @Override
    public boolean isEmpty() {
        return this.jsonObject.isEmpty();
    }

    public JsonObject getJson() {
        return this.jsonObject;
    }

    public record AppendToListError(String name, Object value, DataResult.Error<?> error) implements ErrorReporter.Error {
        @Override
        public String getMessage() {
            return "Failed to append value '" + this.value + "' to list '" + this.name + "': " + this.error.message();
        }
    }

    public record EncodeFieldError(String name, Object value, DataResult.Error<?> error) implements ErrorReporter.Error {
        @Override
        public String getMessage() {
            return "Failed to encode value '" + this.value + "' to field '" + this.name + "': " + this.error.message();
        }
    }

    public record MergeError(Object value, DataResult.Error<?> error) implements ErrorReporter.Error {
        @Override
        public String getMessage() {
            return "Failed to merge value '" + this.value + "' to an object: " + this.error.message();
        }
    }

    static class JsonListAppender<T> implements WriteView.ListAppender<T> {
        private final ErrorReporter reporter;
        private final String key;
        private final DynamicOps<JsonElement> ops;
        private final Codec<T> codec;
        private final JsonArray list;

        JsonListAppender(ErrorReporter reporter, String key, DynamicOps<JsonElement> ops, Codec<T> codec, JsonArray list) {
            this.reporter = reporter;
            this.key = key;
            this.ops = ops;
            this.codec = codec;
            this.list = list;
        }

        @Override
        public void add(T value) {
            switch (this.codec.encodeStart(this.ops, value)) {
                case DataResult.Success<JsonElement> success:
                    this.list.add(success.value());
                    break;
                case DataResult.Error<JsonElement> error:
                    this.reporter.report(new JsonWriteView.AppendToListError(this.key, value, error));
                    error.partialValue().ifPresent(this.list::add);
                    break;
                default:
                    throw new MatchException(null, null);
            }
        }

        @Override
        public boolean isEmpty() {
            return this.list.isEmpty();
        }
    }

    static class JsonListView implements WriteView.ListView {
        private final String key;
        private final ErrorReporter reporter;
        private final DynamicOps<JsonElement> ops;
        private final JsonArray list;

        JsonListView(String key, ErrorReporter reporter, DynamicOps<JsonElement> ops, JsonArray list) {
            this.key = key;
            this.reporter = reporter;
            this.ops = ops;
            this.list = list;
        }

        @Override
        public WriteView add() {
            int i = this.list.size();
            JsonObject jsonObject = new JsonObject();
            this.list.add(jsonObject);
            return new JsonWriteView(this.reporter.makeChild(new ErrorReporter.NamedListElementContext(this.key, i)), this.ops, jsonObject);
        }

        @Override
        public void removeLast() {
            this.list.remove(this.list.size() - 1);
        }

        @Override
        public boolean isEmpty() {
            return this.list.isEmpty();
        }
    }
}
