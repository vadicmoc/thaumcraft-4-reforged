package thaumcraft;

import com.mojang.logging.LogUtils;
import net.minecraft.resources.Identifier;
import org.slf4j.Logger;
import net.fabricmc.api.ModInitializer;
import thaumcraft.aspect.AddonAspects;
import thaumcraft.aspect.AspectKeys;
import thaumcraft.crafting.ConfigRecipes;
import thaumcraft.device.WardedKeys;
import thaumcraft.essentia.EssentiaKeys;
import thaumcraft.infusion.InfusionKeys;
import thaumcraft.item.NodeJarKeys;
import thaumcraft.item.tool.ToolKeys;
import thaumcraft.network.ModPayloads;
import thaumcraft.platform.Platform;
import thaumcraft.registry.ModBlockEntities;
import thaumcraft.registry.ModBlocks;
import thaumcraft.registry.ModCapabilities;
import thaumcraft.registry.ModCreativeTabs;
import thaumcraft.registry.ModEntities;
import thaumcraft.registry.ModEffects;
import thaumcraft.registry.ModFeatures;
import thaumcraft.registry.ModFluids;
import thaumcraft.registry.ModItems;
import thaumcraft.registry.ModMenus;
import thaumcraft.registry.ModSounds;
import thaumcraft.registry.ModVillagers;
import thaumcraft.entity.monster.ChampionKeys;
import thaumcraft.research.ConfigResearch;
import thaumcraft.research.Knowledge;
import thaumcraft.research.ResearchNoteKeys;
import thaumcraft.item.armor.ArmorKeys;
import thaumcraft.registry.ModRecipes;
import thaumcraft.wand.WandKeys;
import thaumcraft.wand.focus.FocusKeys;

public final class Thaumcraft implements ModInitializer {
    public static final String MODID = "thaumcraft";
    public static final Logger LOGGER = LogUtils.getLogger();

    @Override
    public void onInitialize() {
        Config.load();
        StartupConfig.load();
        // Register player attachments and their network/menu hooks before
        // any player data can be decoded by the game.
        Platform.register();
        thaumcraft.entity.golem.GolemKeys.init();
        AspectKeys.init();
        WandKeys.init();
        FocusKeys.init();
        ToolKeys.init();
        NodeJarKeys.init();
        EssentiaKeys.init();
        InfusionKeys.init();
        ArmorKeys.init();
        ResearchNoteKeys.init();
        Knowledge.init();
        WardedKeys.init();
        ChampionKeys.init();
        thaumcraft.device.MirrorKeys.init();
        thaumcraft.item.tool.ToolAttackEvents.register();
        thaumcraft.item.tool.PlayerItemTickEvents.register();
        ModEffects.register();
        ModFluids.register();
        ModBlocks.register();
        thaumcraft.platform.BlockFlammability.register();
        ModItems.register();
        ModBlockEntities.register();
        ModEntities.register();
        thaumcraft.registry.EldritchContent.register();
        thaumcraft.registry.EldritchEntities.register();
        thaumcraft.registry.EldritchWorld.register();
        ModCreativeTabs.register();
        thaumcraft.device.BannerItem.register();
        ModSounds.register();
        ModFeatures.register();
        thaumcraft.world.gen.ModBiomeSpawns.register();
        thaumcraft.world.gen.ModBiomeFeatures.register();
        ModVillagers.register();
        ModMenus.register();
        ModRecipes.register();
        ModCapabilities.register();
        ModPayloads.register();
        ConfigRecipes.init();
        ConfigResearch.init();
        AddonAspects.init();
        thaumcraft.essentia.EssentiaEvents.register();
        thaumcraft.entity.golem.GolemEvents.register();
        thaumcraft.entity.AspectOrbEvents.register();
        thaumcraft.entity.LegacyDrops.register();
        thaumcraft.entity.monster.ChampionModifier.register();
        thaumcraft.entity.monster.SpawnToggles.register();
        thaumcraft.device.WardedPearlEvents.register();
        thaumcraft.effect.TaintPoisonEvents.register();
        thaumcraft.vis.VisNetEvents.register();
        thaumcraft.research.ResearchEvents.register();
        thaumcraft.item.gear.RepairEvents.register();
        thaumcraft.research.WarpEvents.register();
        thaumcraft.wand.WandEvents.register();
        thaumcraft.item.tool.ToolEvents.register();
        thaumcraft.item.tool.ToolHarvest.register();
        thaumcraft.item.tool.FollowingItems.register();
        thaumcraft.item.armor.ArmorEvents.register();
        thaumcraft.item.gear.RunicShield.register();
        thaumcraft.effect.WarpEffectEvents.register();
        thaumcraft.device.FluidItemEvents.register();
        thaumcraft.device.NoteEvents.register();
        thaumcraft.research.RecipeSync.register();
        thaumcraft.aspect.AspectSync.register();
        thaumcraft.arcane.ArcaneTriggers.register();
        thaumcraft.alchemy.AlchemyTriggers.register();
        thaumcraft.blockentity.NodeJarTrigger.register();
        thaumcraft.infusion.InfusionTriggers.register();
        thaumcraft.wand.ThaumonomiconTrigger.register();
        thaumcraft.device.InfernalFurnaceTriggers.register();
        thaumcraft.command.ThaumcraftCommand.register();
        thaumcraft.command.OuterLandsCommand.register();
        thaumcraft.world.dim.MazeHandler.register();
        thaumcraft.eldritch.EldritchWandTriggers.register();
        thaumcraft.wand.focus.BlockSwapper.register();
        thaumcraft.world.village.VillageStructures.register();
    }

    public static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(MODID, path);
    }
}
