package thaumcraft.registry;

import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricEntityType;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.SpawnPlacementTypes;
import net.minecraft.world.entity.SpawnPlacements;
import net.minecraft.world.level.levelgen.Heightmap;
import thaumcraft.Thaumcraft;
import thaumcraft.entity.AspectOrb;
import thaumcraft.entity.monster.FireBat;
import thaumcraft.entity.monster.BrainyZombie;
import thaumcraft.entity.monster.CultistCleric;
import thaumcraft.entity.monster.CultistKnight;
import thaumcraft.entity.monster.GiantBrainyZombie;
import thaumcraft.entity.monster.InhabitedZombie;
import thaumcraft.entity.monster.Pech;
import thaumcraft.entity.monster.ThaumicSlime;
import thaumcraft.entity.monster.Wisp;
import thaumcraft.entity.monster.eldritch.EldritchCrab;
import thaumcraft.entity.monster.eldritch.EldritchGuardian;
import thaumcraft.entity.monster.eldritch.MindSpider;
import thaumcraft.entity.projectile.Ember;
import thaumcraft.entity.projectile.ExplosiveOrb;
import thaumcraft.entity.projectile.EldritchOrb;
import thaumcraft.entity.projectile.GolemOrb;
import thaumcraft.entity.projectile.FrostShard;
import thaumcraft.entity.projectile.PechBlast;
import thaumcraft.entity.projectile.PrimalArrow;
import thaumcraft.entity.projectile.PrimalOrb;
import thaumcraft.entity.projectile.ShockOrb;
import thaumcraft.entity.projectile.BottleTaint;
import thaumcraft.entity.projectile.AlumentumProjectile;
import thaumcraft.entity.projectile.DartProjectile;
import thaumcraft.entity.monster.taint.FallingTaint;
import thaumcraft.entity.monster.taint.TaintSpider;
import thaumcraft.entity.monster.taint.Taintacle;
import thaumcraft.entity.monster.taint.TaintacleTiny;
import thaumcraft.entity.monster.taint.TaintSpore;
import thaumcraft.entity.monster.taint.TaintSwarmer;
import thaumcraft.entity.monster.taint.TaintSwarm;
import thaumcraft.entity.monster.taint.TaintedChicken;
import thaumcraft.entity.monster.taint.TaintedCow;
import thaumcraft.entity.monster.taint.TaintedCreeper;
import thaumcraft.entity.monster.taint.TaintedPig;
import thaumcraft.entity.monster.taint.TaintedSheep;
import thaumcraft.entity.monster.taint.TaintedVillager;
import thaumcraft.platform.registry.RegistryEntry;

