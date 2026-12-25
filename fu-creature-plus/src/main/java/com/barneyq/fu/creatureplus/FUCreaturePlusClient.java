package com.barneyq.fu.creatureplus;

import com.barneyq.fu.creatureplus.weapons.WeaponClass;
import com.barneyq.fu.creatureplus.weapons.WeaponMastery;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.item.v1.ItemTooltipCallback;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;

public class FUCreaturePlusClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ItemTooltipCallback.EVENT.register((stack, context, type, lines) -> {
            WeaponClass weapon = WeaponClass.fromStack(stack);
            if (weapon == null || Minecraft.getInstance().player == null) {
                return;
            }

            int points = WeaponMastery.points(Minecraft.getInstance().player, weapon);
            int rank = WeaponMastery.rank(points);
            int next = WeaponMastery.nextThreshold(rank);

            String title = weapon.displayName() + "熟练"
                    + (rank == 0 ? "" : " " + WeaponMastery.rankName(rank));
            lines.add(Component.literal(title).withStyle(ChatFormatting.GOLD));
            lines.add(Component.literal("击杀进度：" + points + "/" + next)
                    .withStyle(ChatFormatting.GRAY));
            lines.add(Component.literal("主要猎物：" + weapon.preyDescription() + "（×2）")
                    .withStyle(ChatFormatting.DARK_GRAY));

            if (rank < WeaponMastery.MAX_RANK) {
                String damage = weapon.isMeleeWeapon() ? " +0.5 伤害" : " +0.1 投射伤害";
                String nextPerk = "";
                int nextRank = rank + 1;
                if (nextRank == 2) {
                    nextPerk = "，" + weapon.rankTwoPerk();
                } else if (nextRank == 4) {
                    nextPerk = "，" + weapon.rankFourPerk();
                }
                lines.add(Component.literal("下一级：" + damage + nextPerk)
                        .withStyle(ChatFormatting.YELLOW));
            } else {
                lines.add(Component.literal("已满级").withStyle(ChatFormatting.GREEN));
            }
        });
    }
}
