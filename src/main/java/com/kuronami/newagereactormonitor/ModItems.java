package com.kuronami.newagereactormonitor;

import com.kuronami.newagereactormonitor.item.GeigerCounterItem;

import net.minecraft.world.item.Item;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class ModItems {

    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(NewageReactorMonitor.MODID);

    public static final DeferredItem<GeigerCounterItem> GEIGER_COUNTER = ITEMS.register("geiger_counter",
            () -> new GeigerCounterItem(new Item.Properties()
                    .stacksTo(1)));

    private ModItems() {
    }
}
