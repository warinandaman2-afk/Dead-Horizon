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

    public static final RegistryObject<Item> PISTOL = ITEMS.register("pistol", () ->
            new com.yourname.deadhorizon.item.GunItem(new Item.Properties().durability(600),
                    PISTOL_AMMO, 15, 4, 1, 26, 6F, 1.2F, 1.6F, false, 0.85F, 1.8F));

    public static final RegistryObject<Item> REVOLVER = ITEMS.register("revolver", () ->
            new com.yourname.deadhorizon.item.GunItem(new Item.Properties().durability(500),
                    PISTOL_AMMO, 6, 9, 1, 40, 12F, 0.8F, 4.5F, false, 0.8F, 1.2F));

    public static final RegistryObject<Item> SMG = ITEMS.register("smg", () ->
            new com.yourname.deadhorizon.item.GunItem(new Item.Properties().durability(1500),
                    PISTOL_AMMO, 32, 2, 1, 36, 4F, 2.5F, 0.8F, true, 0.82F, 2.0F));

    public static final RegistryObject<Item> RIFLE = ITEMS.register("rifle", () ->
            new com.yourname.deadhorizon.item.GunItem(new Item.Properties().durability(1500),
                    RIFLE_AMMO, 30, 3, 1, 42, 7F, 1.2F, 1.2F, true, 0.65F, 1.6F));

    public static final RegistryObject<Item> AK47 = ITEMS.register("ak47", () ->
            new com.yourname.deadhorizon.item.GunItem(new Item.Properties().durability(1200),
                    RIFLE_AMMO, 30, 3, 1, 46, 9F, 2.0F, 2.0F, true, 0.75F, 1.3F));

    public static final RegistryObject<Item> LMG = ITEMS.register("lmg", () ->
            new com.yourname.deadhorizon.item.GunItem(new Item.Properties().durability(2500),
                    RIFLE_AMMO, 100, 2, 1, 100, 6F, 2.8F, 1.0F, true, 0.8F, 1.4F));

    public static final RegistryObject<Item> SHOTGUN = ITEMS.register("shotgun", () ->
            new com.yourname.deadhorizon.item.GunItem(new Item.Properties().durability(400),
                    SHOTGUN_SHELL, 6, 18, 9, 48, 4F, 5.0F, 6.0F, false, 0.85F, 0.9F));

    public static final RegistryObject<Item> AUTO_SHOTGUN = ITEMS.register("auto_shotgun", () ->
            new com.yourname.deadhorizon.item.GunItem(new Item.Properties().durability(700),
                    SHOTGUN_SHELL, 12, 6, 7, 60, 3F, 6.0F, 3.5F, true, 0.85F, 1.0F));

    public static final RegistryObject<Item> SNIPER = ITEMS.register("sniper", () ->
            new com.yourname.deadhorizon.item.GunItem(new Item.Properties().durability(300),
                    RIFLE_AMMO, 5, 26, 1, 60, 30F, 0.1F, 7.0F, false, 0.2F, 0.7F));
}
