package com.yourname.deadhorizon.item;

import com.yourname.deadhorizon.entity.ai.Noise;
import com.yourname.deadhorizon.registry.ModSounds;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.*;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.*;
import net.minecraftforge.client.extensions.common.IClientItemExtensions;
import net.minecraftforge.registries.RegistryObject;
import org.joml.Vector3f;

import java.util.function.Consumer;

public class GunItem extends Item {
    private final RegistryObject<Item> ammo;
    public final int magazine, cooldown;
    private final int pellets, reloadTicks;
    private final float damage, spread, pitch;
    public final float recoil, zoom;
    public final boolean automatic;

    public GunItem(Properties props, RegistryObject<Item> ammo, int magazine, int cooldown, int pellets,
                   int reloadTicks, float damage, float spread, float recoil,
                   boolean automatic, float zoom, float pitch) {
        super(props);
        this.ammo = ammo;
        this.magazine = magazine;
        this.cooldown = cooldown;
        this.pellets = pellets;
        this.reloadTicks = reloadTicks;
        this.damage = damage;
        this.spread = spread;
        this.recoil = recoil;
        this.automatic = automatic;
        this.zoom = zoom;
        this.pitch = pitch;
    }

    public static boolean canFire(ItemStack stack) {
        return stack.getOrCreateTag().getInt("Ammo") > 0 && !stack.getOrCreateTag().getBoolean("Jammed")
                && stack.getOrCreateTag().getInt("Reload") <= 0;
    }

    /** Server side. Called for every shot the client asks for. */
    public void shoot(ServerPlayer player, ItemStack stack, boolean aiming) {
        ServerLevel level = player.serverLevel();
        long now = level.getGameTime();
        long last = stack.getOrCreateTag().getLong("LastShot");
        if (now >= last && now - last < cooldown - 1) return;
        if (stack.getTag().getInt("Reload") > 0) return;
        stack.getTag().putLong("LastShot", now);

        if (!canFire(stack)) {
            level.playSound(null, player.blockPosition(), SoundEvents.DISPENSER_FAIL,
                    SoundSource.PLAYERS, 1.0F, 1.6F);
            if (!stack.getTag().getBoolean("Jammed")) startReload(player, stack);
            else player.displayClientMessage(Component.translatable("message.deadhorizon.jammed"), true);
            return;
        }

        float cone = spread * (aiming ? 0.3F : 1.0F) + (player.isSprinting() ? 3.0F : 0.0F);
        Vec3 eye = player.getEyePosition();
        Vec3 look = player.getLookAngle();
        Vec3 side = look.cross(new Vec3(0, 1, 0)).normalize();
        Vec3 muzzle = eye.add(look.scale(1.1)).add(side.scale(aiming ? 0 : 0.22)).add(0, -0.18, 0);
        for (int i = 0; i < pellets; i++) {
            Vec3 dir = look.add(level.random.nextGaussian() * cone * 0.0087,
                    level.random.nextGaussian() * cone * 0.0087,
                    level.random.nextGaussian() * cone * 0.0087).normalize();
            trace(level, player, eye, dir, muzzle);
        }

        // Muzzle flash, smoke and an ejected spark.
        level.sendParticles(ParticleTypes.FLAME, muzzle.x, muzzle.y, muzzle.z, 4, 0.03, 0.03, 0.03, 0.02);
        level.sendParticles(ParticleTypes.SMOKE, muzzle.x, muzzle.y, muzzle.z, 5, 0.05, 0.05, 0.05, 0.02);
        level.sendParticles(new DustParticleOptions(new Vector3f(1.0F, 0.75F, 0.2F), 1.4F),
                muzzle.x, muzzle.y, muzzle.z, 6, 0.08, 0.08, 0.08, 0);
        level.playSound(null, player.blockPosition(), ModSounds.GUNSHOT.get(), SoundSource.PLAYERS, 2.0F, pitch);
        level.playSound(null, player.blockPosition(), SoundEvents.FIREWORK_ROCKET_BLAST,
                SoundSource.PLAYERS, 1.5F, pitch * 0.6F);
        Noise.alert(level, player.blockPosition(), 64);

        if (!player.isCreative()) {
            stack.getTag().putInt("Ammo", stack.getTag().getInt("Ammo") - 1);
            float wear = (float) stack.getDamageValue() / stack.getMaxDamage();
            if (level.random.nextFloat() < 0.002F + wear * 0.05F) stack.getTag().putBoolean("Jammed", true);
            stack.hurtAndBreak(1, player, p -> p.broadcastBreakEvent(InteractionHand.MAIN_HAND));
        }
    }

