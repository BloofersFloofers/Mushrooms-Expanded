package net.bloof.mushexpanded.item.crafting;

import com.mojang.logging.LogUtils;
import net.bloof.mushexpanded.component.ModDataComponents;
import net.bloof.mushexpanded.item.custom.AgarPlateItem;
import net.bloof.mushexpanded.item.custom.MushroomItem;
import net.bloof.mushexpanded.item.custom.WaxPaperItem;
import net.bloof.mushexpanded.util.ModTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.CraftingBookCategory;
import net.minecraft.world.item.crafting.CraftingInput;
import net.minecraft.world.item.crafting.CustomRecipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import org.jetbrains.annotations.Nullable;

public class AgarPlateTransferRecipe extends CustomRecipe {

    public AgarPlateTransferRecipe(CraftingBookCategory category) {
        super(category);
    }

    @Override
    public boolean matches(CraftingInput input, Level level) {
        ItemStack agarPlate = ItemStack.EMPTY;
        ItemStack waxPaper = ItemStack.EMPTY;

        for (int i = 0; i < input.size(); i++) {
            ItemStack currentItem = input.getItem(i);
            if (!currentItem.isEmpty()) {
                if (currentItem.getItem() instanceof AgarPlateItem) {
                    if (!agarPlate.isEmpty() || agarPlate.get(ModDataComponents.FROM_MUSHROOM) != null) {
                        return false;
                    }
                    agarPlate = currentItem;
                } else {
                    if (!(currentItem.getItem() instanceof WaxPaperItem) || (currentItem.get(ModDataComponents.FROM_MUSHROOM) == null)) {
                        return false;
                    }
                    waxPaper = currentItem;
                }
            }
        }

        return !agarPlate.isEmpty() && !waxPaper.isEmpty();
    }

    @Override
    public ItemStack assemble(CraftingInput input, HolderLookup.Provider provider) {
        ItemStack waxPaper = ItemStack.EMPTY;
        ItemStack agarPlate = ItemStack.EMPTY;

        for (int i = 0; i < input.size(); i++) {
            ItemStack currentItem = input.getItem(i);
            if (!currentItem.isEmpty()) {
                if (currentItem.getItem() instanceof AgarPlateItem) {
                    if (!agarPlate.isEmpty() || agarPlate.get(ModDataComponents.FROM_MUSHROOM) != null) {
                        return ItemStack.EMPTY;
                    }
                    agarPlate = currentItem;
                } else {
                    if (!(currentItem.getItem() instanceof WaxPaperItem) || (currentItem.get(ModDataComponents.FROM_MUSHROOM) == null)) {
                        return ItemStack.EMPTY;
                    }
                    waxPaper = currentItem;
                }
            }
        }

        if (agarPlate.getItem() instanceof AgarPlateItem) {
            ItemStack copy = agarPlate.copyWithCount(1);
            copy.set(ModDataComponents.FROM_MUSHROOM, waxPaper.get(ModDataComponents.FROM_MUSHROOM));
            copy.set(ModDataComponents.MYCELIUM_GROWTH, 0);
            copy.set(ModDataComponents.USES_LEFT, 4);
            copy.set(DataComponents.MAX_STACK_SIZE, 1);
            return !agarPlate.isEmpty() && !waxPaper.isEmpty() ? copy : ItemStack.EMPTY;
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