package com.shalomcraft;

import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.fluids.capability.templates.FluidTank;

/** Holds whatever liquid a placed Kiddush Cup is filled with, and keeps the FILLED render state in sync. */
public class KiddushCupBlockEntity extends BlockEntity {
    public static final int CAPACITY = KiddushCupItem.CAPACITY;

    private final FluidTank tank = new FluidTank(CAPACITY) {
        @Override
        protected void onContentsChanged() {
            setChanged();
            syncFilledState();
        }
    };

    public KiddushCupBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntities.KIDDUSH_CUP.get(), pos, state);
    }

    public FluidStack getFluid() {
        return tank.getFluid();
    }

    public void setFluid(FluidStack stack) {
        tank.setFluid(stack.isEmpty() ? FluidStack.EMPTY : stack.copy());
        setChanged();
        syncFilledState();
    }

    public FluidTank getTank() {
        return tank;
    }

    private void syncFilledState() {
        if (level == null || level.isClientSide) return;
        BlockState state = getBlockState();
        boolean filled = !tank.isEmpty();
        if (state.hasProperty(KiddushCupBlock.FILLED) && state.getValue(KiddushCupBlock.FILLED) != filled) {
            level.setBlock(worldPosition, state.setValue(KiddushCupBlock.FILLED, filled), 3);
        } else {
            level.sendBlockUpdated(worldPosition, state, state, 3);
        }
    }

    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        tank.writeToNBT(registries, tag);
    }

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        tank.readFromNBT(registries, tag);
    }
}
