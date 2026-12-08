package com.example.smpqol;

import net.fabricmc.api.ModInitializer;

public final class SmpQolMod implements ModInitializer {
    public static final String MOD_ID = "smpqol";

    @Override
    public void onInitialize() {
        ModCommands.init();
        ModEvents.init();
    }
}
