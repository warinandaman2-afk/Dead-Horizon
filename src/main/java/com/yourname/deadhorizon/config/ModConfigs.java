package com.yourname.deadhorizon.config;

import net.minecraftforge.common.ForgeConfigSpec;

public final class ModConfigs {
    public static final ForgeConfigSpec SPEC;
    public static final ForgeConfigSpec.IntValue BLOOD_MOON_INTERVAL;
    public static final ForgeConfigSpec.BooleanValue ZOMBIES_BREAK_BLOCKS;

    static {
        ForgeConfigSpec.Builder b = new ForgeConfigSpec.Builder();
        BLOOD_MOON_INTERVAL = b.comment("Days between Blood Moons")
                .defineInRange("bloodMoonInterval", 10, 1, 1000);
        ZOMBIES_BREAK_BLOCKS = b.comment("Allow zombies to break weak blocks")
                .define("zombiesBreakBlocks", true);
        SPEC = b.build();
    }
}
