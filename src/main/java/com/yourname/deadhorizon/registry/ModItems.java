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

    public static final RegistryObject<Item> BANDAGE = ITEMS.register("bandage", () ->
            new com.yourname.deadhorizon.item.MedicalItem(new Item.Properties().stacksTo(16),
                    ModEffects.BLEEDING, 4.0F, 40));

    public static final RegistryObject<Item> ANTIBIOTICS = ITEMS.register("antibiotics", () ->
            new com.yourname.deadhorizon.item.MedicalItem(new Item.Properties().stacksTo(8),
                    ModEffects.INFECTION, 0.0F, 32));
}
