package thaumcraft.device;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.NoteBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;

public final class NoteEvents {
    private static final Map<Level, List<Event>> EVENTS = new WeakHashMap<>();

    private NoteEvents() {
    }

    public record Event(BlockPos pos, NoteBlockInstrument instrument, int note) {
    }

    public static void register() {
        ServerTickEvents.END_LEVEL_TICK.register(level -> {
            List<Event> events = EVENTS.get(level);
            if (events != null) {
                events.clear();
            }
        });
    }

    public static void record(Level level, BlockState state, BlockPos pos) {
        if (!level.isClientSide()) {
            EVENTS.computeIfAbsent(level, key -> new ArrayList<>()).add(
                new Event(pos.immutable(), state.getValue(NoteBlock.INSTRUMENT), state.getValue(NoteBlock.NOTE))
            );
        }
    }

    public static List<Event> get(Level level) {
        List<Event> events = EVENTS.get(level);
        return events == null ? List.of() : events;
    }
}
