package com.kuronami.newagereactormonitor;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTab;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;

/**
 * Puts the geiger counter into Create: New Age's own creative tab instead of
 * giving this small addon a tab of its own. The tab id is
 * {@code create_new_age:tab} ({@code CreateNewAge.CREATIVE_TAB_KEY} in New Age 1.2.0).
 */
public final class ModCreativeTabs {

    private static final ResourceKey<CreativeModeTab> NEW_AGE_TAB = ResourceKey.create(
            Registries.CREATIVE_MODE_TAB, ResourceLocation.fromNamespaceAndPath("create_new_age", "tab"));

    static void onBuildContents(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == NEW_AGE_TAB) {
            event.accept(ModItems.GEIGER_COUNTER.get());
        }
    }

    private ModCreativeTabs() {
    }
}
