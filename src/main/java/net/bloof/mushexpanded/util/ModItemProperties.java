package net.bloof.mushexpanded.util;

import net.bloof.mushexpanded.MushExpanded;
import net.bloof.mushexpanded.component.ModDataComponents;
import net.bloof.mushexpanded.item.ModItems;
import net.minecraft.client.color.item.ItemColors;
import net.minecraft.client.renderer.item.ItemProperties;
import net.minecraft.resources.ResourceLocation;

public class ModItemProperties {
    public static void addCustomItemProperties() {
        ItemProperties.register(ModItems.AGARPLATE.get(), ResourceLocation.fromNamespaceAndPath(MushExpanded.MOD_ID, "used"),
                (itemStack, clientLevel, livingEntity, i) ->
                        itemStack.get(ModDataComponents.FROM_MUSHROOM) != null ? 1f : 0f);
        ItemProperties.register(ModItems.WAX_PAPER.get(), ResourceLocation.fromNamespaceAndPath(MushExpanded.MOD_ID, "wax_paper_used"),
                (itemStack, clientLevel, livingEntity, i) ->
                        itemStack.get(ModDataComponents.FROM_MUSHROOM) != null ? 1f : 0f);
        ItemProperties.register(ModItems.AGARPLATE.get(), ResourceLocation.fromNamespaceAndPath(MushExpanded.MOD_ID, "growth"),
                (itemStack, clientLevel, livingEntity, i) ->
                        itemStack.get(ModDataComponents.MYCELIUM_GROWTH) != null ? (float) (itemStack.get(ModDataComponents.MYCELIUM_GROWTH) / 100.0) : 0f);

    }
}
