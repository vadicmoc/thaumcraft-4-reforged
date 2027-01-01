package thaumcraft.item.armor;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import thaumcraft.Thaumcraft;
import thaumcraft.registry.ModEnchantments;
import thaumcraft.registry.ModItems;

public final class ArmorEvents {
    private static final net.minecraft.world.entity.ai.attributes.AttributeModifier TRAVELLER_STEP =
        new net.minecraft.world.entity.ai.attributes.AttributeModifier(Thaumcraft.id("traveller_step"), 0.4, net.minecraft.world.entity.ai.attributes.AttributeModifier.Operation.ADD_VALUE);
    private static final EquipmentSlot[] SET_SLOTS = {EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS};

    private ArmorEvents() {
    }

    public static void register() {
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (client.player != null) {
                tickPlayer(client.player);
            }
        });
        ServerTickEvents.END_SERVER_TICK.register(server -> {
            for (ServerPlayer player : server.getPlayerList().getPlayers()) {
                tickPlayer(player);
            }
        });
        ServerPlayConnectionEvents.DISCONNECT.register((handler, server) -> Hover.clear(handler.player));
    }

    private static void tickPlayer(Player player) {
        Hover.tick(player);
        tickBoots(player);
    }

    private static boolean movingForward(Player player) {
        if (player instanceof ServerPlayer serverPlayer) {
            return serverPlayer.getLastClientInput().forward() && !serverPlayer.getLastClientInput().backward();
        }
        return player.zza > 0.0F;
    }

    private static void impulse(Player player, double bonus) {
        player.moveRelative((float) bonus, new Vec3(0.0, 0.0, 1.0));
    }

    private static void tickBoots(Player player) {
        ItemStack boots = player.getItemBySlot(EquipmentSlot.FEET);
        boolean traveller = boots.is(ModItems.BOOTS_TRAVELLER.get());
        boolean flying = player.getAbilities().flying || player.isFallFlying();
        boolean forward = movingForward(player);
        var step = player.getAttribute(Attributes.STEP_HEIGHT);
        if (step != null) {
            boolean active = step.hasModifier(TRAVELLER_STEP.id());
            if (traveller && !flying && forward && !player.isShiftKeyDown()) {
                if (!active) {
                    step.addTransientModifier(TRAVELLER_STEP);
                }
            } else if (active && (!traveller || flying || player.isShiftKeyDown())) {
                step.removeModifier(TRAVELLER_STEP.id());
            }
        }
        if (traveller && !flying && forward) {
            if (player.onGround()) {
                double bonus = 0.055;
                if (player.isInWater()) {
                    bonus /= 4.0;
                }
                impulse(player, bonus);
            } else {
                impulse(player, Hover.isHovering(Hover.getHarness(player)) ? 0.01 : 0.03);
            }
        }
        if (traveller && player.fallDistance > 0.0) {
            player.fallDistance -= 0.25;
        }
        if (!boots.isEmpty() && !flying && forward) {
            int haste = ArmorSupport.enchantmentLevel(player.level().registryAccess(), boots, ModEnchantments.HASTE);
            if (haste > 0) {
                double bonus = haste * 0.015;
                if (!player.onGround()) {
                    bonus /= 2.0;
                }
                if (player.isInWater()) {
                    bonus /= 2.0;
                }
                impulse(player, bonus);
            }
        }
    }

    public static void onJump(LivingEntity entity) {
        if (entity instanceof Player && entity.getItemBySlot(EquipmentSlot.FEET).is(ModItems.BOOTS_TRAVELLER.get())) {
            Vec3 motion = entity.getDeltaMovement();
            entity.setDeltaMovement(motion.x, motion.y + 0.275F, motion.z);
        }
    }

    public static float onBreakSpeed(Player player, BlockState state, float speed) {
        return !player.onGround() && Hover.isHovering(Hover.getHarness(player)) ? speed * 5.0F : speed;
    }

    public static float onIncomingDamage(LivingEntity entity, DamageSource source, float amount) {
        Entity attacker = source.getDirectEntity();
        if (attacker instanceof Player player && FortressArmorItem.getMask(player) == 2 && player.getRandom().nextFloat() < amount / 12.0F) {
            player.heal(1.0F);
        }
        if (entity instanceof Player victim && FortressArmorItem.getMask(victim) == 1) {
            if (source.getDirectEntity() instanceof LivingEntity direct && victim.getRandom().nextFloat() < amount / 10.0F) {
                direct.addEffect(new MobEffectInstance(MobEffects.WITHER, 80));
            }
        }
        return amount;
    }

    public static float onDamage(LivingEntity entity, DamageSource source, float amount) {
        double extra = extraReduction(entity, source);
        if (extra > 0.0) {
            return (float) (amount * (1.0 - Math.min(0.8, extra)));
        }
        return amount;
    }

    public static double fortressSet(LivingEntity entity) {
        double set = 0.875;
        for (EquipmentSlot slot : SET_SLOTS) {
            ItemStack piece = entity.getItemBySlot(slot);
            if (piece.getItem() instanceof FortressArmorItem) {
                set += 0.125;
                if (FortressArmorItem.hasMask(piece)) {
                    set += 0.05;
                }
            }
        }
        return set;
    }

    private static double extraReduction(LivingEntity entity, DamageSource source) {
        boolean magic = source.is(DamageTypes.MAGIC) || source.is(DamageTypes.INDIRECT_MAGIC);
        boolean fire = source.is(DamageTypeTags.IS_FIRE) || source.is(DamageTypeTags.IS_EXPLOSION);
        boolean bypass = source.is(DamageTypeTags.BYPASSES_ARMOR);
        if (bypass && !magic && !fire) {
            return 0.0;
        }
        double fortressDefense = 0.0;
        double robeDefense = 0.0;
        for (EquipmentSlot slot : SET_SLOTS) {
            ItemStack piece = entity.getItemBySlot(slot);
            if (piece.getItem() instanceof FortressArmorItem) {
                fortressDefense += defense(entity, slot);
            } else if (piece.getItem() instanceof VoidRobeArmorItem) {
                robeDefense += defense(entity, slot);
            }
        }
        if (fortressDefense == 0.0 && robeDefense == 0.0) {
            return 0.0;
        }
        double divisor = magic ? 35.0 : (fire ? 20.0 : 25.0);
        double ratio = fortressDefense / divisor * fortressSet(entity) + (bypass && !magic ? 0.0 : robeDefense / (magic ? 35.0 : 25.0));
        double vanilla = bypass ? 0.0 : (fortressDefense + robeDefense) / 25.0;
        return ratio - vanilla;
    }

    private static double defense(LivingEntity entity, EquipmentSlot slot) {
        double armor = 0.0;
        for (var modifier : entity.getItemBySlot(slot).getOrDefault(net.minecraft.core.component.DataComponents.ATTRIBUTE_MODIFIERS, net.minecraft.world.item.component.ItemAttributeModifiers.EMPTY).modifiers()) {
            if (modifier.attribute().is(Attributes.ARMOR.unwrapKey().orElseThrow()) && modifier.slot().test(slot)) {
                armor += modifier.modifier().amount();
            }
        }
        return armor;
    }
}