    private void trace(ServerLevel level, ServerPlayer player, Vec3 eye, Vec3 dir, Vec3 muzzle) {
        Vec3 end = eye.add(dir.scale(96));
        BlockHitResult wall = level.clip(new ClipContext(eye, end, ClipContext.Block.COLLIDER,
                ClipContext.Fluid.NONE, player));
        if (wall.getType() != HitResult.Type.MISS) end = wall.getLocation();

        LivingEntity target = null;
        Vec3 point = end;
        for (LivingEntity e : level.getEntitiesOfClass(LivingEntity.class, new AABB(eye, end).inflate(1),
                e -> e != player && e.isAlive() && !e.isSpectator())) {
            Vec3 hit = e.getBoundingBox().inflate(0.1).clip(eye, end).orElse(null);
            if (hit != null && eye.distanceToSqr(hit) < eye.distanceToSqr(point)) {
                target = e;
                point = hit;
            }
        }

        Vec3 path = point.subtract(muzzle);
        DustParticleOptions tracer = new DustParticleOptions(new Vector3f(1.0F, 0.9F, 0.45F), 0.45F);
        for (double d = 1.0; d < path.length(); d += 1.2) {
            Vec3 p = muzzle.add(path.normalize().scale(d));
            level.sendParticles(tracer, p.x, p.y, p.z, 1, 0, 0, 0, 0);
        }

        if (target != null) {
            boolean head = point.y > target.getEyeY() - 0.2;
            target.invulnerableTime = 0;
            target.hurt(level.damageSources().playerAttack(player), head ? damage * 1.75F : damage);
            level.sendParticles(new DustParticleOptions(new Vector3f(0.55F, 0.0F, 0.0F), 1.3F),
                    point.x, point.y, point.z, head ? 25 : 10, 0.12, 0.12, 0.12, 0);
            level.sendParticles(ParticleTypes.DAMAGE_INDICATOR, point.x, point.y, point.z,
                    head ? 6 : 2, 0.1, 0.1, 0.1, 0.15);
            player.playNotifySound(SoundEvents.ARROW_HIT_PLAYER, SoundSource.PLAYERS, 0.6F, head ? 2.0F : 1.2F);
        } else if (wall.getType() != HitResult.Type.MISS) {
            BlockState state = level.getBlockState(wall.getBlockPos());
            level.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, state),
                    point.x, point.y, point.z, 12, 0.08, 0.08, 0.08, 0.1);
            level.sendParticles(ParticleTypes.SMOKE, point.x, point.y, point.z, 3, 0.03, 0.03, 0.03, 0.01);
            level.playSound(null, wall.getBlockPos(), state.getSoundType().getHitSound(),
                    SoundSource.BLOCKS, 0.8F, 1.4F);
        }
    }

    public void startReload(Player player, ItemStack stack) {
        if (stack.getOrCreateTag().getInt("Reload") > 0) return;
        boolean jammed = stack.getOrCreateTag().getBoolean("Jammed");
        if (!jammed && (stack.getOrCreateTag().getInt("Ammo") >= magazine || countAmmo(player) == 0)) return;
        stack.getOrCreateTag().putInt("Reload", reloadTicks);
        player.level().playSound(null, player.blockPosition(), SoundEvents.IRON_TRAPDOOR_OPEN,
                SoundSource.PLAYERS, 0.8F, 1.7F);
    }

    public int countAmmo(Player player) {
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
        level.playSound(null, player.blockPosition(), SoundEvents.IRON_TRAPDOOR_CLOSE,
                SoundSource.PLAYERS, 0.8F, 1.8F);
    }

    @Override
    public boolean shouldCauseReequipAnimation(ItemStack oldStack, ItemStack newStack, boolean slotChanged) {
        return slotChanged;
    }

    @Override
    public boolean onEntitySwing(ItemStack stack, LivingEntity entity) {
        return true;
    }

    @Override
    public boolean onLeftClickEntity(ItemStack stack, Player player, Entity entity) {
        return true;
    }

    @Override
    public boolean canAttackBlock(BlockState state, Level level, BlockPos pos, Player player) {
        return false;
    }

    @Override
    public void initializeClient(Consumer<IClientItemExtensions> consumer) {
        consumer.accept(new IClientItemExtensions() {
            @Override
            public HumanoidModel.ArmPose getArmPose(LivingEntity entity, InteractionHand hand, ItemStack stack) {
                return HumanoidModel.ArmPose.CROSSBOW_HOLD;
            }
        });
    }
}
