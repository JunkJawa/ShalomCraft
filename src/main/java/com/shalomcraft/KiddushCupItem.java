package com.shalomcraft;

import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.neoforged.neoforge.fluids.FluidActionResult;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.fluids.FluidType;
import net.neoforged.neoforge.fluids.FluidUtil;
import net.neoforged.neoforge.fluids.SimpleFluidContent;
import org.jetbrains.annotations.Nullable;

/**
 * A small cup that doubles as its own placed block. Held, it fills from any fluid source in the
 * world and drinks on a second right click. Placed, the cup block shows whatever it's holding and
 * can be topped up or drained like a tiny cauldron. One cup's worth at a time.
 */
public class KiddushCupItem extends BlockItem {
    /** A quarter of a vanilla bucket: cup-sized, not a vessel you'd haul water in. */
    public static final int CAPACITY = FluidType.BUCKET_VOLUME / 4;

    public KiddushCupItem(Block block, Properties properties) {
        super(block, properties);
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
        return Component.translatable("item.shalomcraft.kiddush_cup.filled", super.getName(stack), fluid.getHoverName());
    }

    private static InteractionResultHolder<ItemStack> drink(Level level, Player player, ItemStack stack) {
        if (!level.isClientSide) {
            stack.remove(ModDataComponents.CUP_CONTENTS.get());
            level.playSound(null, player.blockPosition(), SoundEvents.GENERIC_DRINK, SoundSource.PLAYERS, 1.0F, 1.0F);
        }
        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide());
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);

        if (!contents(stack).isEmpty()) {
            return drink(level, player, stack);
        }

        BlockHitResult hit = getPlayerPOVHitResult(level, player, ClipContext.Fluid.SOURCE_ONLY);
        if (hit.getType() == HitResult.Type.BLOCK) {
            FluidActionResult result = FluidUtil.tryPickUpFluid(stack, player, level, hit.getBlockPos(), hit.getDirection());
            if (result.isSuccess()) {
                if (!level.isClientSide) {
                    level.playSound(null, player.blockPosition(), SoundEvents.BOTTLE_FILL, SoundSource.PLAYERS, 1.0F, 1.0F);
                }
                return InteractionResultHolder.sidedSuccess(result.getResult(), level.isClientSide());
            }
        }
        return InteractionResultHolder.pass(stack);
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        ItemStack stack = context.getItemInHand();
        Player player = context.getPlayer();
        Level level = context.getLevel();
        if (player != null && !contents(stack).isEmpty()) {
            return drink(level, player, stack).getResult();
        }
        return super.useOn(context);
    }

    @Override
    public void setPlacedBy(Level level, BlockPos pos, BlockState state, @Nullable LivingEntity placer, ItemStack stack) {
        super.setPlacedBy(level, pos, state, placer, stack);
        if (!level.isClientSide() && level.getBlockEntity(pos) instanceof KiddushCupBlockEntity cup) {
            cup.setFluid(contents(stack));
        }
    }
}
