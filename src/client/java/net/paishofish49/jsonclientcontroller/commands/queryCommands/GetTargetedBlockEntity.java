package net.paishofish49.jsonclientcontroller.commands.queryCommands;

import com.google.gson.JsonObject;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.BlockPos;
import net.paishofish49.jsonclientcontroller.ClientSocketConnection;
import net.paishofish49.jsonclientcontroller.commands.CommandError;
import net.paishofish49.jsonclientcontroller.commands.CommandHelpers;
import net.paishofish49.jsonclientcontroller.dataHelpers.ArgumentElement;
import net.paishofish49.jsonclientcontroller.dataHelpers.BlockEntityHelpers;

public class GetTargetedBlockEntity extends QueryCommand {
    public GetTargetedBlockEntity(ClientSocketConnection clientSocketConnection, MinecraftClient client, ArgumentElement args, int syn) {
        super(clientSocketConnection, client, args, syn);
    }

    protected JsonObject queryExecute() {
        CommandHelpers.assertPlayer(client);
        CommandHelpers.assertWorld(client);

        HitResult hit = client.crosshairTarget;
        if (!(hit instanceof BlockHitResult)) {
            throw CommandError.CommandErrorType.WRONG_TARGET.create();
        }
        BlockPos bp = ((BlockHitResult) hit).getBlockPos();
        if (!client.world.getBlockState(bp).hasBlockEntity()) {
            throw CommandError.CommandErrorType.BLOCK_HAS_NO_BLOCK_ENTITY.create();
        }
        BlockEntity be = client.world.getBlockEntity(bp);

        JsonObject ret = new JsonObject();
        ret.add("blockEntity", BlockEntityHelpers.blockEntityToJson(be, client));

        return ret;
    }
}
