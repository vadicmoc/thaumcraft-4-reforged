package thaumcraft.mixin;

import com.mojang.datafixers.util.Pair;
import java.util.List;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.minecraft.world.level.levelgen.structure.pools.StructurePoolElement;
import net.minecraft.world.level.levelgen.structure.pools.StructureTemplatePool;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(StructureTemplatePool.class)
public interface StructureTemplatePoolAccessor {
    @Accessor("rawTemplates")
    List<Pair<StructurePoolElement, Integer>> thaumcraft$getRawTemplates();

    @Accessor("rawTemplates")
    void thaumcraft$setRawTemplates(List<Pair<StructurePoolElement, Integer>> templates);

    @Accessor("templates")
    ObjectArrayList<StructurePoolElement> thaumcraft$getTemplates();
}
