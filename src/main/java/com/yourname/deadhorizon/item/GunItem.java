package com.yourname.deadhorizon.item;

import com.yourname.deadhorizon.entity.ai.Noise;
import com.yourname.deadhorizon.entity.projectile.BulletEntity;
import com.yourname.deadhorizon.registry.ModSounds;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.registries.RegistryObject;

public class GunItem extends Item {
    private final RegistryObject<Item> ammo;
    private final int magazine, cooldown, pellets, reloadTicks;
    private final float damage, spread, recoil;

    public GunItem(Properties props, RegistryObject<Item> ammo, int magazine, int cooldown,
                   int pellets, int reloadTicks, float damage, float spread, float recoil) {
        super(props);
        this.ammo = ammo;
        this.magazine = magazine;
        this.cooldown = cooldown;
        this.pellets = pellets;
        this.reloadTicks = reloadTicks;
        this.damage = damage;
        this.spread = spread;
        this.recoil = recoil;
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (hand != InteractionHand.MAIN_HAND || stack.getOrCreateTag().getInt("Reload") > 0) {
            return InteractionResultHolder.fail(stack);
        }
        int loaded = stack.getOrCreateTag().getInt("Ammo");
        boolean jammed = stack.getOrCreateTag().getBoolean("Jammed");
        player.getCooldowns().addCooldown(this, cooldown);

        if (jammed || loaded <= 0) {
            if (!level.isClientSide) {
                level.playSound(null, player.blockPosition(), SoundEvents.DISPENSER_FAIL,
                        SoundSource.PLAYERS, 1.0F, 1.5F);
                player.displayClientMessage(Component.translatable(
                        jammed ? "message.deadhorizon.jammed" : "message.deadhorizon.empty"), true);
            }
            return InteractionResultHolder.consume(stack);
        }

        if (level.isClientSide) {
            player.setXRot(player.getXRot() - recoil);
            return InteractionResultHolder.consume(stack);
        }

        for (int i = 0; i < pellets; i++) {
            BulletEntity bullet = new BulletEntity(player, level, damage);
            bullet.shootFromRotation(player, player.getXRot(), player.getYRot(), 0, 5.0F, spread);
            level.addFreshEntity(bullet);
        }
        Vec3 muzzle = player.getEyePosition().add(player.getLookAngle().scale(1.2));
        ((ServerLevel) level).sendParticles(ParticleTypes.FLAME, muzzle.x, muzzle.y - 0.2, muzzle.z,
                3, 0.02, 0.02, 0.02, 0.01);
        level.playSound(null, player.blockPosition(), ModSounds.GUNSHOT.get(),
                SoundSource.PLAYERS, 2.0F, 1.0F);
        Noise.alert((ServerLevel) level, player.blockPosition(), 64);

        if (!player.isCreative()) {
            stack.getOrCreateTag().putInt("Ammo", loaded - 1);
            // Jams get more likely as the gun wears out.
            float wear = (float) stack.getDamageValue() / stack.getMaxDamage();
            if (level.random.nextFloat() < 0.005F + wear * 0.08F) {
                stack.getOrCreateTag().putBoolean("Jammed", true);
            }
            stack.hurtAndBreak(1, player, p -> p.broadcastBreakEvent(hand));
        }
        player.displayClientMessage(Component.literal(
                stack.getOrCreateTag().getInt("Ammo") + " / " + magazine), true);
        return InteractionResultHolder.consume(stack);
    }

    /** Server side: starts a reload, or clears a jam. */
    public void startReload(Player player, ItemStack stack) {
        if (stack.getOrCreateTag().getInt("Reload") > 0) return;
        boolean jammed = stack.getOrCreateTag().getBoolean("Jammed");
        if (!jammed && (stack.getOrCreateTag().getInt("Ammo") >= magazine || countAmmo(player) == 0)) return;
        stack.getOrCreateTag().putInt("Reload", reloadTicks);
        player.level().playSound(null, player.blockPosition(), SoundEvents.IRON_DOOR_OPEN,
                SoundSource.PLAYERS, 0.6F, 1.8F);
        player.displayClientMessage(Component.translatable("message.deadhorizon.reloading"), true);
    }

    private int countAmmo(Player player) {
        int total = 0;
        for (ItemStack s : player.getInventory().items) {
            if (s.is(ammo.get())) total += s.getCount();
        }
        return total;
    }

    @Override
    public void inventoryTick(ItemStack stack, Level level, Entity entity, int slot, boolean selected) {
        if (level.isClientSide || !(entity instanceof Player player) || !stack.hasTag()) return;
        int left = stack.getTag().getInt("Reload");
        if (left <= 0) return;
        if (!selected) {
            stack.getTag().putInt("Reload", 0);
            return;
        }
        stack.getTag().putInt("Reload", left - 1);
        if (left > 1) return;

        if (stack.getTag().getBoolean("Jammed")) {
            stack.getTag().putBoolean("Jammed", false);
        } else {
            int need = magazine - stack.getTag().getInt("Ammo");
            for (ItemStack s : player.getInventory().items) {
                if (need <= 0) break;
                if (s.is(ammo.get())) {
                    int take = Math.min(need, s.getCount());
                    s.shrink(take);
                    need -= take;
                }
            }
            stack.getTag().putInt("Ammo", magazine - need);
        }
        player.displayClientMessage(Component.literal(
                stack.getTag().getInt("Ammo") + " / " + magazine), true);
    }

    @Override
    public boolean shouldCauseReequipAnimation(ItemStack oldStack, ItemStack newStack, boolean slotChanged) {
        return slotChanged;
    }
}
