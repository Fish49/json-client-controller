package net.paishofish49.jsonclientcontroller.commands.queryCommands;

import com.google.gson.JsonObject;
import net.minecraft.block.BlockState;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.BlockPos;
import net.paishofish49.jsonclientcontroller.ClientSocketConnection;
import net.paishofish49.jsonclientcontroller.dataHelpers.ArgumentElement;
import net.paishofish49.jsonclientcontroller.dataHelpers.BlockStateHelpers;

public class GetBlockAtPosition extends QueryCommand {
    public GetBlockAtPosition(ClientSocketConnection clientSocketConnection, MinecraftClient client, ArgumentElement args, int syn) {
        super(clientSocketConnection, client, args, syn);
    }

    @Override
    protected JsonObject queryExecute() {
        JsonObject ret = new JsonObject();
        ArgumentElement pos = args.get("pos", "array");
        BlockPos blockPos = new BlockPos(pos.easyGet(0, "integer").getAsInt(), pos.easyGet(1, "integer").getAsInt(), pos.easyGet(2, "integer").getAsInt());
        BlockState blockState = client.world.getBlockState(blockPos);
        ret.add("block", BlockStateHelpers.allBlockDataToJson(blockState, blockPos));
        return ret;
    }
}
