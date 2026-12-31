package thaumcraft.registry;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.sounds.SoundEvent;
import thaumcraft.Thaumcraft;
import thaumcraft.platform.registry.RegistryEntry;

public final class ModSounds {
    private static final String[] SOUND_NAMES = {
        "urnbreak", "coins", "wand", "wandfail", "zap", "craftfail", "crystal", "cameraticks",
        "jar", "cameraclack", "learn", "write", "erase", "page", "whispers", "hhoff", "hhon",
        "key", "bubble", "spill", "alembicknock", "creak", "squeek", "tool", "pump", "infuser",
        "infuserstart", "craftstart", "gore", "golemironshoot", "upgrade", "fireloop", "ice", "jacobs",
        "shock", "rumble", "runic_shield_effect", "runic_shield_charge", "wind", "swing", "doorfail",
        "brain", "heartbeat", "roots", "pech_idle", "pech_hit", "pech_death", "pech_trade", "pech_charge",
        "wisplive", "wispdead", "tentacle", "swarm", "swarmattack", "crabclaw", "crabdeath", "crabtalk",
        "egidle", "egattack", "egdeath", "egscreech", "chant", "evilportal", "fly"
    };

    public static final RegistryEntry<SoundEvent> URNBREAK = register("urnbreak");
    public static final RegistryEntry<SoundEvent> COINS = register("coins");
    public static final RegistryEntry<SoundEvent> WAND = register("wand");
    public static final RegistryEntry<SoundEvent> WANDFAIL = register("wandfail");
    public static final RegistryEntry<SoundEvent> ZAP = register("zap");
    public static final RegistryEntry<SoundEvent> CRAFTFAIL = register("craftfail");
    public static final RegistryEntry<SoundEvent> CRYSTAL = register("crystal");
    public static final RegistryEntry<SoundEvent> CAMERATICKS = register("cameraticks");
    public static final RegistryEntry<SoundEvent> JAR = register("jar");
    public static final RegistryEntry<SoundEvent> CAMERACLACK = register("cameraclack");
    public static final RegistryEntry<SoundEvent> LEARN = register("learn");
    public static final RegistryEntry<SoundEvent> WRITE = register("write");
    public static final RegistryEntry<SoundEvent> ERASE = register("erase");
    public static final RegistryEntry<SoundEvent> PAGE = register("page");
    public static final RegistryEntry<SoundEvent> WHISPERS = register("whispers");
    public static final RegistryEntry<SoundEvent> HHOFF = register("hhoff");
    public static final RegistryEntry<SoundEvent> HHON = register("hhon");
    public static final RegistryEntry<SoundEvent> KEY = register("key");
    public static final RegistryEntry<SoundEvent> BUBBLE = register("bubble");
    public static final RegistryEntry<SoundEvent> SPILL = register("spill");
    public static final RegistryEntry<SoundEvent> ALEMBICKNOCK = register("alembicknock");
    public static final RegistryEntry<SoundEvent> CREAK = register("creak");
    public static final RegistryEntry<SoundEvent> SQUEEK = register("squeek");
    public static final RegistryEntry<SoundEvent> TOOL = register("tool");
    public static final RegistryEntry<SoundEvent> PUMP = register("pump");
    public static final RegistryEntry<SoundEvent> INFUSER = register("infuser");
    public static final RegistryEntry<SoundEvent> INFUSERSTART = register("infuserstart");
    public static final RegistryEntry<SoundEvent> CRAFTSTART = register("craftstart");
    public static final RegistryEntry<SoundEvent> GORE = register("gore");
    public static final RegistryEntry<SoundEvent> GOLEM_IRON_SHOOT = register("golemironshoot");
    public static final RegistryEntry<SoundEvent> UPGRADE = register("upgrade");
    public static final RegistryEntry<SoundEvent> FIRELOOP = register("fireloop");
    public static final RegistryEntry<SoundEvent> ICE = register("ice");
    public static final RegistryEntry<SoundEvent> JACOBS = register("jacobs");
    public static final RegistryEntry<SoundEvent> SHOCK = register("shock");
    public static final RegistryEntry<SoundEvent> RUMBLE = register("rumble");
    public static final RegistryEntry<SoundEvent> RUNIC_SHIELD_EFFECT = register("runic_shield_effect");
    public static final RegistryEntry<SoundEvent> RUNIC_SHIELD_CHARGE = register("runic_shield_charge");
    public static final RegistryEntry<SoundEvent> WIND = register("wind");
    public static final RegistryEntry<SoundEvent> SWING = register("swing");
    public static final RegistryEntry<SoundEvent> DOORFAIL = register("doorfail");
    public static final RegistryEntry<SoundEvent> BRAIN = register("brain");
    public static final RegistryEntry<SoundEvent> HEARTBEAT = register("heartbeat");
    public static final RegistryEntry<SoundEvent> ROOTS = register("roots");
    public static final RegistryEntry<SoundEvent> PECH_IDLE = register("pech_idle");
    public static final RegistryEntry<SoundEvent> PECH_HIT = register("pech_hit");
    public static final RegistryEntry<SoundEvent> PECH_DEATH = register("pech_death");
    public static final RegistryEntry<SoundEvent> PECH_TRADE = register("pech_trade");
    public static final RegistryEntry<SoundEvent> PECH_CHARGE = register("pech_charge");
    public static final RegistryEntry<SoundEvent> WISPLIVE = register("wisplive");
    public static final RegistryEntry<SoundEvent> WISPDEAD = register("wispdead");
    public static final RegistryEntry<SoundEvent> TENTACLE = register("tentacle");
    public static final RegistryEntry<SoundEvent> SWARM = register("swarm");
    public static final RegistryEntry<SoundEvent> SWARM_ATTACK = register("swarmattack");
    public static final RegistryEntry<SoundEvent> CRAB_CLAW = register("crabclaw");
    public static final RegistryEntry<SoundEvent> CRAB_DEATH = register("crabdeath");
    public static final RegistryEntry<SoundEvent> CRAB_TALK = register("crabtalk");
    public static final RegistryEntry<SoundEvent> ELDRITCH_GUARDIAN_IDLE = register("egidle");
    public static final RegistryEntry<SoundEvent> ELDRITCH_GUARDIAN_ATTACK = register("egattack");
    public static final RegistryEntry<SoundEvent> ELDRITCH_GUARDIAN_DEATH = register("egdeath");
    public static final RegistryEntry<SoundEvent> ELDRITCH_GUARDIAN_SCREECH = register("egscreech");
    public static final RegistryEntry<SoundEvent> CHANT = register("chant");
    public static final RegistryEntry<SoundEvent> EVIL_PORTAL = register("evilportal");
    public static final RegistryEntry<SoundEvent> FLY = register("fly");

    private ModSounds() {
    }

    private static RegistryEntry<SoundEvent> register(String name) {
        var id = Thaumcraft.id(name);
        SoundEvent sound = Registry.register(BuiltInRegistries.SOUND_EVENT, id, SoundEvent.createVariableRangeEvent(id));
        return new RegistryEntry<>(id, sound);
    }

    public static void register() {
        // Entries are registered eagerly when this class is initialized.
    }
}
