package com.yourname.deadhorizon.registry;

import com.yourname.deadhorizon.DeadHorizon;
import com.yourname.deadhorizon.effect.AilmentEffect;
import net.minecraft.world.effect.MobEffect;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class ModEffects {
    public static final DeferredRegister<MobEffect> EFFECTS =
            DeferredRegister.create(ForgeRegistries.MOB_EFFECTS, DeadHorizon.MOD_ID);

    public static final RegistryObject<MobEffect> BLEEDING =
            EFFECTS.register("bleeding", () -> new AilmentEffect(0xA01010, 80));
    public static final RegistryObject<MobEffect> INFECTION =
            EFFECTS.register("infection", () -> new AilmentEffect(0x5A8F29, 0));
}
