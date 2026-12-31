package com.yourname.deadhorizon.data;

import com.yourname.deadhorizon.DeadHorizon;
import com.yourname.deadhorizon.registry.ModItems;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.*;
import net.minecraft.world.item.Items;
import net.minecraftforge.client.model.generators.ItemModelProvider;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.common.data.LanguageProvider;
import net.minecraftforge.data.event.GatherDataEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.function.Consumer;

@Mod.EventBusSubscriber(modid = DeadHorizon.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD)
public final class DataGenerators {
    @SubscribeEvent
    public static void gather(GatherDataEvent event) {
        DataGenerator gen = event.getGenerator();
        PackOutput out = gen.getPackOutput();
        ExistingFileHelper files = event.getExistingFileHelper();

        gen.addProvider(event.includeClient(), new Lang(out));
        gen.addProvider(event.includeClient(), new Models(out, files));
        gen.addProvider(event.includeServer(), new Recipes(out));
    }

    private static class Lang extends LanguageProvider {
        Lang(PackOutput out) {
            super(out, DeadHorizon.MOD_ID, "en_us");
        }

        @Override
        protected void addTranslations() {
            add("itemGroup.deadhorizon", "Dead Horizon");
            add(ModItems.SCRAP_METAL.get(), "Scrap Metal");
            add(ModItems.BANDAGE.get(), "Bandage");
            add(ModItems.ANTIBIOTICS.get(), "Antibiotics");
            add(ModItems.PISTOL_AMMO.get(), "Pistol Rounds");
            add(ModItems.RIFLE_AMMO.get(), "Rifle Rounds");
            add(ModItems.SHOTGUN_SHELL.get(), "Shotgun Shell");
            add(ModItems.PISTOL.get(), "Pistol");
            add(ModItems.RIFLE.get(), "Assault Rifle");
            add(ModItems.SHOTGUN.get(), "Shotgun");
            add(ModItems.CROWBAR.get(), "Crowbar");
            add(ModItems.FIRE_AXE.get(), "Fire Axe");
            add(ModItems.MACHETE.get(), "Machete");
            add(ModItems.BASEBALL_BAT.get(), "Baseball Bat");
            add("message.deadhorizon.jammed", "Jammed! Press R");
            add("message.deadhorizon.empty", "Empty!");
            add("message.deadhorizon.reloading", "Reloading...");
            add("key.deadhorizon.reload", "Reload");
            add("key.categories.deadhorizon", "Dead Horizon");
            add("entity.deadhorizon.bullet", "Bullet");
            add(ModItems.REVOLVER.get(), "Revolver");
            add(ModItems.SMG.get(), "SMG");
            add(ModItems.AK47.get(), "AK-47");
            add(ModItems.LMG.get(), "Light Machine Gun");
            add(ModItems.AUTO_SHOTGUN.get(), "Auto Shotgun");
            add(ModItems.SNIPER.get(), "Sniper Rifle");
            add("effect.deadhorizon.bleeding", "Bleeding");
            add("effect.deadhorizon.infection", "Infection");
            add("message.deadhorizon.thirst", "Thirst: %s/100. Drink a water bottle.");
        }
    }

    private static class Models extends ItemModelProvider {
        Models(PackOutput out, ExistingFileHelper files) {
            super(out, DeadHorizon.MOD_ID, files);
        }

        @Override
        protected void registerModels() {
            for (String name : new String[]{"pistol_ammo", "rifle_ammo", "shotgun_shell"}) {
                withExistingParent(name, mcLoc("item/generated")).texture("layer0", modLoc("item/" + name));
            }
            for (String name : new String[]{"scrap_metal", "bandage", "antibiotics"}) {
                withExistingParent(name, mcLoc("item/generated"))
                        .texture("layer0", modLoc("item/" + name));
            }
        }
    }

    private static class Recipes extends RecipeProvider {
        Recipes(PackOutput out) {
            super(out);
        }

