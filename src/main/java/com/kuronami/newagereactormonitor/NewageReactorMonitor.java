package com.kuronami.newagereactormonitor;

import com.mojang.logging.LogUtils;
import com.simibubi.create.foundation.data.CreateRegistrate;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import org.slf4j.Logger;

/**
 * Create: New Age の原子炉ロッドの温度・燃料を Create のディスプレイリンクに
 * 出し、Threshold Switch から読めるようにし、携帯用のガイガーカウンターを足す。
 */
@Mod(NewageReactorMonitor.MODID)
public final class NewageReactorMonitor {

    public static final String MODID = "newage_reactor_monitor";
    public static final Logger LOGGER = LogUtils.getLogger();

    public static final CreateRegistrate REGISTRATE = CreateRegistrate.create(MODID);

    public NewageReactorMonitor(IEventBus modBus) {
        REGISTRATE.registerEventListeners(modBus);
        ModDisplaySources.register();
        ModItems.ITEMS.register(modBus);
        modBus.addListener(ModCreativeTabs::onBuildContents);
    }
}
