package com.barneyq.fu.creatureplus;

import com.barneyq.fu.creatureplus.weapons.WeaponMastery;
import net.fabricmc.api.ModInitializer;

public class FUCreaturePlus implements ModInitializer {
    public static final String MOD_ID = "fu_creature_plus";

    @Override
    public void onInitialize() {
        WeaponMastery.initialize();
    }
}
