package net.bloof.mushexpanded.block.custom;

import com.mojang.serialization.MapCodec;
import net.bloof.mushexpanded.block.entity.DynamicMyceliumBlockEntity;
import net.bloof.mushexpanded.block.entity.IncubatorBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.DirectionalBlock;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import org.jetbrains.annotations.Nullable;

public class DynamicMyceliumBlock extends BaseEntityBlock {
    public static final MapCodec<DynamicMyceliumBlock> CODEC = simpleCodec(DynamicMyceliumBlock::new);
    public static final IntegerProperty WETNESS;
    public static final DirectionProperty FACING;
    public static final IntegerProperty MYCELIAL_GROWTH;
    public static final int maxMoisture = 1;
    public DynamicMyceliumBlock(Properties properties) {
        super(properties);
        this.registerDefaultState((stateDefinition.any()).setValue(WETNESS, 0));
        this.registerDefaultState((stateDefinition.any()).setValue(MYCELIAL_GROWTH, 0));
    }

    @Override
    protected MapCodec<? extends BaseEntityBlock> codec() {
        return CODEC;
    }

    @Override
    protected RenderShape getRenderShape(BlockState state) {
        return RenderShape.MODEL;
    }

    public int getMoisture(BlockState state) {
        return state.getValue(WETNESS);
    }
    public IntegerProperty getMoistureProperty() {
        return WETNESS;
    }
    public int getGrowth(BlockState state) {
        return state.getValue(MYCELIAL_GROWTH);
    }
    public IntegerProperty getGrowthProperty() {
        return MYCELIAL_GROWTH;
    }
    public Direction getFacing(BlockState state) {
        return state.getValue(FACING);
    }
    public DirectionProperty getFacingProperty() {
        return FACING;
    }

    @Override
    protected void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {

        if (getGrowth(state) > 3) {
            int rand;
            if (level.isRainingAt(pos.above())) {
                if (getMoisture(state) < maxMoisture) {
                    level.setBlock(pos, defaultBlockState().setValue(WETNESS, getMoisture(state)+1)
                            .setValue(FACING, getFacing(state))
                            .setValue(MYCELIAL_GROWTH, getGrowth(state)), 2);
                }
            } else {
                rand = random.nextInt(8);
                if (getMoisture(state) > 0 & rand == 1) {
                    level.setBlock(pos, defaultBlockState().setValue(WETNESS, getMoisture(state)-1)
                            .setValue(FACING, getFacing(state))
                            .setValue(MYCELIAL_GROWTH, getGrowth(state)), 2);
                }
            }
            rand = random.nextInt(10 - getMoisture(state)*5);
            if (getMoisture(state) == 0) {
                rand = 0;
            }
            if (level.getBlockEntity(pos) instanceof IncubatorBlockEntity incubatorBlockEntity) {


            }
            if (level.isEmptyBlock(pos.above()) & rand == 1) {
                if (level.getBlockEntity(pos) instanceof DynamicMyceliumBlockEntity dynamicMyceliumBlockEntity) {
                    if (dynamicMyceliumBlockEntity.growthBlock != null) {
                        level.setBlockAndUpdate(pos.above(), dynamicMyceliumBlockEntity.growthBlock.defaultBlockState());
                    }
                }

            }
        } else {
            if (random.nextInt(20) == 1) {
                level.setBlock(pos, defaultBlockState().setValue(MYCELIAL_GROWTH, getGrowth(state) + 1)
                        .setValue(FACING, getFacing(state)), 2);
            }
        }

    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        return this.defaultBlockState().setValue(FACING, context.getNearestLookingDirection().getOpposite());
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(WETNESS);
        builder.add(FACING);
        builder.add(MYCELIAL_GROWTH);
    }


    static {
        WETNESS = IntegerProperty.create("wetness", 0, maxMoisture);
        MYCELIAL_GROWTH = IntegerProperty.create("mycelial_growth", 0, 4);
        FACING = DirectionalBlock.FACING;
    }

    @Override
    public @Nullable BlockEntity newBlockEntity(BlockPos blockPos, BlockState blockState) {
        return new DynamicMyceliumBlockEntity(blockPos, blockState);
    }
}
