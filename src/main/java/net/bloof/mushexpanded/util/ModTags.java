package net.bloof.mushexpanded.util;

import net.bloof.mushexpanded.MushExpanded;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;

public class ModTags {

    public static class Blocks {

    }

    public static class Items {
        public static TagKey<Item> MUSHROOM_ITEMS = createTag("mushroom_items");

        private static TagKey<Item> createTag(String name) {
            return ItemTags.create(ResourceLocation.fromNamespaceAndPath(MushExpanded.MOD_ID, name));
        }
    }
}
