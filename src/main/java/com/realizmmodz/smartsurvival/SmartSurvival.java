package com.realizmmodz.smartsurvival;

import net.neoforged.fml.common.Mod;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.config.ModConfig;

@Mod(SmartSurvival.MOD_ID)
public final class SmartSurvival {
    public static final String MOD_ID = "smartsurvival";

    public SmartSurvival(ModContainer container) {
        container.registerConfig(ModConfig.Type.COMMON, SurvivalConfig.SPEC);
    }
}
