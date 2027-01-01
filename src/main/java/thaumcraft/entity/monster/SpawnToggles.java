package thaumcraft.entity.monster;

import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.fabricmc.fabric.api.entity.event.v1.ServerEntityEvents;


import thaumcraft.Config;

import thaumcraft.registry.ModEntities;

public final class SpawnToggles {
    private SpawnToggles() {
    }

    public static void register() {
        ServerEntityEvents.ENTITY_LOAD.register((entity, level) -> {
            if (entity instanceof net.minecraft.world.entity.Mob mob
                && (mob.getSpawnType() == EntitySpawnReason.NATURAL || mob.getSpawnType() == EntitySpawnReason.CHUNK_GENERATION)
                && !isEnabled(entity.getType())) {
                entity.discard();
            }
        });
    }

    public static boolean isEnabled(EntityType<?> type) {
        if (type == ModEntities.BRAINY_ZOMBIE.get() || type == ModEntities.GIANT_BRAINY_ZOMBIE.get()) {
            return Config.spawnAngryZombie();
        }
        if (type == ModEntities.FIREBAT.get()) {
            return Config.spawnFireBat();
        }
        if (type == ModEntities.WISP.get()) {
            return Config.spawnWisp();
        }
        if (type == ModEntities.TAINTACLE.get()) {
            return Config.spawnTaintacle();
        }
        if (type == ModEntities.PECH.get()) {
            return Config.spawnPech();
        }
        if (type == ModEntities.ELDRITCH_GUARDIAN.get()) {
            return Config.spawnElder();
        }
        return true;
    }
}
