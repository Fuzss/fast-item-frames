package fuzs.fastitemframes.common.init;

import fuzs.fastitemframes.common.FastItemFrames;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

public class ModTags {
    public static class Blocks {
        public static final TagKey<Block> ITEM_FRAMES_BLOCK_TAG = register("item_frames");

        private static TagKey<Block> register(String name) {
            return TagKey.create(Registries.BLOCK, FastItemFrames.id(name));
        }
    }

    public static class Items {
        public static final TagKey<Item> APPLIES_WAX_ITEM_TAG = register("applies_wax");

        private static TagKey<Item> register(String name) {
            return TagKey.create(Registries.ITEM, FastItemFrames.id(name));
        }
    }

    public static class EntityTypes {
        public static final TagKey<EntityType<?>> ITEM_FRAMES_ENTITY_TYPE_TAG = register("item_frames");

        private static TagKey<EntityType<?>> register(String name) {
            return TagKey.create(Registries.ENTITY_TYPE, FastItemFrames.id(name));
        }
    }
}
