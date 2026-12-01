package net.bloof.mushexpanded.item.crafting;

import com.google.common.collect.Lists;
import net.bloof.mushexpanded.component.ModDataComponents;
import net.bloof.mushexpanded.item.ModItems;
import net.bloof.mushexpanded.item.custom.MushroomItem;
import net.bloof.mushexpanded.item.custom.WaxPaperItem;
import net.bloof.mushexpanded.util.ModTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.*;
import net.minecraft.world.level.Level;

import java.util.List;

public class SporePrintRecipe extends CustomRecipe {

    public SporePrintRecipe(CraftingBookCategory category) {
        super(category);
    }

    @Override
    public boolean matches(CraftingInput input, Level level) {
        ItemStack waxPaper = ItemStack.EMPTY;
        ItemStack mushroom = ItemStack.EMPTY;

        for (int i = 0; i < input.size(); i++) {
            ItemStack currentItem = input.getItem(i);
            if (!currentItem.isEmpty()) {
                if (currentItem.is(ModTags.Items.MUSHROOM_ITEMS)) {
                    if (!mushroom.isEmpty()) {
                        return false;
                    }
                    mushroom = currentItem;
                } else {
                    if (!(currentItem.getItem() instanceof WaxPaperItem)) {
                        return false;
                    }
                    waxPaper = currentItem;
                }
            }
        }

        return !mushroom.isEmpty() && !waxPaper.isEmpty();
    }

    @Override
    public ItemStack assemble(CraftingInput input, HolderLookup.Provider provider) {
        ItemStack waxPaper = ItemStack.EMPTY;
        ItemStack mushroom = ItemStack.EMPTY;

        for (int i = 0; i < input.size(); i++) {
            ItemStack currentItem = input.getItem(i);
            if (!currentItem.isEmpty()) {
                if (currentItem.is(ModTags.Items.MUSHROOM_ITEMS)) {
                    if (!mushroom.isEmpty()) {
                        return ItemStack.EMPTY;
                    }
                    mushroom = currentItem;
                } else {
                    if (!(currentItem.getItem() instanceof WaxPaperItem)) {
                        return ItemStack.EMPTY;
                    }
                    waxPaper = currentItem;
                }
            }
        }

        if (mushroom.getItem() instanceof MushroomItem) {
            ItemStack copy = waxPaper.copyWithCount(1);
            copy.set(ModDataComponents.FROM_MUSHROOM, ((MushroomItem) mushroom.getItem()).getMushroom());
            return !mushroom.isEmpty() && !waxPaper.isEmpty() ? copy : ItemStack.EMPTY;
        } else {
            return ItemStack.EMPTY;
        }
    }

    @Override
    public boolean canCraftInDimensions(int width, int height) {
        return width * height >= 2;
    }

    @Override
    public RecipeSerializer<?> getSerializer() {
        return ModRecipeSerializer.SPORE_PRINT.get();
    }

}
