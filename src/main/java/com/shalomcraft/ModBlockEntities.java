package com.shalomcraft;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModBlockEntities {
    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES =
            DeferredRegister.create(BuiltInRegistries.BLOCK_ENTITY_TYPE, ShalomCraft.MODID);

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<KiddushCupBlockEntity>> KIDDUSH_CUP =
            BLOCK_ENTITIES.register("kiddush_cup", () -> BlockEntityType.Builder.of(KiddushCupBlockEntity::new,
                    ModBlocks.KIDDUSH_CUP.get(), ModBlocks.SILVER_KIDDUSH_CUP.get()).build(null));
}