public final class ModEntities {
    public static final RegistryEntry<EntityType<FireBat>> FIREBAT = mob("firebat", FireBat::new, 0.5F, 0.9F, 4, 3, true, FireBat::checkFireBatSpawnRules, 0.45F);
    public static final RegistryEntry<EntityType<PrimalOrb>> PRIMAL_ORB = projectile("primal_orb", PrimalOrb::new, 0.25F);
    public static final RegistryEntry<EntityType<FrostShard>> FROST_SHARD = projectile("frost_shard", FrostShard::new, 0.25F);
    public static final RegistryEntry<EntityType<PrimalArrow>> PRIMAL_ARROW = projectile("primal_arrow", PrimalArrow::new, 0.5F);
    public static final RegistryEntry<EntityType<PechBlast>> PECH_BLAST = projectile("pech_blast", PechBlast::new, 0.25F);
    public static final RegistryEntry<EntityType<ShockOrb>> SHOCK_ORB = projectile("shock_orb", ShockOrb::new, 0.25F);
    public static final RegistryEntry<EntityType<Ember>> EMBER = projectile("ember", Ember::new, 0.25F);
    public static final RegistryEntry<EntityType<ExplosiveOrb>> EXPLOSIVE_ORB = projectile("explosive_orb", ExplosiveOrb::new, 0.25F);
    public static final RegistryEntry<EntityType<EldritchOrb>> ELDRITCH_ORB = projectile("eldritch_orb", EldritchOrb::new, 0.5F);
    public static final RegistryEntry<EntityType<GolemOrb>> GOLEM_ORB = projectile("golem_orb", GolemOrb::new, 0.5F);
    public static final RegistryEntry<EntityType<AspectOrb>> ASPECT_ORB = register("aspect_orb", AspectOrb::new, MobCategory.MISC, EntityType.Builder.of(AspectOrb::new, MobCategory.MISC).sized(0.125F, 0.125F).clientTrackingRange(4).updateInterval(2));
    public static final RegistryEntry<EntityType<BottleTaint>> BOTTLE_TAINT = projectile("bottle_taint", BottleTaint::new, 0.25F);
    public static final RegistryEntry<EntityType<AlumentumProjectile>> ALUMENTUM_PROJECTILE = trackedProjectile("alumentum_projectile", AlumentumProjectile::new, 0.25F, 64);
    public static final RegistryEntry<EntityType<DartProjectile>> DART = trackedProjectile("dart", DartProjectile::new, 0.5F, 64);
    public static final RegistryEntry<EntityType<FallingTaint>> FALLING_TAINT = projectile("falling_taint", FallingTaint::new, 0.98F);
    public static final RegistryEntry<EntityType<TaintSpider>> TAINT_SPIDER = mob("taint_spider", TaintSpider::new, 0.4F, 0.3F);
    public static final RegistryEntry<EntityType<Taintacle>> TAINTACLE = mob("taintacle", Taintacle::new, 0.66F, 3.0F, 8, 3, false, Taintacle::canSpawnNaturally);
    public static final RegistryEntry<EntityType<TaintacleTiny>> TAINTACLE_TINY = mob("taintacle_small", TaintacleTiny::new, 0.22F, 1.0F);
    public static final RegistryEntry<EntityType<TaintSpore>> TAINT_SPORE = mob("taint_spore", TaintSpore::new, 0.4F, 0.4F);
    public static final RegistryEntry<EntityType<TaintSwarmer>> TAINT_SPORE_SWARMER = mob("taint_spore_swarmer", TaintSwarmer::new, 1.0F, 1.0F);
    public static final RegistryEntry<EntityType<TaintSwarm>> TAINT_SWARM = mob("taint_swarm", TaintSwarm::new, 2.0F, 2.0F);
    public static final RegistryEntry<EntityType<TaintedChicken>> TAINTED_CHICKEN = mob("tainted_chicken", TaintedChicken::new, 0.5F, 0.8F);
    public static final RegistryEntry<EntityType<TaintedCow>> TAINTED_COW = mob("tainted_cow", TaintedCow::new, 0.9F, 1.3F);
    public static final RegistryEntry<EntityType<TaintedCreeper>> TAINTED_CREEPER = mob("tainted_creeper", TaintedCreeper::new, 0.6F, 1.7F);
    public static final RegistryEntry<EntityType<TaintedPig>> TAINTED_PIG = mob("tainted_pig", TaintedPig::new, 0.9F, 0.9F);
    public static final RegistryEntry<EntityType<TaintedSheep>> TAINTED_SHEEP = mob("tainted_sheep", TaintedSheep::new, 0.9F, 1.3F);
    public static final RegistryEntry<EntityType<TaintedVillager>> TAINTED_VILLAGER = mob("tainted_villager", TaintedVillager::new, 0.6F, 1.95F);
    public static final RegistryEntry<EntityType<BrainyZombie>> BRAINY_ZOMBIE = mob("brainy_zombie", BrainyZombie::new, 0.6F, 1.95F, 8, 3, false, BrainyZombie::checkBrainyZombieSpawnRules);
    public static final RegistryEntry<EntityType<GiantBrainyZombie>> GIANT_BRAINY_ZOMBIE = mob("giant_brainy_zombie", GiantBrainyZombie::new, 0.6F, 1.8F, 8, 3, false, BrainyZombie::checkBrainyZombieSpawnRules);
    public static final RegistryEntry<EntityType<Wisp>> WISP = mob("wisp", Wisp::new, 0.9F, 0.9F, 8, 3, false, Wisp::checkWispSpawnRules);
    public static final RegistryEntry<EntityType<Pech>> PECH = mob("pech", Pech::new, 0.6F, 1.8F, 8, 3, false, Pech::checkPechSpawnRules);
    public static final RegistryEntry<EntityType<ThaumicSlime>> THAUMIC_SLIME = mob("thaumic_slime", ThaumicSlime::new, 0.5F, 0.5F);
    public static final RegistryEntry<EntityType<InhabitedZombie>> INHABITED_ZOMBIE = mob("inhabited_zombie", InhabitedZombie::new, 0.6F, 1.95F, 8, 3, false, thaumcraft.entity.monster.EldritchSpawnRules::check);
    public static final RegistryEntry<EntityType<CultistKnight>> CULTIST_KNIGHT = mob("cultist_knight", CultistKnight::new, 0.6F, 1.8F);
    public static final RegistryEntry<EntityType<CultistCleric>> CULTIST_CLERIC = mob("cultist_cleric", CultistCleric::new, 0.6F, 1.8F);
    public static final RegistryEntry<EntityType<EldritchCrab>> ELDRITCH_CRAB = mob("eldritch_crab", EldritchCrab::new, 0.8F, 0.6F);
    public static final RegistryEntry<EntityType<MindSpider>> MIND_SPIDER = mob("mind_spider", MindSpider::new, 0.3F, 0.3F);
    public static final RegistryEntry<EntityType<EldritchGuardian>> ELDRITCH_GUARDIAN = mob("eldritch_guardian", EldritchGuardian::new, 0.8F, 2.25F, 8, 3, false, thaumcraft.entity.monster.EldritchSpawnRules::checkGuardian, 2.1F);
    public static final RegistryEntry<EntityType<thaumcraft.entity.golem.GolemBase>> GOLEM = register("golem", thaumcraft.entity.golem.GolemBase::new, MobCategory.MISC, EntityType.Builder.of(thaumcraft.entity.golem.GolemBase::new, MobCategory.MISC).sized(0.4F, 0.95F).clientTrackingRange(4).updateInterval(3));
    public static final RegistryEntry<EntityType<thaumcraft.entity.golem.TravelingTrunk>> TRAVELING_TRUNK = register("traveling_trunk", thaumcraft.entity.golem.TravelingTrunk::new, MobCategory.MISC, EntityType.Builder.of(thaumcraft.entity.golem.TravelingTrunk::new, MobCategory.MISC).sized(0.8F, 0.8F).fireImmune().clientTrackingRange(4).updateInterval(3));
    public static final RegistryEntry<EntityType<thaumcraft.entity.golem.GolemBobber>> GOLEM_BOBBER = register("golem_bobber", thaumcraft.entity.golem.GolemBobber::new, MobCategory.MISC, EntityType.Builder.<thaumcraft.entity.golem.GolemBobber>of(thaumcraft.entity.golem.GolemBobber::new, MobCategory.MISC).sized(0.25F, 0.25F).clientTrackingRange(4).updateInterval(64));

