package fuzs.fastitemframes.common.init;

import fuzs.fastitemframes.common.FastItemFrames;
import fuzs.fastitemframes.common.world.level.block.ItemFrameBlock;
import fuzs.fastitemframes.common.world.level.block.entity.ItemFrameBlockEntity;
import fuzs.puzzleslib.common.api.attachment.v4.DataAttachmentRegistry;
import fuzs.puzzleslib.common.api.attachment.v4.DataAttachmentType;
import fuzs.puzzleslib.common.api.init.v4.registrar.RegistryManager;
import fuzs.puzzleslib.common.api.network.v4.PlayerSet;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.Unit;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.DyedItemColor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.sounds.BlockSoundSet;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;

import java.util.Set;

public class ModRegistry {
    public static final ResourceKey<BlockSoundSet> ITEM_FRAME_SOUND_TYPE = ResourceKey.create(Registries.BLOCK_SOUND_SET,
            FastItemFrames.id("item_frame"));
    public static final ResourceKey<BlockSoundSet> GLOW_ITEM_FRAME_SOUND_TYPE = ResourceKey.create(Registries.BLOCK_SOUND_SET,
            FastItemFrames.id("glow_item_frame"));

    static final RegistryManager REGISTRIES = RegistryManager.from(FastItemFrames.MOD_ID);
    public static final Holder.Reference<Block> ITEM_FRAME_BLOCK = REGISTRIES.registerBlock("item_frame",
            (BlockBehaviour.Properties properties) -> new ItemFrameBlock(Items.ITEM_FRAME, properties),
            () -> itemFrameProperties(Items.ITEM_FRAME, ITEM_FRAME_SOUND_TYPE));
    public static final Holder.Reference<Block> GLOW_ITEM_FRAME_BLOCK = REGISTRIES.registerBlock("glow_item_frame",
            (BlockBehaviour.Properties properties) -> new ItemFrameBlock(Items.GLOW_ITEM_FRAME, properties),
            () -> itemFrameProperties(Items.GLOW_ITEM_FRAME, GLOW_ITEM_FRAME_SOUND_TYPE));
    public static final Holder.Reference<BlockEntityType<ItemFrameBlockEntity>> ITEM_FRAME_BLOCK_ENTITY = REGISTRIES.registerBlockEntityType(
            "item_frame",
            ItemFrameBlockEntity::new,
            () -> Set.of(ITEM_FRAME_BLOCK.value(), GLOW_ITEM_FRAME_BLOCK.value()));

    public static final DataAttachmentType<Entity, DyedItemColor> ITEM_FRAME_COLOR_ATTACHMENT_TYPE = DataAttachmentRegistry.<DyedItemColor>entityBuilder()
            .persistent(DyedItemColor.CODEC)
            .networkSynchronized(DyedItemColor.STREAM_CODEC, PlayerSet::nearEntity)
            .build(FastItemFrames.id("item_frame_color"));
    public static final DataAttachmentType<Entity, Unit> WAXED_ITEM_FRAME_ATTACHMENT_TYPE = DataAttachmentRegistry.<Unit>entityBuilder()
            .persistent(Unit.CODEC)
            .networkSynchronized(Unit.STREAM_CODEC, PlayerSet::nearEntity)
            .build(FastItemFrames.id("waxed_item_frame"));

    public static void bootstrap() {
        // NO-OP
    }

    private static BlockBehaviour.Properties itemFrameProperties(Item item, ResourceKey<BlockSoundSet> soundType) {
        return BlockBehaviour.Properties.of()
                .mapColor(MapColor.SAND)
                .forceSolidOn()
                .instrument(NoteBlockInstrument.BASS)
                .noCollision()
                .strength(1.0F)
                .ignitedByLava()
                .instabreak()
                .pushReaction(PushReaction.POPPED)
                .sound(soundType)
                .overrideDescription(item.getDescriptionId());
    }
}
