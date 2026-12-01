package net.bloof.mushexpanded.datagen;

import net.bloof.mushexpanded.MushExpanded;
import net.bloof.mushexpanded.item.ModItems;
import net.bloof.mushexpanded.util.ModTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.ItemTagsProvider;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public class ModItemTagProvider extends ItemTagsProvider {
    public ModItemTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, CompletableFuture<TagLookup<Block>> blockTags, @Nullable ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, blockTags, MushExpanded.MOD_ID, existingFileHelper);
    }




    @Override
    protected void addTags(HolderLookup.Provider provider) {
        tag(ModTags.Items.MUSHROOM_ITEMS)
                .add(ModItems.PORTABELLA_MUSHROOM.get());
    }
}
