package thaumcraft.registry;

import com.google.common.collect.ImmutableSet;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.npc.villager.VillagerProfession;
import net.minecraft.world.item.trading.TradeSet;
import thaumcraft.Thaumcraft;
import thaumcraft.platform.registry.RegistryEntry;

public final class ModVillagers {
    public static final RegistryEntry<VillagerProfession> WIZARD = profession("wizard");
    public static final RegistryEntry<VillagerProfession> BANKER = profession("banker");

    private ModVillagers() {
    }

    private static RegistryEntry<VillagerProfession> profession(String name) {
        Int2ObjectMap<ResourceKey<TradeSet>> tradeSets = new Int2ObjectOpenHashMap<>();
        for (int level = 1; level <= 5; level++) {
            tradeSets.put(level, ResourceKey.create(Registries.TRADE_SET, Thaumcraft.id(name + "/level_" + level)));
        }
        var id = Thaumcraft.id(name);
        VillagerProfession profession = new VillagerProfession(
            Component.translatable("entity.thaumcraft.villager." + name),
            holder -> false,
            holder -> false,
            ImmutableSet.of(),
            ImmutableSet.of(),
            SoundEvents.VILLAGER_WORK_LIBRARIAN,
            tradeSets
        );
        return new RegistryEntry<>(id, Registry.register(BuiltInRegistries.VILLAGER_PROFESSION, id, profession));
    }

    public static void register() {
        // Entries are registered eagerly when this class is initialized.
    }
}
