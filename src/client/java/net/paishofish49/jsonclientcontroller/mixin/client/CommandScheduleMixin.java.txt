package net.paishofish49.jsonclientcontroller.mixin.client;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.world.ClientWorld;
import net.paishofish49.jsonclientcontroller.ServerContext;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(MinecraftClient.class)
public class CommandScheduleMixin {
    @Shadow @Nullable public ClientWorld world;

    @Inject(method = "tick", at = @At("HEAD"))
    private void onTickBegin(CallbackInfo ci) {
        if (this.world != null) {
            ServerContext.COMMAND_SCHEDULER.tickBegin(this.world.getTime());
        }
    }

    @Inject(method = "tick", at = @At("TAIL"))
    private void onTickEnd(CallbackInfo ci) {
        if (this.world != null) {
            ServerContext.COMMAND_SCHEDULER.tickEnd(this.world.getTime());
        }
    }

    @Inject(method = "render", at = @At("HEAD"))
    private void onFrameBegin(CallbackInfo ci) {
        if (this.world != null) {
            ServerContext.COMMAND_SCHEDULER.frameBegin();
        }
    }

    @Inject(method = "render", at = @At("TAIL"))
    private void onFrameEnd(CallbackInfo ci) {
        if (this.world != null) {
            ServerContext.COMMAND_SCHEDULER.frameEnd();
        }
    }
}
