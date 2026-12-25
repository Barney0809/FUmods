package com.barneyq.fu.creatureplus.weapons;

import com.barneyq.fu.creatureplus.FUCreaturePlus;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.serialization.Codec;
import net.fabricmc.fabric.api.attachment.v1.AttachmentRegistry;
import net.fabricmc.fabric.api.attachment.v1.AttachmentSyncPredicate;
import net.fabricmc.fabric.api.attachment.v1.AttachmentTarget;
import net.fabricmc.fabric.api.attachment.v1.AttachmentType;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.ChatFormatting;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.protocol.game.ClientboundSetSubtitleTextPacket;
import net.minecraft.network.protocol.game.ClientboundSetTitleTextPacket;
import net.minecraft.network.protocol.game.ClientboundSetTitlesAnimationPacket;
import net.minecraft.resources.Identifier;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.TagKey;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

import java.util.EnumMap;
import java.util.Map;

/**
 * Server-authoritative weapon mastery.
 *
 * <p>Progress is stored as seven synced player attachments. Fabric handles
 * persistence, death copying and syncing to the owning client, so the item
 * tooltip can read the same values without a custom packet protocol.</p>
 */
public final class WeaponMastery {
    public static final int MAX_RANK = 4;
    public static final int[] THRESHOLDS = {100, 300, 600, 1500};

    private static final TagKey<EntityType<?>> T1 = TagKey.create(
            Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath("cp", "tier/t1"));
    private static final TagKey<EntityType<?>> T2 = TagKey.create(
            Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath("cp", "tier/t2"));
    private static final TagKey<EntityType<?>> T3 = TagKey.create(
            Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath("cp", "tier/t3"));
    private static final TagKey<EntityType<?>> T4 = TagKey.create(
            Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath("cp", "tier/t4"));

    private static final Map<WeaponClass, AttachmentType<Integer>> ATTACHMENTS = new EnumMap<>(WeaponClass.class);
    private static final Identifier ATTACK_ID = Identifier.fromNamespaceAndPath(FUCreaturePlus.MOD_ID, "mastery_attack_damage");
    private static final Identifier SWEEP_ID = Identifier.fromNamespaceAndPath(FUCreaturePlus.MOD_ID, "mastery_sweep_ratio");
    private static final Identifier RANGE_ID = Identifier.fromNamespaceAndPath(FUCreaturePlus.MOD_ID, "mastery_reach");

    private static boolean initialized;

    private WeaponMastery() {
    }

    public static void initialize() {
        if (initialized) {
            return;
        }
        initialized = true;

        for (WeaponClass weapon : WeaponClass.values()) {
            Identifier id = Identifier.fromNamespaceAndPath(
                    FUCreaturePlus.MOD_ID, "weapon_mastery_" + weapon.id());
            AttachmentType<Integer> type = AttachmentRegistry.<Integer>builder()
                    .persistent(Codec.INT)
                    .copyOnDeath()
                    .initializer(() -> 0)
                    .syncWith(ByteBufCodecs.VAR_INT, AttachmentSyncPredicate.targetOnly())
                    .buildAndRegister(id);
            ATTACHMENTS.put(weapon, type);
        }

        ServerLivingEntityEvents.AFTER_DEATH.register(WeaponMastery::onDeath);
        ServerTickEvents.END_SERVER_TICK.register(WeaponMastery::onServerTick);
        CommandRegistrationCallback.EVENT.register(WeaponMastery::registerCommands);
    }

    public static AttachmentType<Integer> attachment(WeaponClass weapon) {
        return ATTACHMENTS.get(weapon);
    }

    public static int points(Player player, WeaponClass weapon) {
        return ((AttachmentTarget) player).getAttachedOrElse(attachment(weapon), 0);
    }

    public static int points(ServerPlayer player, WeaponClass weapon) {
        return points((Player) player, weapon);
    }

    public static int rank(int points) {
        int rank = 0;
        for (int threshold : THRESHOLDS) {
            if (points >= threshold) {
                rank++;
            } else {
                break;
            }
        }
        return rank;
    }

    public static int rank(Player player, WeaponClass weapon) {
        return rank(points(player, weapon));
    }

    public static int rank(ServerPlayer player, WeaponClass weapon) {
        return rank(points(player, weapon));
    }

    public static String rankName(int rank) {
        return switch (rank) {
            case 0 -> "";
            case 1 -> "I";
            case 2 -> "II";
            case 3 -> "III";
            case 4 -> "IV";
            default -> String.valueOf(rank);
        };
    }

    public static int nextThreshold(int rank) {
        return rank >= MAX_RANK ? THRESHOLDS[THRESHOLDS.length - 1] : THRESHOLDS[rank];
    }

