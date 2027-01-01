package thaumcraft.registry;

import thaumcraft.platform.registry.RegistryEntry;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.sounds.BlockSoundSets;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityTypeBuilder;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.material.MapColor;
import thaumcraft.Thaumcraft;
import thaumcraft.eldritch.EldritchBlock;
import thaumcraft.eldritch.EldritchBlockEntity;
import thaumcraft.eldritch.EldritchNothingBlock;
import thaumcraft.eldritch.EldritchPortalBlock;
import thaumcraft.eldritch.EldritchPortalBlockEntity;
import thaumcraft.eldritch.EldritchObjectItem;
import thaumcraft.eldritch.EldritchNothingBlockEntity;

public final class EldritchContent {

    public static final RegistryEntry<EldritchBlock> ELDRITCH_ALTAR = block("eldritch_altar", 0, 50.0F);
    public static final RegistryEntry<EldritchBlock> ELDRITCH_OBELISK = block("eldritch_obelisk", 1, 50.0F);
    public static final RegistryEntry<EldritchBlock> ELDRITCH_CAPSTONE = block("eldritch_capstone", 3, 50.0F);
    public static final RegistryEntry<EldritchBlock> GLOWING_CRUSTED_STONE = block("glowing_crusted_stone", 4, 2.0F);
    public static final RegistryEntry<EldritchBlock> GLYPHED_STONE = block("glyphed_stone", 5, 2.0F);
    public static final RegistryEntry<EldritchBlock> ANCIENT_DOORWAY = block("ancient_doorway", 7, -1.0F);
    public static final RegistryEntry<EldritchBlock> ANCIENT_LOCKING_MECHANISM = block("ancient_locking_mechanism", 8, -1.0F);
    public static final RegistryEntry<EldritchBlock> CRUSTED_OPENING = block("crusted_opening", 9, 15.0F);
    public static final RegistryEntry<EldritchBlock> RUNED_STONE = block("runed_stone", 10, 15.0F);
    public static final RegistryEntry<EldritchPortalBlock> ELDRITCH_PORTAL = registerBlock(
        "eldritch_portal",
        EldritchPortalBlock::new,
        properties -> properties.mapColor(MapColor.COLOR_PURPLE).strength(-1.0F, 200000.0F).lightLevel(state -> 15).noOcclusion().noCollision().noLootTable()
    );
    public static final RegistryEntry<EldritchNothingBlock> ELDRITCH_NOTHING = registerBlock(
        "eldritch_nothing",
        EldritchNothingBlock::new,
        properties -> properties.mapColor(MapColor.COLOR_BLACK).strength(-1.0F, 6000000.0F).sound(BlockSoundSets.WOOL).lightLevel(state -> 3).isValidSpawn((state, level, pos, type) -> false).noLootTable()
    );
    public static final RegistryEntry<BlockItem> GLOWING_CRUSTED_STONE_ITEM = registerBlockItem("glowing_crusted_stone", GLOWING_CRUSTED_STONE.get());

    public static final RegistryEntry<EldritchObjectItem> ELDRITCH_EYE = object("eldritch_eye", 0, Rarity.UNCOMMON);
    public static final RegistryEntry<EldritchObjectItem> CRIMSON_RITES = object("crimson_rites", 1, Rarity.UNCOMMON);
    public static final RegistryEntry<EldritchObjectItem> RUNED_TABLET = object("runed_tablet", 2, Rarity.RARE);
    public static final RegistryEntry<EldritchObjectItem> PRIMORDIAL_PEARL = object("primordial_pearl", 3, Rarity.EPIC);
    public static final RegistryEntry<EldritchObjectItem> OBELISK_PLACER = object("eldritch_obelisk_placer", 4, Rarity.UNCOMMON);

