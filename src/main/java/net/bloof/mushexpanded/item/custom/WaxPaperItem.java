package net.bloof.mushexpanded.item.custom;

import net.bloof.mushexpanded.component.ModDataComponents;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;

import java.util.List;

public class WaxPaperItem extends Item {
    public WaxPaperItem(Properties properties) {
        super(properties);
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltipComponents, TooltipFlag tooltipFlag) {
        if (stack.get(ModDataComponents.FROM_MUSHROOM) != null) {
            tooltipComponents.add((stack.get(ModDataComponents.FROM_MUSHROOM).getName()).withStyle(ChatFormatting.GRAY)
            );
        }
    }
}
