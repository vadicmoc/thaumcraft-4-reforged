package thaumcraft.world.village;

import com.mojang.datafixers.util.Pair;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.levelgen.structure.pools.LegacySinglePoolElement;
import net.minecraft.world.level.levelgen.structure.pools.StructurePoolElement;
import net.minecraft.world.level.levelgen.structure.pools.StructureTemplatePool;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureProcessorList;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import thaumcraft.Thaumcraft;

public final class VillageStructures {
    private static final Map<String, Integer> HOUSES = Map.of("wizard_tower", 1, "banker_home", 1);
    private static final Map<String, String> BIOMES = Map.of(
        "plains", "mossify_10_percent",
        "taiga", "mossify_10_percent",
        "desert", "empty",
        "savanna", "empty",
        "snowy", "empty"
    );

    private VillageStructures() {
    }

    public static void register() {
        ServerLifecycleEvents.SERVER_STARTED.register(server -> {
        Registry<StructureTemplatePool> pools = server.registryAccess().lookupOrThrow(Registries.TEMPLATE_POOL);
        Registry<StructureProcessorList> processorLists = server.registryAccess().lookupOrThrow(Registries.PROCESSOR_LIST);
        BIOMES.forEach((biome, processorName) -> {
            StructureTemplatePool pool = pools.getValueOrThrow(ResourceKey.create(Registries.TEMPLATE_POOL, Identifier.withDefaultNamespace("village/" + biome + "/houses")));
            Holder<StructureProcessorList> processors = processorLists.getOrThrow(ResourceKey.create(Registries.PROCESSOR_LIST, Identifier.withDefaultNamespace(processorName)));
            HOUSES.forEach((house, weight) -> inject(pool, Thaumcraft.MODID + ":village/" + biome + "/" + house, processors, weight));
        });
        });
    }

    private static void inject(StructureTemplatePool pool, String location, Holder<StructureProcessorList> processors, int weight) {
        var accessor = (thaumcraft.mixin.StructureTemplatePoolAccessor) (Object) pool;
        for (Pair<StructurePoolElement, Integer> entry : accessor.thaumcraft$getRawTemplates()) {
            if (entry.getFirst() instanceof LegacySinglePoolElement single && single.toString().contains(location)) {
                return;
            }
        }
        StructurePoolElement element = StructurePoolElement.legacy(location, processors).apply(StructureTemplatePool.Projection.RIGID);
        List<Pair<StructurePoolElement, Integer>> raw = new ArrayList<>(accessor.thaumcraft$getRawTemplates());
        raw.add(Pair.of(element, weight));
        accessor.thaumcraft$setRawTemplates(raw);
        for (int index = 0; index < weight; index++) {
            accessor.thaumcraft$getTemplates().add(element);
        }
    }
}
