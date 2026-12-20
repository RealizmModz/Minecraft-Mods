package com.realizmmodz.smartsurvival;

import net.neoforged.neoforge.common.ModConfigSpec;

public final class SurvivalConfig {
    private static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();
    public static final ModConfigSpec.BooleanValue PROTECT_TOOLS = BUILDER
        .comment("Prevent block breaking when a damageable tool is near breaking.")
        .define("protectTools", true);
    public static final ModConfigSpec.IntValue MINIMUM_DURABILITY = BUILDER
        .comment("Block breaking when remaining durability is at or below this value.")
        .defineInRange("minimumDurability", 2, 1, 100);
    public static final ModConfigSpec.BooleanValue VEIN_MINING = BUILDER
        .comment("Sneak while mining ore to mine connected matching ore blocks.")
        .define("veinMining", true);
    public static final ModConfigSpec.IntValue MAX_VEIN_BLOCKS = BUILDER
        .comment("Maximum blocks in one vein, including the initially mined block.")
        .defineInRange("maxVeinBlocks", 16, 2, 64);
    public static final ModConfigSpec.BooleanValue TREE_FELLING = BUILDER
        .comment("Sneak while breaking a log near leaves to fell connected matching logs.")
        .define("treeFelling", true);
    public static final ModConfigSpec.IntValue MAX_TREE_LOGS = BUILDER
        .comment("Maximum logs per tree, including the first broken log.")
        .defineInRange("maxTreeLogs", 32, 2, 128);
    public static final ModConfigSpec SPEC = BUILDER.build();
    private SurvivalConfig() {}
}
