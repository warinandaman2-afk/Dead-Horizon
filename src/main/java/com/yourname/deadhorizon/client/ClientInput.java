package com.yourname.deadhorizon.client;

import com.yourname.deadhorizon.DeadHorizon;
import com.yourname.deadhorizon.item.GunItem;
import com.yourname.deadhorizon.network.ModNetwork;
import com.yourname.deadhorizon.network.ReloadPacket;
import com.yourname.deadhorizon.network.ShootPacket;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.*;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = DeadHorizon.MOD_ID, value = Dist.CLIENT)
public final class ClientInput {
    private static int wait;
    private static boolean held;
    private static float pendingRecoil, kick;

    private static ItemStack gunInHand() {
        LocalPlayer player = Minecraft.getInstance().player;
        if (player == null || !(player.getMainHandItem().getItem() instanceof GunItem)) return null;
        return player.getMainHandItem();
    }

    private static boolean aiming() {
        Minecraft mc = Minecraft.getInstance();
        return mc.screen == null && gunInHand() != null && mc.options.keyUse.isDown();
    }

    @SubscribeEvent
    public static void click(InputEvent.InteractionKeyMappingTriggered event) {
        if (gunInHand() != null && (event.isAttack() || event.isUseItem())) {
            // Right click still opens doors and chests when you look at them.
            if (event.isUseItem() && Minecraft.getInstance().hitResult != null
                    && Minecraft.getInstance().hitResult.getType() == net.minecraft.world.phys.HitResult.Type.BLOCK) return;
            event.setSwingHand(false);
            event.setCanceled(true);
        }
    }

    @SubscribeEvent
    public static void tick(TickEvent.ClientTickEvent event) {
        if (event.phase != TickEvent.Phase.END) return;
        Minecraft mc = Minecraft.getInstance();
        while (ClientSetup.RELOAD.consumeClick()) ModNetwork.toServer(new ReloadPacket());
        if (wait > 0) wait--;
        kick *= 0.6F;
        LocalPlayer player = mc.player;
        if (player == null) return;

        float step = pendingRecoil * 0.5F;
        pendingRecoil -= step;
        player.setXRot(player.getXRot() - step);

        ItemStack stack = gunInHand();
        boolean down = mc.screen == null && mc.options.keyAttack.isDown();
        if (stack != null && down && wait == 0) {
            GunItem gun = (GunItem) stack.getItem();
            if (gun.automatic || !held) {
                wait = gun.cooldown;
                ModNetwork.toServer(new ShootPacket(aiming()));
                if (GunItem.canFire(stack)) {
                    pendingRecoil += gun.recoil * (aiming() ? 0.6F : 1.0F);
                    player.setYRot(player.getYRot() + (player.getRandom().nextFloat() - 0.5F) * gun.recoil * 0.5F);
                    kick = Math.min(0.25F, 0.05F + gun.recoil * 0.025F);
                }
                held = true;
            }
        }
        if (!down) held = false;
    }

    @SubscribeEvent
    public static void zoom(ComputeFovModifierEvent event) {
        if (aiming()) {
            GunItem gun = (GunItem) gunInHand().getItem();
            event.setNewFovModifier(event.getNewFovModifier() * gun.zoom);
        }
    }

    @SubscribeEvent
    public static void hand(RenderHandEvent event) {
        ItemStack stack = gunInHand();
        if (stack == null) return;
        if (event.getHand() != net.minecraft.world.InteractionHand.MAIN_HAND) return;
        boolean reloading = stack.getOrCreateTag().getInt("Reload") > 0;
        if (aiming()) event.getPoseStack().translate(-0.38, 0.12, 0);
        event.getPoseStack().translate(0, reloading ? -0.25 : kick * 0.2, kick);
    }
}
