package com.yourname.deadhorizon.item;

import com.google.common.collect.ImmutableMultimap;
import com.google.common.collect.Multimap;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Tiers;
import net.minecraftforge.common.ForgeMod;

import java.util.UUID;

public class MeleeItem extends SwordItem {
    private static final UUID REACH = UUID.fromString("7f2b4c1e-9a53-4d8b-b1c6-2e5a9d0f4a11");
    private final double reach;
    private final float knockback;

    public MeleeItem(Properties props, int damage, float speed, double reach, float knockback) {
        super(Tiers.IRON, damage, speed, props);
        this.reach = reach;
        this.knockback = knockback;
    }

    @Override
    public Multimap<Attribute, AttributeModifier> getDefaultAttributeModifiers(EquipmentSlot slot) {
        if (slot != EquipmentSlot.MAINHAND) return super.getDefaultAttributeModifiers(slot);
        return ImmutableMultimap.<Attribute, AttributeModifier>builder()
                .putAll(super.getDefaultAttributeModifiers(slot))
                .put(ForgeMod.ENTITY_REACH.get(),
                        new AttributeModifier(REACH, "Weapon reach", reach, AttributeModifier.Operation.ADDITION))
                .build();
    }

    @Override
    public boolean hurtEnemy(ItemStack stack, LivingEntity target, LivingEntity attacker) {
        if (knockback > 0) {
            float yaw = attacker.getYRot() * Mth.DEG_TO_RAD;
            target.knockback(knockback, Mth.sin(yaw), -Mth.cos(yaw));
        }
        return super.hurtEnemy(stack, target, attacker);
    }
}