    private static void onDeath(LivingEntity entity, DamageSource source) {
        if (!(entity instanceof Enemy)) {
            return;
        }
        if (!(source.getEntity() instanceof ServerPlayer player)) {
            return;
        }

        WeaponClass weapon = WeaponClass.fromStack(source.getWeaponItem());
        if (weapon == null) {
            weapon = WeaponClass.fromStack(player.getMainHandItem());
        }
        if (weapon == null) {
            return;
        }

        int gained = pointsFor(entity);
        if (weapon.isPrey(entity)) {
            gained *= 2;
        }
        if (gained <= 0) {
            return;
        }

        int oldPoints = points(player, weapon);
        int newPoints = oldPoints + gained;
        int oldRank = rank(oldPoints);
        int newRank = rank(newPoints);

        ((AttachmentTarget) player).setAttached(attachment(weapon), newPoints);
        applyAttributes(player);

        String progress = newPoints + "/" + nextThreshold(newRank);
        player.sendOverlayMessage(Component.literal(
                        weapon.displayName() + " +" + gained + "  " + progress)
                .withStyle(ChatFormatting.GRAY));

        if (newRank > oldRank) {
            player.connection.send(new ClientboundSetTitlesAnimationPacket(10, 60, 20));
            player.connection.send(new ClientboundSetTitleTextPacket(
                    Component.literal(weapon.displayName() + "熟练 " + rankName(newRank))
                            .withStyle(ChatFormatting.GOLD)));
            player.connection.send(new ClientboundSetSubtitleTextPacket(
                    Component.literal("下一级：" + nextThreshold(newRank))
                            .withStyle(ChatFormatting.YELLOW)));
        }
    }

    public static int pointsFor(LivingEntity entity) {
        EntityType<?> type = entity.getType();
        if (type.builtInRegistryHolder().is(T4)) {
            return 10;
        }
        if (type.builtInRegistryHolder().is(T3)) {
            return 4;
        }
        if (type.builtInRegistryHolder().is(T2)) {
            return 2;
        }
        if (type.builtInRegistryHolder().is(T1)) {
            return 1;
        }
        return 1;
    }

    public static double projectileBonus(net.minecraft.world.entity.Entity owner, ItemStack weapon) {
        if (!(owner instanceof ServerPlayer player)) {
            return 0.0;
        }
        WeaponClass weaponClass = WeaponClass.fromStack(weapon);
        if (weaponClass == null || !weaponClass.isRangedWeapon()) {
            return 0.0;
        }
        return rank(player, weaponClass) * 0.1;
    }

    private static void onServerTick(MinecraftServer server) {
        for (ServerPlayer player : server.getPlayerList().getPlayers()) {
            applyAttributes(player);
        }
    }

    private static void applyAttributes(ServerPlayer player) {
        WeaponClass held = WeaponClass.fromStack(player.getMainHandItem());
        int rank = held == null ? 0 : rank(player, held);

        double attackDamage = 0.0;
        if (rank > 0 && held != null && held.isMeleeWeapon()) {
            attackDamage = rank * 0.5;
        }

        double sweepRatio = 0.0;
        if (rank >= 2 && held == WeaponClass.SWORD) {
            sweepRatio = 0.10;
        }

        double reach = 0.0;
        if (rank >= 2 && held == WeaponClass.SPEAR) {
            reach = 0.25;
        }

        setModifier(player, Attributes.ATTACK_DAMAGE, ATTACK_ID, attackDamage);
        setModifier(player, Attributes.SWEEPING_DAMAGE_RATIO, SWEEP_ID, sweepRatio);
        setModifier(player, Attributes.ENTITY_INTERACTION_RANGE, RANGE_ID, reach);
    }

    private static void setModifier(ServerPlayer player, Holder<Attribute> attribute, Identifier id, double amount) {
        AttributeInstance instance = player.getAttribute(attribute);
        if (instance == null) {
            return;
        }
        if (amount <= 0.0) {
            instance.removeModifier(id);
        } else {
            instance.addOrUpdateTransientModifier(
                    new AttributeModifier(id, amount, AttributeModifier.Operation.ADD_VALUE));
        }
    }

    private static void registerCommands(CommandDispatcher<CommandSourceStack> dispatcher,
                                         net.minecraft.commands.CommandBuildContext context,
                                         Commands.CommandSelection selection) {
        dispatcher.register(Commands.literal("cp")
                .then(Commands.literal("mastery").executes(context1 -> {
                    ServerPlayer player = context1.getSource().getPlayerOrException();
                    player.sendSystemMessage(Component.literal("武器熟练度").withStyle(ChatFormatting.GOLD));
                    for (WeaponClass weapon : WeaponClass.values()) {
                        int points = points(player, weapon);
                        int rank = rank(points);
                        String rankText = rank == 0 ? "未入门" : "Lv." + rankName(rank);
                        player.sendSystemMessage(Component.literal(
                                        " " + weapon.displayName() + "  " + rankText
                                                + "  " + points + "/" + nextThreshold(rank)
                                                + "  猎物：" + weapon.preyDescription())
                                .withStyle(rank == 0 ? ChatFormatting.GRAY : ChatFormatting.YELLOW));
                    }
                    return 1;
                })));
    }
}