    public static final RegistryEntry<BlockEntityType<EldritchBlockEntity>> ELDRITCH_BLOCK_ENTITY = registerBlockEntity("eldritch_block", EldritchBlockEntity::new, ELDRITCH_ALTAR.get(), ELDRITCH_OBELISK.get(), ELDRITCH_CAPSTONE.get(), ANCIENT_LOCKING_MECHANISM.get(), CRUSTED_OPENING.get(), RUNED_STONE.get());
    public static final RegistryEntry<BlockEntityType<EldritchPortalBlockEntity>> ELDRITCH_PORTAL_ENTITY = registerBlockEntity("eldritch_portal", EldritchPortalBlockEntity::new, ELDRITCH_PORTAL.get());
    public static final RegistryEntry<BlockEntityType<EldritchNothingBlockEntity>> ELDRITCH_NOTHING_ENTITY = registerBlockEntity("eldritch_nothing", EldritchNothingBlockEntity::new, ELDRITCH_NOTHING.get());

    private EldritchContent() {
    }

    private static RegistryEntry<EldritchObjectItem> object(String id, int kind, Rarity rarity) {
        Identifier key = Thaumcraft.id(id);
        return new RegistryEntry<>(key, Registry.register(BuiltInRegistries.ITEM, key, new EldritchObjectItem(kind, new Item.Properties().stacksTo(1).rarity(rarity).setId(ResourceKey.create(Registries.ITEM, key)))));
    }

    private static RegistryEntry<EldritchBlock> block(String id, int kind, float strength) {
        float resistance = kind == 7 || kind == 8 ? Float.MAX_VALUE : (kind == 4 || kind == 5 || kind == 9 || kind == 10 ? 30.0F : Math.max(30.0F, strength * 400.0F));
        int light = kind == 4 || kind == 5 || kind == 7 ? 12 : (kind == 6 || kind == 8 ? 5 : (kind == 9 ? 4 : (kind == 10 ? 0 : 8)));
        Identifier key = Thaumcraft.id(id);
        BlockBehaviour.Properties properties = BlockBehaviour.Properties.of().setId(ResourceKey.create(Registries.BLOCK, key)).mapColor(MapColor.COLOR_PURPLE).strength(strength, resistance).sound(BlockSoundSets.STONE).noOcclusion().isValidSpawn((state, level, pos, type) -> false).lightLevel(state -> light);
        EldritchBlock block = kind == 4 || kind == 5 ? new thaumcraft.eldritch.EldritchGlowingBlock(kind, properties) : new EldritchBlock(kind, properties);
        return new RegistryEntry<>(key, Registry.register(BuiltInRegistries.BLOCK, key, block));
    }

    private static <T extends Block> RegistryEntry<T> registerBlock(String id, java.util.function.Function<BlockBehaviour.Properties, T> factory, java.util.function.UnaryOperator<BlockBehaviour.Properties> properties) {
        Identifier key = Thaumcraft.id(id);
        T block = factory.apply(properties.apply(BlockBehaviour.Properties.of().setId(ResourceKey.create(Registries.BLOCK, key))));
        return new RegistryEntry<>(key, Registry.register(BuiltInRegistries.BLOCK, key, block));
    }

    private static RegistryEntry<BlockItem> registerBlockItem(String id, Block block) {
        Identifier key = Thaumcraft.id(id);
        return new RegistryEntry<>(key, Registry.register(BuiltInRegistries.ITEM, key, new BlockItem(block, new Item.Properties().setId(ResourceKey.create(Registries.ITEM, key)))));
    }

    private static <T extends net.minecraft.world.level.block.entity.BlockEntity> RegistryEntry<BlockEntityType<T>> registerBlockEntity(String id, net.minecraft.world.level.block.entity.BlockEntityType.BlockEntitySupplier<T> factory, Block... blocks) {
        Identifier key = Thaumcraft.id(id);
        return new RegistryEntry<>(key, Registry.register(BuiltInRegistries.BLOCK_ENTITY_TYPE, key, FabricBlockEntityTypeBuilder.create(factory, blocks.toArray(net.minecraft.world.level.block.Block[]::new)).build()));
    }

    public static void register() {
    }
}
