package thaumcraft.world.gen;

import java.time.LocalDate;
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.fabricmc.fabric.api.biome.v1.ModificationPhase;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.level.dimension.LevelStem;
import net.minecraft.world.level.biome.Biome;
import thaumcraft.Thaumcraft;
import thaumcraft.registry.ModEntities;

public final class ModBiomeSpawns {
    private static final ResourceKey<Biome> EERIE = ResourceKey.create(Registries.BIOME, Thaumcraft.id("eerie"));
    private static final ResourceKey<Biome> MAGICAL_FOREST = ResourceKey.create(Registries.BIOME, Thaumcraft.id("magical_forest"));

    private static final TagKey<Biome> MAGICAL_BIOMES = TagKey.create(
        Registries.BIOME,
        net.minecraft.resources.Identifier.fromNamespaceAndPath("c", "is_magical")
    );
    private static final TagKey<Biome> NETHER_MOB_BIOMES = TagKey.create(
        Registries.BIOME,
        Thaumcraft.id("nether_mob_biomes")
    );
    private static final TagKey<Biome> BRAINY_ZOMBIE_BIOMES = TagKey.create(
        Registries.BIOME,
        Thaumcraft.id("brainy_zombie_biomes")
    );

    private ModBiomeSpawns() {
    }

    public static void register() {
        // Preserve the original biome modifier weights and group sizes.
        BiomeModifications.addSpawn(
            BiomeSelectors.tag(NETHER_MOB_BIOMES),
            MobCategory.MONSTER,
            ModEntities.FIREBAT.get(),
            10,
            1,
            2
        );
        BiomeModifications.addSpawn(
            BiomeSelectors.tag(NETHER_MOB_BIOMES),
            MobCategory.MONSTER,
            ModEntities.WISP.get(),
            5,
            1,
            1
        );
        BiomeModifications.addSpawn(
            BiomeSelectors.includeByKey(MAGICAL_FOREST),
            MobCategory.MONSTER,
            ModEntities.WISP.get(),
            10,
            1,
            2
        );
        BiomeModifications.addSpawn(
            BiomeSelectors.includeByKey(EERIE),
            MobCategory.MONSTER,
            ModEntities.BRAINY_ZOMBIE.get(),
            32,
            1,
            1
        );
        BiomeModifications.addSpawn(
            BiomeSelectors.includeByKey(EERIE),
            MobCategory.MONSTER,
            ModEntities.GIANT_BRAINY_ZOMBIE.get(),
            8,
            1,
            1
        );
        BiomeModifications.addSpawn(
            BiomeSelectors.includeByKey(EERIE),
            MobCategory.MONSTER,
            ModEntities.ELDRITCH_GUARDIAN.get(),
            1,
            1,
            1
        );
        BiomeModifications.addSpawn(
            BiomeSelectors.includeByKey(EERIE),
            MobCategory.MONSTER,
            ModEntities.WISP.get(),
            3,
            1,
            1
        );
        BiomeModifications.addSpawn(
            BiomeSelectors.includeByKey(ResourceKey.create(Registries.BIOME, Thaumcraft.id("tainted_land"))),
            MobCategory.MONSTER,
            ModEntities.TAINTACLE.get(),
            1,
            1,
            1
        );

        // Evaluate the date when biome modifications are applied to a world,
        // matching the old modifier's per-world-generation date check.
        BiomeModifications.addSpawn(
            BiomeSelectors.tag(BRAINY_ZOMBIE_BIOMES).and(context -> isHalloween()),
            MobCategory.MONSTER,
            ModEntities.FIREBAT.get(),
            5,
            1,
            2
        );

        // The original custom modifier only added these spawns when the biome already
        // contained at least one monster spawn entry.
        BiomeModifications.create(Thaumcraft.id("monster_biome_spawns"))
            .add(ModificationPhase.ADDITIONS, BiomeSelectors.all(), (selection, context) -> {
                var spawns = context.getMobSpawnSettings();
                if (spawns.getMobs(MobCategory.MONSTER).isEmpty()) {
                    return;
                }

                if (selection.canGenerateIn(LevelStem.OVERWORLD) && !selection.getBiomeKey().equals(EERIE)) {
                    spawns.addSpawn(ModEntities.BRAINY_ZOMBIE.get(), 10, 1, 1);
                }

                if (selection.hasTag(MAGICAL_BIOMES)) {
                    spawns.addSpawn(ModEntities.PECH.get(), 10, 1, selection.getBiomeKey().equals(MAGICAL_FOREST) ? 2 : 1);
                }
            });
    }

    public static boolean isHalloween(int month, int day) {
        return month == 10 && day == 31;
    }

    private static boolean isHalloween() {
        LocalDate date = LocalDate.now();
        return isHalloween(date.getMonthValue(), date.getDayOfMonth());
    }
}
