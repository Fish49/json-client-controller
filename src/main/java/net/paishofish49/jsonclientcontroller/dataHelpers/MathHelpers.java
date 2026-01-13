package net.paishofish49.jsonclientcontroller.dataHelpers;

import com.google.gson.JsonArray;
import net.minecraft.util.Uuids;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Vec3i;

import java.util.UUID;

import static java.lang.Math.*;

public class MathHelpers {
    public static double realMod(double x, double y) {
        return ((x % y) + y) % y;
    }
    public static float realMod(float x, float y) {
        return ((x % y) + y) % y;
    }

    public static float normalizeYaw(float x) {
        float result = -(realMod((-x + 180), 360) - 180);
        return result;
    }

    public static float normalizePitch(float x) {
        return clamp(x, -90, 90);
    }

    public static JsonArray positionToJson(double x, double y, double z) {
        JsonArray ret = new JsonArray();
        ret.add(x); ret.add(y); ret.add(z);
        return ret;
    }

    public static JsonArray positionToJson(Vec3d position) {return positionToJson(position.x, position.y, position.z);}

    public static JsonArray blockPositionToJson(int x, int y, int z) {
        JsonArray ret = new JsonArray();
        ret.add(x); ret.add(y); ret.add(z);
        return ret;
    }

    public static JsonArray blockPositionToJson(Vec3i position) {return blockPositionToJson(position.getX(), position.getY(), position.getZ());}

    public static JsonArray blockPositionToJson(BlockPos position) {return blockPositionToJson(position.getX(), position.getY(), position.getZ());}

    public static UUID uuidFromJsonArray(ArgumentElement uuid) {
        int[] uuidInts = new int[4];
        for (int i = 0; i < 4; i++) {
            uuidInts[i] = uuid.easyGet(i, "integer").getAsInt();
        }
        return Uuids.toUuid(uuidInts);
    }

    public static JsonArray jsonArrayFromUUID(UUID uuid) {
        JsonArray jsonArray = new JsonArray();
        int[] uuidInts = Uuids.toIntArray(uuid);
        for (int i : uuidInts) {
            jsonArray.add(i);
        }
        return jsonArray;
    }

    public static Vec3d jsonToPosition(ArgumentElement array) {
        return new Vec3d(array.easyGet(0, "double").getAsDouble(), array.easyGet(1, "double").getAsDouble(), array.easyGet(2, "double").getAsDouble());
    }
}