    private ModEntities() {
    }

    private static <T extends Entity> RegistryEntry<EntityType<T>> register(String name, EntityType.EntityFactory<T> factory, MobCategory category, EntityType.Builder<T> builder) {
        var id = Thaumcraft.id(name);
        var key = ResourceKey.create(Registries.ENTITY_TYPE, id);
        return new RegistryEntry<>(id, Registry.register(BuiltInRegistries.ENTITY_TYPE, id, builder.build(key)));
    }

    private static <T extends Entity> RegistryEntry<EntityType<T>> projectile(String name, EntityType.EntityFactory<T> factory, float size) {
        return trackedProjectile(name, factory, size, 4);
    }

    private static <T extends Entity> RegistryEntry<EntityType<T>> trackedProjectile(String name, EntityType.EntityFactory<T> factory, float size, int range) {
        return register(name, factory, MobCategory.MISC, EntityType.Builder.of(factory, MobCategory.MISC).sized(size, size).clientTrackingRange(range).updateInterval(20));
    }

    private static <T extends Mob> RegistryEntry<EntityType<T>> mob(String name, EntityType.EntityFactory<T> factory, float width, float height) {
        return mob(name, factory, width, height, 8, 3, false, null);
    }

    private static <T extends Mob> RegistryEntry<EntityType<T>> mob(String name, EntityType.EntityFactory<T> factory, float width, float height, int range, int interval, boolean fireImmune, SpawnPlacements.SpawnPredicate<T> predicate) {
        return mob(name, factory, width, height, range, interval, fireImmune, predicate, 0.0F);
    }

