package com.shalomcraft;

import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import net.neoforged.neoforge.fluids.FluidActionResult;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.fluids.FluidType;
import net.neoforged.neoforge.fluids.FluidUtil;
import net.neoforged.neoforge.fluids.SimpleFluidContent;

/**
 * A small fillable cup, blessed over or not. It doesn't care what's in it: right-click any fluid
 * source block (water, a Create tank, a future wine the mod adds, anything else that exposes a
 * Fluid) to fill it, then right-click again to drink. One cup's worth at a time, no pouring back
 * out on purpose — a Kiddush cup is for drinking from, not decanting.
 */
public class KiddushCupItem extends Item {
    /** A quarter of a vanilla bucket: cup-sized, not a vessel you'd haul water in. */
    public static final int CAPACITY = FluidType.BUCKET_VOLUME / 4;

    public KiddushCupItem(Properties properties) {
        super(properties);
    }

    private static FluidStack contents(ItemStack stack) {
        return stack.getOrDefault(ModDataComponents.CUP_CONTENTS.get(), SimpleFluidContent.EMPTY).copy();
    }

    @Override
    public Component getName(ItemStack stack) {
        FluidStack fluid = contents(stack);
        if (fluid.isEmpty()) {
            return super.getName(stack);
        }
        return Component.translatable("item.shalomcraft.kiddush_cup.filled", fluid.getHoverName());
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);

        if (contents(stack).isEmpty()) {
            BlockHitResult hit = getPlayerPOVHitResult(level, player, ClipContext.Fluid.SOURCE_ONLY);
            FluidActionResult result = FluidUtil.tryPickUpFluid(stack, player, level, hit.getBlockPos(), hit.getDirection());
            if (result.isSuccess()) {
                if (!level.isClientSide) {
                    level.playSound(null, player.blockPosition(), SoundEvents.BOTTLE_FILL,
                            SoundSource.PLAYERS, 1.0F, 1.0F);
                }
                return InteractionResultHolder.sidedSuccess(result.getResult(), level.isClientSide());
            }
            return InteractionResultHolder.pass(stack);
        }

        // Full: drink it where you stand. A Kiddush cup gets refilled, not poured out.
        if (!level.isClientSide) {
            stack.remove(ModDataComponents.CUP_CONTENTS.get());
            level.playSound(null, player.blockPosition(), SoundEvents.GENERIC_DRINK,
                    SoundSource.PLAYERS, 1.0F, 1.0F);
        }
        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide());
    }
}
