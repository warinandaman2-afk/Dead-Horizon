package com.yourname.deadhorizon.registry;

import com.yourname.deadhorizon.DeadHorizon;
import net.minecraft.sounds.SoundEvent;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;

public final class ModSounds {
    public static final DeferredRegister<SoundEvent> SOUNDS =
            DeferredRegister.create(ForgeRegistries.SOUND_EVENTS, DeadHorizon.MOD_ID);

    public static final net.minecraftforge.registries.RegistryObject<SoundEvent> GUNSHOT =
            SOUNDS.register("gunshot", () -> SoundEvent.createVariableRangeEvent(DeadHorizon.id("gunshot")));
}