    private static <T extends Mob> RegistryEntry<EntityType<T>> mob(String name, EntityType.EntityFactory<T> factory, float width, float height, int range, int interval, boolean fireImmune, SpawnPlacements.SpawnPredicate<T> predicate, float eyeHeight) {
        EntityType.Builder<T> builder;
        if (predicate != null) {
            builder = FabricEntityType.Builder.createMob(factory, MobCategory.MONSTER, mobBuilder ->
                mobBuilder.spawnPlacement(SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, predicate)
            );
        } else {
            builder = EntityType.Builder.of(factory, MobCategory.MONSTER);
        }
        builder.sized(width, height).clientTrackingRange(range).updateInterval(interval).notInPeaceful();
        if (fireImmune) {
            builder.fireImmune();
        }
        if (eyeHeight > 0.0F) {
            builder.eyeHeight(eyeHeight);
        }
        return register(name, factory, MobCategory.MONSTER, builder);
    }

    public static void register() {
        FabricDefaultAttributeRegistry.register(FIREBAT.get(), FireBat.createAttributes());
        FabricDefaultAttributeRegistry.register(TAINT_SPIDER.get(), TaintSpider.createAttributes());
        FabricDefaultAttributeRegistry.register(TAINTACLE.get(), Taintacle.createAttributes());
        FabricDefaultAttributeRegistry.register(TAINTACLE_TINY.get(), TaintacleTiny.createAttributes());
        FabricDefaultAttributeRegistry.register(TAINT_SPORE.get(), TaintSpore.createAttributes());
        FabricDefaultAttributeRegistry.register(TAINT_SPORE_SWARMER.get(), TaintSwarmer.createAttributes());
        FabricDefaultAttributeRegistry.register(TAINT_SWARM.get(), TaintSwarm.createAttributes());
        FabricDefaultAttributeRegistry.register(TAINTED_CHICKEN.get(), TaintedChicken.createAttributes());
        FabricDefaultAttributeRegistry.register(TAINTED_COW.get(), TaintedCow.createAttributes());
        FabricDefaultAttributeRegistry.register(TAINTED_CREEPER.get(), TaintedCreeper.createAttributes());
        FabricDefaultAttributeRegistry.register(TAINTED_PIG.get(), TaintedPig.createAttributes());
        FabricDefaultAttributeRegistry.register(TAINTED_SHEEP.get(), TaintedSheep.createAttributes());
        FabricDefaultAttributeRegistry.register(TAINTED_VILLAGER.get(), TaintedVillager.createAttributes());
        FabricDefaultAttributeRegistry.register(BRAINY_ZOMBIE.get(), BrainyZombie.createAttributes());
        FabricDefaultAttributeRegistry.register(GIANT_BRAINY_ZOMBIE.get(), GiantBrainyZombie.createAttributes());
        FabricDefaultAttributeRegistry.register(WISP.get(), Wisp.createAttributes());
        FabricDefaultAttributeRegistry.register(PECH.get(), Pech.createAttributes());
        FabricDefaultAttributeRegistry.register(THAUMIC_SLIME.get(), ThaumicSlime.createAttributes());
        FabricDefaultAttributeRegistry.register(INHABITED_ZOMBIE.get(), InhabitedZombie.createAttributes());
        FabricDefaultAttributeRegistry.register(CULTIST_KNIGHT.get(), CultistKnight.createAttributes());
        FabricDefaultAttributeRegistry.register(CULTIST_CLERIC.get(), CultistCleric.createAttributes());
        FabricDefaultAttributeRegistry.register(ELDRITCH_CRAB.get(), EldritchCrab.createAttributes());
        FabricDefaultAttributeRegistry.register(MIND_SPIDER.get(), MindSpider.createAttributes());
        FabricDefaultAttributeRegistry.register(ELDRITCH_GUARDIAN.get(), EldritchGuardian.createAttributes());
        FabricDefaultAttributeRegistry.register(TRAVELING_TRUNK.get(), thaumcraft.entity.golem.TravelingTrunk.createAttributes());
        FabricDefaultAttributeRegistry.register(GOLEM.get(), thaumcraft.entity.golem.GolemBase.createAttributes());
        thaumcraft.research.WarpEncounterHooks.install(new thaumcraft.research.WarpEncounterHooks.Spawner() {
            @Override
            public boolean spawnGuardianAt(net.minecraft.server.level.ServerLevel level, net.minecraft.server.level.ServerPlayer player, net.minecraft.core.BlockPos pos) {
                return EldritchGuardian.spawnForWarp(level, player, pos);
            }

            @Override
            public boolean spawnMindSpiderAt(net.minecraft.server.level.ServerLevel level, net.minecraft.server.level.ServerPlayer player, net.minecraft.core.BlockPos pos, boolean harmless) {
                return MindSpider.spawnForWarp(level, player, pos, harmless);
            }
        });
    }
}
