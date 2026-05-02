package net.paishofish49.jsonclientcontroller.dataHelpers;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import net.minecraft.block.Block;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.state.property.Property;
import net.minecraft.block.BlockState;
import net.minecraft.util.math.BlockPos;

import java.util.List;

public class BlockStateHelpers {
    public static JsonObject blockPropertiesToJson(BlockState state) {
        JsonObject ret = new JsonObject();

        for (Property<?> property : state.getProperties()) {
            String key = property.getName();
            Comparable<?> value = state.get(property);

            if (value instanceof Boolean){
                ret.addProperty(key, (Boolean) value);
            } else if (value instanceof Number) {
                ret.addProperty(key, (Number) value);
            } else {
                ret.addProperty(key, value.toString());
            }
        }

        return ret;
    }

    public static JsonArray blockTagsToJson(BlockState state) {
        List<TagKey<Block>> tags = state.streamTags().toList();
        JsonArray ret = new JsonArray();
        for (TagKey<Block> tag : tags) {
            ret.add(tag.id().toString());
        }
        return ret;
    }

    public static JsonObject allBlockDataToJson(BlockState state, BlockPos pos) {
        JsonObject ret = new JsonObject();
        ret.addProperty("name", state.getRegistryEntry().getIdAsString());

        ret.add("pos", MathHelpers.blockPositionToJson(pos));

        ret.add("properties", blockPropertiesToJson(state));
        ret.add("tags", blockTagsToJson(state));

        return ret;
    }
}
