package thaumcraft.platform;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.QuartPos;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.BiomeResolver;
import net.minecraft.world.level.biome.NoiseBiomeResolver;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.chunk.status.ChunkStatus;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;

public final class BiomeEdit {
    private static final Map<ServerLevel, Map<ChunkPos, ChunkAccess>> DIRTY = new HashMap<>();

    static {
        ServerTickEvents.END_SERVER_TICK.register(BiomeEdit::onServerTick);
    }

    private BiomeEdit() {
    }

    public static boolean setColumn(ServerLevel level, BlockPos pos, Holder<Biome> biome) {
        ChunkAccess chunk = level.getChunk(pos.getX() >> 4, pos.getZ() >> 4, ChunkStatus.FULL, false);
        if (chunk == null) return false;
        int quartX = QuartPos.fromBlock(pos.getX());
        int quartZ = QuartPos.fromBlock(pos.getZ());
        boolean changed = false;
        int minY = QuartPos.fromBlock(chunk.getMinBuildHeight());
        int maxY = QuartPos.fromBlock(chunk.getMinBuildHeight() + chunk.getHeight());
        for (int y = minY; y < maxY; y++) {
            if (!chunk.getBiome(quartX, y, quartZ).is(biome)) {
                changed = true;
                break;
            }
        }
        if (!changed) return false;
        fillColumn(chunk, quartX, quartZ, (x, y, z) -> biome);
        chunk.markUnsaved();
        DIRTY.computeIfAbsent(level, key -> new LinkedHashMap<>()).put(chunk.getPos(), chunk);
        return true;
    }

    public static void setWorldGenColumn(WorldGenLevel level, BlockPos pos, Holder<Biome> biome) {
        ChunkAccess chunk = level.getChunk(pos.getX() >> 4, pos.getZ() >> 4);
        int quartX = QuartPos.fromBlock(pos.getX());
        int quartZ = QuartPos.fromBlock(pos.getZ());
        fillColumn(chunk, quartX, quartZ, (x, y, z) -> biome);
        chunk.markUnsaved();
    }

    public static Holder<Biome> getColumnBiome(LevelReader level, BlockPos pos) {
        return level.getBiome(new BlockPos(QuartPos.toBlock(QuartPos.fromBlock(pos.getX())), QuartPos.toBlock(QuartPos.fromBlock(pos.getY())), QuartPos.toBlock(QuartPos.fromBlock(pos.getZ()))));
    }

    public static boolean restoreColumn(
        ServerLevel level,
        BlockPos pos,
        Holder<Biome> taintedBiome,
        Holder<Biome> taintFallback,
        Holder<Biome>... biomes
    ) {
        ChunkAccess chunk = level.getChunk(pos.getX() >> 4, pos.getZ() >> 4, ChunkStatus.FULL, false);
        if (chunk == null) return false;
        NoiseBiomeResolver originalResolver = level.getChunkSource().getGenerator().getBiomeSource().createUncachedResolver(level.getChunkSource().randomState());
        int quartX = QuartPos.fromBlock(pos.getX());
        int quartZ = QuartPos.fromBlock(pos.getZ());
        boolean changed = false;
        int minY = QuartPos.fromBlock(chunk.getMinBuildHeight());
        int maxY = QuartPos.fromBlock(chunk.getMinBuildHeight() + chunk.getHeight());
        for (int y = minY; y < maxY; y++) {
            Holder<Biome> current = chunk.getBiome(quartX, y, quartZ);
            for (Holder<Biome> biome : biomes) {
                if (current.is(biome)) {
                    changed = true;
                    break;
                }
            }
            if (changed) break;
        }
        if (!changed) return false;
        fillColumn(chunk, quartX, quartZ, (x, y, z) -> {
            Holder<Biome> current = chunk.getBiome(x, y, z);
            boolean restore = false;
            for (Holder<Biome> biome : biomes) {
                if (current.is(biome)) {
                    restore = true;
                    break;
                }
            }
            if (!restore) return current;
            Holder<Biome> original = originalResolver.getBiome(x, y, z);
            return original.is(taintedBiome) ? taintFallback : original;
        });
        chunk.markUnsaved();
        DIRTY.computeIfAbsent(level, key -> new LinkedHashMap<>()).put(chunk.getPos(), chunk);
        return true;
    }

    private static void fillColumn(ChunkAccess chunk, int quartX, int quartZ, BiomeResolver columnResolver) {
        chunk.fillBiomes((x, y, z) -> x == quartX && z == quartZ ? columnResolver.getBiome(x, y, z) : chunk.getBiome(x, y, z));
    }

    private static void onServerTick(MinecraftServer server) {
        if (DIRTY.isEmpty()) return;
        Map<ServerLevel, Map<ChunkPos, ChunkAccess>> pending = new HashMap<>(DIRTY);
        DIRTY.clear();
        pending.forEach((level, chunks) -> level.getChunkSource().chunkMap.resendBiomesForChunks(new ArrayList<>(chunks.values())));
    }
}
