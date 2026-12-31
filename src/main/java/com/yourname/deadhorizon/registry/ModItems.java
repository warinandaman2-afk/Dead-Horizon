package com.yourname.deadhorizon.registry;

import com.yourname.deadhorizon.DeadHorizon;
import net.minecraft.world.item.Item;
import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;

public final class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, DeadHorizon.MOD_ID);

    public static final RegistryObject<Item> SCRAP_METAL =
            ITEMS.register("scrap_metal", () -> new Item(new Item.Properties()));
}
