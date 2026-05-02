package net.paishofish49.jsonclientcontroller.dataHelpers;

import com.google.gson.*;

public class ArgumentElement {
    private JsonElement element;
    public static ArgumentElement NULL = new ArgumentElement(JsonNull.INSTANCE);

    public ArgumentElement(String element) {
        this.element = JsonParser.parseString(element);
    }

    public ArgumentElement(JsonElement element) {
        this.element = element;
    }

    public ArgumentElement getOrDefault(String key, ArgumentElement def) {
        if (!element.isJsonObject()) {
            return def;
        }
        if (!((JsonObject)element).has(key)) {
            return def;
        }
        return new ArgumentElement(((JsonObject)element).get(key));
    }

    public ArgumentElement getOrNull(String key) {
        if (!element.isJsonObject()) {
            return NULL;
        }
        if (!((JsonObject)element).has(key)) {
            return NULL;
        }
        return new ArgumentElement(((JsonObject)element).get(key));
    }

    public int resolveAsIntOrDefault(int def) {
        try {
            return element.getAsInt();
        } catch (UnsupportedOperationException | NumberFormatException | IllegalStateException e) {
            return def;
        }
    }

    public String resolveAsStringOrDefault(String def) {
        if (!element.isJsonPrimitive()) {
            return def;
        }
        if (!((JsonPrimitive) element).isString()) {
            return def;
        }
        try {
            return element.getAsString();
        } catch (UnsupportedOperationException | IllegalStateException e) {
            return def;
        }
    }

    public String resolveAsStringOrNull() {
        if (!element.isJsonPrimitive()) {
            return null;
        }
        if (!((JsonPrimitive) element).isString()) {
            return null;
        }
        try {
            return element.getAsString();
        } catch (UnsupportedOperationException | IllegalStateException e) {
            return null;
        }
    }

    public boolean exists() {
        return this != NULL;
    }
}
