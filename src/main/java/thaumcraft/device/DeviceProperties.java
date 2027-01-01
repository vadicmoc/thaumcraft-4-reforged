package thaumcraft.device;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.sounds.BlockSoundSet;
import net.minecraft.world.level.block.sounds.BlockSoundSets;
import thaumcraft.Thaumcraft;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import thaumcraft.registry.ModSounds;

public final class DeviceProperties {
    public static final ResourceKey<BlockSoundSet> AIRY_SOUND = ResourceKey.create(Registries.BLOCK_SOUND_SET, Thaumcraft.id("airy"));
    public static final ResourceKey<BlockSoundSet> CRYSTAL_SOUND = ResourceKey.create(Registries.BLOCK_SOUND_SET, Thaumcraft.id("crystal"));
    public static final ResourceKey<BlockSoundSet> MIRROR_SOUND = ResourceKey.create(Registries.BLOCK_SOUND_SET, Thaumcraft.id("mirror"));

    private DeviceProperties() {
    }

    private static BlockBehaviour.Properties airy(BlockBehaviour.Properties properties) {
        return properties
            .mapColor(MapColor.NONE)
            .noCollision()
            .noOcclusion()
            .sound(AIRY_SOUND)
            .isValidSpawn((state, level, pos, type) -> false)
            .isSuffocating((state, level, pos) -> false)
            .isViewBlocking((state, level, pos, box) -> false);
    }

    public static BlockBehaviour.Properties nitorLight(BlockBehaviour.Properties properties) {
        return airy(properties).instabreak().lightLevel(state -> 15).pushReaction(PushReaction.IMMOVEABLE);
    }

    public static BlockBehaviour.Properties lampLight(BlockBehaviour.Properties properties) {
        return airy(properties).air().replaceable().instabreak().lightLevel(state -> 15).pushReaction(PushReaction.POPPED).noLootTable();
    }

    public static BlockBehaviour.Properties wardingAura(BlockBehaviour.Properties properties) {
        return airy(properties).replaceable().instabreak().pushReaction(PushReaction.IMMOVEABLE).noLootTable();
    }

    public static BlockBehaviour.Properties metalDevice(BlockBehaviour.Properties properties) {
        return properties.mapColor(MapColor.METAL).requiresCorrectToolForDrops().strength(3.0F, 17.0F).sound(BlockSoundSets.METAL).noOcclusion();
    }

    public static BlockBehaviour.Properties woodDevice(BlockBehaviour.Properties properties, float resistance) {
        return properties.mapColor(MapColor.WOOD).instrument(NoteBlockInstrument.BASS).strength(2.5F, resistance).sound(BlockSoundSets.WOOD);
    }

    public static BlockBehaviour.Properties crystal(BlockBehaviour.Properties properties) {
        return properties
            .mapColor(MapColor.QUARTZ)
            .instrument(NoteBlockInstrument.HAT)
            .strength(0.7F, 1.0F)
            .sound(CRYSTAL_SOUND)
            .lightLevel(state -> 7)
            .noOcclusion()
            .isSuffocating((state, level, pos) -> false)
            .isViewBlocking((state, level, pos, box) -> false);
    }
}
