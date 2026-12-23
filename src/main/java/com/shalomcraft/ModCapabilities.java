package com.shalomcraft;

import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;
import net.neoforged.neoforge.fluids.capability.templates.FluidHandlerItemStackSimple;

/** Registers the fluid-handler capability for items that can hold a liquid. */
@EventBusSubscriber(modid = ShalomCraft.MODID, bus = EventBusSubscriber.Bus.MOD)
public class ModCapabilities {
    @SubscribeEvent
    public static void register(RegisterCapabilitiesEvent event) {
        event.registerItem(Capabilities.FluidHandler.ITEM,
                (stack, ctx) -> new FluidHandlerItemStackSimple(ModDataComponents.CUP_CONTENTS, stack, KiddushCupItem.CAPACITY),
                ModItems.KIDDUSH_CUP.get(), ModItems.SILVER_KIDDUSH_CUP.get());

        event.registerBlockEntity(Capabilities.FluidHandler.BLOCK, ModBlockEntities.KIDDUSH_CUP.get(),
                (blockEntity, side) -> blockEntity.getTank());
    }
}
