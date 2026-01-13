package net.paishofish49.jsonclientcontroller.mixin.client;

import net.minecraft.entity.player.HungerManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(HungerManager.class)
public interface HungerManagerAccessorMixin {
    @Accessor("foodTickTimer")
    int getFoodTickTimer();

    @Accessor("exhaustion")
    float getExhaustion();
}
