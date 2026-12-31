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
