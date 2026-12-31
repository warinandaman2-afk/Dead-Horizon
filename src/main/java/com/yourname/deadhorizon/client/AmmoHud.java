package com.yourname.deadhorizon.client;

import com.yourname.deadhorizon.DeadHorizon;
import com.yourname.deadhorizon.item.GunItem;
import net.minecraft.client.Minecraft;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RegisterGuiOverlaysEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = DeadHorizon.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public final class AmmoHud {
    @SubscribeEvent
    public static void register(RegisterGuiOverlaysEvent event) {
        event.registerAboveAll("ammo", (gui, graphics, partialTick, width, height) -> {
            Minecraft mc = Minecraft.getInstance();
            if (mc.player == null || mc.options.hideGui) return;
            ItemStack stack = mc.player.getMainHandItem();
            if (!(stack.getItem() instanceof GunItem gun)) return;
            int loaded = stack.getOrCreateTag().getInt("Ammo");
            String text = stack.getOrCreateTag().getInt("Reload") > 0 ? "RELOADING"
                    : stack.getOrCreateTag().getBoolean("Jammed") ? "JAMMED [R]"
                    : loaded + " / " + gun.countAmmo(mc.player);
            int x = width - 110, y = height - 40;
            graphics.fill(x, y, x + 100, y + 26, 0x90000000);
            graphics.drawString(mc.font, text, x + 8, y + 6, loaded == 0 ? 0xFF5555 : 0xFFFFFF);
            graphics.fill(x + 8, y + 18, x + 92, y + 21, 0xFF444444);
            graphics.fill(x + 8, y + 18, x + 8 + 84 * loaded / gun.magazine, y + 21, 0xFFE0B040);
        });
    }
}
