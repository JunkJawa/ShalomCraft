package com.shalomcraft;

import io.wispforest.accessories.api.client.AccessoriesRendererRegistry;

/**
 * Touches Accessories classes directly, so this class is only ever loaded from ModClient after checking
 * Accessories is actually present. Registering the kippah and tallit this way makes Accessories render
 * them exactly like armor equipped in that slot (our real armor texture and the tzitzit-swing model),
 * instead of Accessories' default floating-item look.
 */
final class AccessoriesIntegration {
    private AccessoriesIntegration() {}

    static void registerArmorRendering() {
        AccessoriesRendererRegistry.registerArmorRendering(ModItems.KIPPAH.get());
        AccessoriesRendererRegistry.registerArmorRendering(ModItems.TALLIT.get());
    }
}
