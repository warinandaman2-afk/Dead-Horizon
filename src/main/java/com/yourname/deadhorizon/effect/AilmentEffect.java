package com.yourname.deadhorizon.effect;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;

import java.util.ArrayList;
import java.util.List;

public class AilmentEffect extends MobEffect {
    private final int damageInterval;

    public AilmentEffect(int color, int damageInterval) {
        super(MobEffectCategory.HARMFUL, color);
        this.damageInterval = damageInterval;
    }

    @Override
    public boolean isDurationEffectTick(int duration, int amplifier) {
        return damageInterval > 0 && duration % damageInterval == 0;
    }

    @Override
    public void applyEffectTick(LivingEntity entity, int amplifier) {
        entity.hurt(entity.damageSources().magic(), 1.0F);
    }

    /** Milk doesn't cure these. */
    @Override
    public List<ItemStack> getCurativeItems() {
        return new ArrayList<>();
    }
}
