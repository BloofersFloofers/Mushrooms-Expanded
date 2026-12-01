package net.bloof.mushexpanded.item.custom;

import net.bloof.mushexpanded.block.ModBlocks;
import net.bloof.mushexpanded.block.custom.DynamicMyceliumBlock;
import net.bloof.mushexpanded.block.custom.MushroomCrop;
import net.bloof.mushexpanded.block.entity.DynamicMyceliumBlockEntity;
import net.bloof.mushexpanded.component.ModDataComponents;
import net.bloof.mushexpanded.item.ModItems;
import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.tooltip.TooltipComponent;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.HayBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.client.event.RegisterColorHandlersEvent;
import net.neoforged.neoforge.client.model.ItemLayerModel;

import java.awt.*;
import java.awt.image.ColorModel;
import java.util.List;
import java.util.Optional;


public class AgarPlateItem extends Item {

    public AgarPlateItem(Properties properties) {
        super(properties);
    }


//    @Override
//    public InteractionResult useOn(UseOnContext context) {
//        Level level = context.getLevel();
//        Block clickedBlock = level.getBlockState(context.getClickedPos()).getBlock();
//        BlockState clickedBlockState = level.getBlockState(context.getClickedPos());
//
//        if (clickedBlock instanceof MushroomCrop) {
//            if (!level.isClientSide()) {
//                if (((MushroomCrop) clickedBlock).getAge(clickedBlockState) == 3)  {
//                    context.getItemInHand().set(ModDataComponents.FROM_MUSHROOM, clickedBlock);
//                    context.getItemInHand().set(ModDataComponents.MYCELIUM_GROWTH, 0);
//                    return InteractionResult.SUCCESS;
//                }
//
//            }
//        }
//
//        return InteractionResult.FAIL;
//    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        Level level = context.getLevel();
        Block clickedBlock = level.getBlockState(context.getClickedPos()).getBlock();
        BlockState clickedBlockState = level.getBlockState(context.getClickedPos());
        ItemStack itemInHand = context.getItemInHand();

        if (clickedBlock == Blocks.HAY_BLOCK) {
            if (itemInHand.getItem() instanceof AgarPlateItem) {
                if (itemInHand.get(ModDataComponents.FROM_MUSHROOM) != null) {


                    Block growthBlock = itemInHand.get(ModDataComponents.FROM_MUSHROOM);


                    level.setBlock(context.getClickedPos(), ModBlocks.MYCELIAL_HAY.get().defaultBlockState(), 3);
                    BlockState block = level.getBlockState(context.getClickedPos());
                    if (level.getBlockEntity(context.getClickedPos()) instanceof DynamicMyceliumBlockEntity dynamicMyceliumBlockEntity) {
                        dynamicMyceliumBlockEntity.growthBlock = growthBlock;
                        Direction.Axis axis = clickedBlockState.getValue(HayBlock.AXIS);
                        block.setValue(DynamicMyceliumBlock.FACING, Direction.fromAxisAndDirection(axis, Direction.AxisDirection.POSITIVE));
                        if (itemInHand.get(ModDataComponents.USES_LEFT) < 2) {
                            context.getPlayer().setItemInHand(context.getHand(), ModItems.EMPTY_PETRI_DISH.toStack());
                        } else {
                            itemInHand.set(ModDataComponents.USES_LEFT, itemInHand.get(ModDataComponents.USES_LEFT) - 1);
                        }

                    }
                }

            }
            return InteractionResult.SUCCESS;
        }
        return InteractionResult.FAIL;
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltipComponents, TooltipFlag tooltipFlag) {
        if (stack.get(ModDataComponents.FROM_MUSHROOM) != null && stack.get(ModDataComponents.MYCELIUM_GROWTH) != null) {
            tooltipComponents.add(Component.literal("Contains spores of ")
                            .append(stack.get(ModDataComponents.FROM_MUSHROOM).getName().withStyle(ChatFormatting.GRAY))
                    );
            if (stack.get(ModDataComponents.MYCELIUM_GROWTH) < 100) {
                tooltipComponents.add(
                        Component.literal("[")
                                .append("□".repeat(stack.get(ModDataComponents.MYCELIUM_GROWTH)/10))
                                .append("_".repeat(10-(stack.get(ModDataComponents.MYCELIUM_GROWTH)/10)))
                                .append("]").withStyle(ChatFormatting.GRAY)
                );
            } else {
                tooltipComponents.add(Component.translatable("tooltip.bloofsmushroomsexpanded.fullygrown").withStyle(ChatFormatting.DARK_GREEN));
                tooltipComponents.add(Component.literal(stack.get(ModDataComponents.USES_LEFT).toString()));
            }

        } else {
            tooltipComponents.add(Component.translatable("tooltip.bloofsmushroomsexpanded.emptyagarplate"));
        }



    }
}
