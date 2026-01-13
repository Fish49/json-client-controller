package net.paishofish49.jsonclientcontroller.dataHelpers;

import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.JsonOps;
import net.minecraft.component.Component;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.DynamicRegistryManager;
import net.minecraft.registry.RegistryOps;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.screen.slot.Slot;
import net.minecraft.world.World;

public class ItemStackHelpers {
    public static JsonObject itemStackToJson(ItemStack stack, World world) {
        JsonObject ret = new JsonObject();

        ret.addProperty("name", stack.getRegistryEntry().getIdAsString());
        ret.addProperty("count", stack.getCount());
        DynamicRegistryManager regs = world.getRegistryManager(); // or server.getRegistryManager()
        RegistryWrapper.WrapperLookup lookup = RegistryWrapper.WrapperLookup.of(regs.stream());
        RegistryOps<JsonElement> registryOps = RegistryOps.of(JsonOps.INSTANCE, lookup);

        JsonObject comps = new JsonObject();
        for (Component<?> comp : stack.getComponents().stream().toList()) {
            DataResult<JsonElement> encoded = comp.encode(registryOps);
            if (encoded.hasResultOrPartial() && encoded.resultOrPartial().isPresent()){
                comps.add(comp.type().toString(), encoded.resultOrPartial().get());
            } else {
                System.out.println("failed with " + comp.type().toString() + "  :  " + encoded.error().toString());
                comps.add(comp.type().toString(), JsonNull.INSTANCE);
            }
        }

        ret.add("components", comps);
        return ret;
    }

    public static JsonObject slotToJson(Slot slot, int globalIndex, World world) {
        JsonObject ret = itemStackToJson(slot.getStack(), world);
        ret.addProperty("slotGlobalIndex", globalIndex);
        ret.addProperty("slotLocalIndex", slot.getIndex());
        return ret;
    }
}
