package net.paishofish49.jsonclientcontroller.commands.queryCommands;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import net.minecraft.block.BlockState;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.chunk.Chunk;
import net.paishofish49.jsonclientcontroller.ClientSocketConnection;
import net.paishofish49.jsonclientcontroller.commands.CommandHelpers;
import net.paishofish49.jsonclientcontroller.dataHelpers.ArgumentElement;

public class GetChunk extends QueryCommand {
    public GetChunk(ClientSocketConnection clientSocketConnection, MinecraftClient client, ArgumentElement args, int syn) {
        super(clientSocketConnection, client, args, syn);
    }

    @Override
    protected JsonObject queryExecute() {
        JsonObject ret = new JsonObject();
        CommandHelpers.assertWorld(client);

        ArgumentElement pos = args.get("pos", "array");

        Chunk chunk = client.world.getChunk(pos.easyGet(0, "integer").getAsInt(), pos.easyGet(1, "integer").getAsInt());
        ret.addProperty("height", chunk.getHeight());
        ret.addProperty("width", 16);
        ret.addProperty("minY", chunk.getBottomY());
        ret.add("chunk", pos.args.getAsJsonArray());

        BlockPos first = chunk.getPos().getBlockPos(0, chunk.getBottomY(), 0);
        JsonArray blocks = new JsonArray();
        int startX = first.getX();
        int startY = first.getY();
        int startZ = first.getZ();
        for (int offZ = 0; offZ < 16; offZ++) {
            for (int offY = 0; offY < chunk.getHeight(); offY++) {
                for (int offX = 0; offX < 16; offX++) {
                    BlockPos current = new BlockPos(startX + offX, startY + offY, startZ + offZ);
                    BlockState state = chunk.getBlockState(current);
                    blocks.add(state.getRegistryEntry().getIdAsString());
                }
            }
        }
        ret.add("blocks", blocks);
        return ret;
    }
}
