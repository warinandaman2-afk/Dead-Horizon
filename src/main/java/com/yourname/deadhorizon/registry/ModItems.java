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

    public static final RegistryObject<Item> PISTOL_AMMO =
            ITEMS.register("pistol_ammo", () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> RIFLE_AMMO =
            ITEMS.register("rifle_ammo", () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> SHOTGUN_SHELL =
            ITEMS.register("shotgun_shell", () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> PISTOL = ITEMS.register("pistol", () ->
            new com.yourname.deadhorizon.item.GunItem(new Item.Properties().durability(400),
                    PISTOL_AMMO, 12, 6, 1, 30, 6F, 1.0F, 2.0F));

    public static final RegistryObject<Item> RIFLE = ITEMS.register("rifle", () ->
            new com.yourname.deadhorizon.item.GunItem(new Item.Properties().durability(900),
                    RIFLE_AMMO, 30, 3, 1, 45, 7F, 1.5F, 1.5F));

    public static final RegistryObject<Item> SHOTGUN = ITEMS.register("shotgun", () ->
            new com.yourname.deadhorizon.item.GunItem(new Item.Properties().durability(250),
                    SHOTGUN_SHELL, 6, 20, 8, 50, 3F, 7.0F, 7.0F));

    public static final RegistryObject<Item> CROWBAR = ITEMS.register("crowbar", () ->
            new com.yourname.deadhorizon.item.MeleeItem(new Item.Properties().durability(600),
                    3, -2.4F, 0.5, 0.3F));

    public static final RegistryObject<Item> FIRE_AXE = ITEMS.register("fire_axe", () ->
            new com.yourname.deadhorizon.item.MeleeItem(new Item.Properties().durability(500),
                    6, -3.1F, 0.5, 0.4F));

    public static final RegistryObject<Item> MACHETE = ITEMS.register("machete", () ->
            new com.yourname.deadhorizon.item.MeleeItem(new Item.Properties().durability(450),
                    4, -2.0F, 0.0, 0F));

    public static final RegistryObject<Item> BASEBALL_BAT = ITEMS.register("baseball_bat", () ->
            new com.yourname.deadhorizon.item.MeleeItem(new Item.Properties().durability(200),
                    2, -2.6F, 0.75, 1.0F));
}
