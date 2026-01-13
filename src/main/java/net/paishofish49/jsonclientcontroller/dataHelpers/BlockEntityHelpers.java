package net.paishofish49.jsonclientcontroller.dataHelpers;

import com.google.gson.JsonObject;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.client.MinecraftClient;
import net.minecraft.registry.DynamicRegistryManager;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.util.ErrorReporter;

public class BlockEntityHelpers {
    public static JsonObject blockEntityToJson(BlockEntity blockEntity, MinecraftClient client) {
        DynamicRegistryManager regs = client.world.getRegistryManager(); // or server.getRegistryManager()
        RegistryWrapper.WrapperLookup lookup = RegistryWrapper.WrapperLookup.of(regs.stream());
        JsonWriteView writeView = JsonWriteView.create(new ErrorReporter.Impl(), lookup);
        blockEntity.writeFullData(writeView);

        return writeView.getJson();
    }
}