        @Override
        protected void buildRecipes(Consumer<FinishedRecipe> out) {
            ShapelessRecipeBuilder.shapeless(RecipeCategory.COMBAT, ModItems.REVOLVER.get())
                    .requires(ModItems.SCRAP_METAL.get(), 3).requires(Items.IRON_INGOT)
                    .requires(Items.GOLD_INGOT)
                    .unlockedBy("has_scrap", has(ModItems.SCRAP_METAL.get()))
                    .save(out);
            ShapelessRecipeBuilder.shapeless(RecipeCategory.COMBAT, ModItems.SMG.get())
                    .requires(ModItems.SCRAP_METAL.get(), 3).requires(Items.IRON_INGOT)
                    .requires(Items.REDSTONE)
                    .unlockedBy("has_scrap", has(ModItems.SCRAP_METAL.get()))
                    .save(out);
            ShapelessRecipeBuilder.shapeless(RecipeCategory.COMBAT, ModItems.AK47.get())
                    .requires(ModItems.SCRAP_METAL.get(), 4).requires(Items.IRON_INGOT)
                    .requires(Items.OAK_PLANKS)
                    .unlockedBy("has_scrap", has(ModItems.SCRAP_METAL.get()))
                    .save(out);
            ShapelessRecipeBuilder.shapeless(RecipeCategory.COMBAT, ModItems.LMG.get())
                    .requires(ModItems.SCRAP_METAL.get(), 6).requires(Items.IRON_INGOT)
                    .requires(Items.IRON_BLOCK)
                    .unlockedBy("has_scrap", has(ModItems.SCRAP_METAL.get()))
                    .save(out);
            ShapelessRecipeBuilder.shapeless(RecipeCategory.COMBAT, ModItems.AUTO_SHOTGUN.get())
                    .requires(ModItems.SCRAP_METAL.get(), 5).requires(Items.IRON_INGOT)
                    .requires(Items.PISTON)
                    .unlockedBy("has_scrap", has(ModItems.SCRAP_METAL.get()))
                    .save(out);
            ShapelessRecipeBuilder.shapeless(RecipeCategory.COMBAT, ModItems.SNIPER.get())
                    .requires(ModItems.SCRAP_METAL.get(), 5).requires(Items.IRON_INGOT)
                    .requires(Items.SPYGLASS)
                    .unlockedBy("has_scrap", has(ModItems.SCRAP_METAL.get()))
                    .save(out);
            ShapelessRecipeBuilder.shapeless(RecipeCategory.COMBAT, ModItems.PISTOL_AMMO.get(), 8).requires(Items.IRON_NUGGET).requires(Items.GUNPOWDER)
                    .unlockedBy("has_scrap", has(ModItems.SCRAP_METAL.get()))
                    .save(out);
            ShapelessRecipeBuilder.shapeless(RecipeCategory.COMBAT, ModItems.RIFLE_AMMO.get(), 8).requires(Items.IRON_NUGGET).requires(Items.IRON_NUGGET).requires(Items.GUNPOWDER)
                    .unlockedBy("has_scrap", has(ModItems.SCRAP_METAL.get()))
                    .save(out);
            ShapelessRecipeBuilder.shapeless(RecipeCategory.COMBAT, ModItems.SHOTGUN_SHELL.get(), 4).requires(Items.PAPER).requires(Items.GUNPOWDER).requires(Items.IRON_NUGGET)
                    .unlockedBy("has_scrap", has(ModItems.SCRAP_METAL.get()))
                    .save(out);
            ShapelessRecipeBuilder.shapeless(RecipeCategory.COMBAT, ModItems.PISTOL.get(), 1).requires(ModItems.SCRAP_METAL.get()).requires(ModItems.SCRAP_METAL.get()).requires(Items.IRON_INGOT)
                    .unlockedBy("has_scrap", has(ModItems.SCRAP_METAL.get()))
                    .save(out);
            ShapelessRecipeBuilder.shapeless(RecipeCategory.COMBAT, ModItems.RIFLE.get(), 1).requires(ModItems.SCRAP_METAL.get()).requires(ModItems.SCRAP_METAL.get()).requires(ModItems.SCRAP_METAL.get()).requires(ModItems.SCRAP_METAL.get()).requires(Items.IRON_INGOT).requires(Items.IRON_INGOT)
                    .unlockedBy("has_scrap", has(ModItems.SCRAP_METAL.get()))
                    .save(out);
            ShapelessRecipeBuilder.shapeless(RecipeCategory.COMBAT, ModItems.SHOTGUN.get(), 1).requires(ModItems.SCRAP_METAL.get()).requires(ModItems.SCRAP_METAL.get()).requires(Items.IRON_INGOT).requires(Items.OAK_PLANKS)
                    .unlockedBy("has_scrap", has(ModItems.SCRAP_METAL.get()))
                    .save(out);
            ShapelessRecipeBuilder.shapeless(RecipeCategory.COMBAT, ModItems.CROWBAR.get(), 1).requires(Items.IRON_INGOT).requires(Items.IRON_INGOT)
                    .unlockedBy("has_scrap", has(ModItems.SCRAP_METAL.get()))
                    .save(out);
            ShapelessRecipeBuilder.shapeless(RecipeCategory.COMBAT, ModItems.FIRE_AXE.get(), 1).requires(Items.IRON_AXE).requires(Items.RED_DYE)
                    .unlockedBy("has_scrap", has(ModItems.SCRAP_METAL.get()))
                    .save(out);
            ShapelessRecipeBuilder.shapeless(RecipeCategory.COMBAT, ModItems.MACHETE.get(), 1).requires(ModItems.SCRAP_METAL.get()).requires(Items.IRON_INGOT).requires(Items.STICK)
                    .unlockedBy("has_scrap", has(ModItems.SCRAP_METAL.get()))
                    .save(out);
            ShapelessRecipeBuilder.shapeless(RecipeCategory.COMBAT, ModItems.BASEBALL_BAT.get(), 1).requires(Items.OAK_LOG).requires(Items.STICK)
                    .unlockedBy("has_scrap", has(ModItems.SCRAP_METAL.get()))
                    .save(out);
            ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ModItems.SCRAP_METAL.get())
                    .requires(Items.IRON_NUGGET, 3)
                    .unlockedBy("has_iron_nugget", has(Items.IRON_NUGGET))
                    .save(out);
            ShapelessRecipeBuilder.shapeless(RecipeCategory.COMBAT, ModItems.BANDAGE.get(), 2)
                    .requires(Items.STRING, 2).requires(Items.PAPER)
                    .unlockedBy("has_string", has(Items.STRING))
                    .save(out);
            ShapelessRecipeBuilder.shapeless(RecipeCategory.COMBAT, ModItems.ANTIBIOTICS.get())
                    .requires(Items.BROWN_MUSHROOM).requires(Items.SUGAR).requires(Items.GLASS_BOTTLE)
                    .unlockedBy("has_mushroom", has(Items.BROWN_MUSHROOM))
                    .save(out);
        }
    }
}
