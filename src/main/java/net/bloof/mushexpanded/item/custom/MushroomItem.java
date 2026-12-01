package net.bloof.mushexpanded.item.custom;

import net.bloof.mushexpanded.block.custom.MushroomCrop;
import net.minecraft.world.item.Item;

import java.util.function.Supplier;

public class MushroomItem extends Item {
    private final Supplier<MushroomCrop> mushroom;
    public MushroomItem(Properties properties, Supplier<MushroomCrop> mushroom) {
        super(properties);
        this.mushroom = mushroom;
    }

    public MushroomCrop getMushroom() {
        return mushroom.get();
    }
}
