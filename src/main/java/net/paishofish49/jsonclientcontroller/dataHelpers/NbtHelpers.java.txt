package net.paishofish49.jsonclientcontroller.dataHelpers;

import com.google.gson.*;
import net.minecraft.nbt.*;

import java.util.Optional;

public class NbtHelpers {
    public static JsonElement nbtToJson(NbtElement nbt) {
        switch (nbt.getType()) {
            case (NbtByte.BYTE_TYPE): {
                return nbt.asByte().isPresent()? new JsonPrimitive(nbt.asByte().get()) : JsonNull.INSTANCE;
            }
            case (NbtShort.SHORT_TYPE): {
                return nbt.asShort().isPresent()? new JsonPrimitive(nbt.asShort().get()) : JsonNull.INSTANCE;
            }
            case (NbtShort.INT_TYPE): {
                return nbt.asInt().isPresent()? new JsonPrimitive(nbt.asInt().get()) : JsonNull.INSTANCE;
            }
            case (NbtShort.LONG_TYPE): {
                return nbt.asLong().isPresent()? new JsonPrimitive(nbt.asLong().get()) : JsonNull.INSTANCE;
            }
            case (NbtShort.FLOAT_TYPE): {
                return nbt.asFloat().isPresent()? new JsonPrimitive(nbt.asFloat().get()) : JsonNull.INSTANCE;
            }
            case (NbtShort.DOUBLE_TYPE): {
                return nbt.asDouble().isPresent()? new JsonPrimitive(nbt.asDouble().get()) : JsonNull.INSTANCE;
            }
            case (NbtShort.STRING_TYPE): {
                return nbt.asString().isPresent()? new JsonPrimitive(nbt.asString().get()) : JsonNull.INSTANCE;
            }
            case (NbtShort.LIST_TYPE): {
                Optional<NbtList> optionalList = nbt.asNbtList();
                if (optionalList.isEmpty()) {
                    return JsonNull.INSTANCE;
                }
                NbtList list = optionalList.get();

                JsonArray array = new JsonArray();
                for (int i = 0; i < list.size(); i++) {
                    array.add(nbtToJson(list.method_10534(i)));
                }
                return array;
            }
            case (NbtShort.COMPOUND_TYPE): {
                Optional<NbtCompound> optionalCompound = nbt.asCompound();
                if (optionalCompound.isEmpty()) {
                    return JsonNull.INSTANCE;
                }
                NbtCompound compound = optionalCompound.get();

                JsonObject object = new JsonObject();
                for (String key : compound.getKeys()){
                    object.add(key, nbtToJson(compound.get(key)));
                }
                return object;
            }
            case (NbtShort.BYTE_ARRAY_TYPE): {
                Optional<byte[]> optionalList = nbt.asByteArray();
                if (optionalList.isEmpty()) {
                    return JsonNull.INSTANCE;
                }
                byte[] list = optionalList.get();

                JsonArray array = new JsonArray();
                for (byte x : list) {
                    array.add(x);
                }
                return array;
            }
            case (NbtShort.INT_ARRAY_TYPE): {
                Optional<int[]> optionalList = nbt.asIntArray();
                if (optionalList.isEmpty()) {
                    return JsonNull.INSTANCE;
                }
                int[] list = optionalList.get();

                JsonArray array = new JsonArray();
                for (int x : list) {
                    array.add(x);
                }
                return array;
            }
            case (NbtShort.LONG_ARRAY_TYPE): {
                Optional<long[]> optionalList = nbt.asLongArray();
                if (optionalList.isEmpty()) {
                    return JsonNull.INSTANCE;
                }
                long[] list = optionalList.get();

                JsonArray array = new JsonArray();
                for (long x : list) {
                    array.add(x);
                }
                return array;
            }
            default: {
                return JsonNull.INSTANCE;
            }
        }
    }
}
