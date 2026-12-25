package com.barneyq.fu.bows;

import net.fabricmc.api.ModInitializer;

public final class FUBows implements ModInitializer {
    public static final String MOD_ID = "fu_bows";

    @Override
    public void onInitialize() {
        ModItems.init();
    }
}
