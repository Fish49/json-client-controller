package net.paishofish49.jsonclientcontroller.dataHelpers;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.*;
import net.minecraft.registry.DynamicRegistryManager;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.util.ErrorReporter;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;

public class EntityHelpers {
    public static JsonObject entityToJson(Entity entity, MinecraftClient client) {
        System.out.println("entityToJson");
        DynamicRegistryManager regs = client.world.getRegistryManager();
        RegistryWrapper.WrapperLookup lookup = RegistryWrapper.WrapperLookup.of(regs.stream());
        JsonWriteView writeView = JsonWriteView.create(new ErrorReporter.Impl(), lookup);
        entity.writeData(writeView);

        JsonObject ret = writeView.getJson();
        ret.addProperty("id", EntityType.getId(entity.getType()).toString());
        ret.add("hitbox", dimensionsToJson(entity.getDimensions(entity.getPose()), entity.getPos()));
        ret.add("eyePos", MathHelpers.positionToJson(entity.getEyePos()));
        return ret;
    }

    public static JsonObject dimensionsToJson(EntityDimensions dimensions, Vec3d position) {
        JsonObject ret = new JsonObject();
        Box box = dimensions.getBoxAt(position);
        JsonObject boxJson = new JsonObject();

        JsonArray min = new JsonArray(); min.add(box.minX); min.add(box.minY); min.add(box.minZ);
        JsonArray max = new JsonArray(); max.add(box.maxX); max.add(box.maxY); max.add(box.maxZ);
        boxJson.add("min", min); boxJson.add("min", min);

        ret.add("box", boxJson);
        ret.addProperty("width", dimensions.width());
        ret.addProperty("height", dimensions.height());
        ret.addProperty("eyeHeight", dimensions.eyeHeight());
        ret.addProperty("fixed", dimensions.fixed());

        return ret;
    }

    public static JsonObject playerToJson(AbstractClientPlayerEntity player, MinecraftClient client) {
        JsonObject ret = entityToJson(player, client);
        ret.addProperty("username", player.getName().getString());
        return ret;
    }
}
