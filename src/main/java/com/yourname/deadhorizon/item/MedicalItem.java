package com.yourname.deadhorizon.item;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.*;
import net.minecraft.world.level.Level;
import net.minecraftforge.registries.RegistryObject;

public class MedicalItem extends Item {
    private final RegistryObject<MobEffect> cures;
    private final float heal;
    private final int useTicks;

    public MedicalItem(Properties props, RegistryObject<MobEffect> cures, float heal, int useTicks) {
        super(props);
        this.cures = cures;
        this.heal = heal;
        this.useTicks = useTicks;
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        boolean needed = player.hasEffect(cures.get()) || (heal > 0 && player.isHurt());
        if (!needed) {
            return InteractionResultHolder.fail(player.getItemInHand(hand));
        }
        return ItemUtils.startUsingInstantly(level, player, hand);
    }

    @Override
    public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity user) {
        if (!level.isClientSide) {
            user.removeEffect(cures.get());
            if (heal > 0) user.heal(heal);
            if (!(user instanceof Player player && player.isCreative())) stack.shrink(1);
        }
        return stack;
    }

    @Override
    public int getUseDuration(ItemStack stack) {
        return useTicks;
    }

    @Override
    public UseAnim getUseAnimation(ItemStack stack) {
        return UseAnim.BOW;
    }
}
