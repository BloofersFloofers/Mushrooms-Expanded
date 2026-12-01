package net.bloof.mushexpanded.item.crafting;

import net.bloof.mushexpanded.MushExpanded;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.SimpleCraftingRecipeSerializer;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModRecipeSerializer {
    public static final DeferredRegister<RecipeSerializer<?>> SERIALIZERS =
            DeferredRegister.create(BuiltInRegistries.RECIPE_SERIALIZER, MushExpanded.MOD_ID);

    public static final DeferredHolder<RecipeSerializer<?>, SimpleCraftingRecipeSerializer<SporePrintRecipe>> SPORE_PRINT =
            SERIALIZERS.register("spore_print", () -> new SimpleCraftingRecipeSerializer<>(SporePrintRecipe::new));
    public static final DeferredHolder<RecipeSerializer<?>, SimpleCraftingRecipeSerializer<AgarPlateTransferRecipe>> AGAR_PLATE_TRANSFER =
            SERIALIZERS.register("agar_plate_transfer", () -> new SimpleCraftingRecipeSerializer<>(AgarPlateTransferRecipe::new));

    public static void register(IEventBus eventBus) {
        SERIALIZERS.register(eventBus);
    }
}
