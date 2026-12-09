package com.kuronami.newagereactormonitor;

import com.kuronami.newagereactormonitor.display.ReactorFuelDisplaySource;
import com.kuronami.newagereactormonitor.display.ReactorHeatDisplaySource;
import com.simibubi.create.api.behaviour.display.DisplaySource;

import net.minecraft.core.registries.Registries;
import org.antarcticgardens.cna.CNABlockEntityTypes;

/**
 * Create の表示リンク用ソースを登録し、Create: New Age の炉心ロッドの
 * BlockEntityType に結び付ける。結び付けは BLOCK_ENTITY_TYPE の登録完了後まで
 * 待つ（作成順で New Age 側の型がまだ無い時期があるため）。
 */
public final class ModDisplaySources {

    private ModDisplaySources() {
    }

    public static void register() {
        NewageReactorMonitor.REGISTRATE
                .displaySource("reactor_heat", ReactorHeatDisplaySource::new)
                .onRegisterAfter(Registries.BLOCK_ENTITY_TYPE, ModDisplaySources::associateWithReactorRod)
                .register();

        NewageReactorMonitor.REGISTRATE
                .displaySource("reactor_fuel", ReactorFuelDisplaySource::new)
                .onRegisterAfter(Registries.BLOCK_ENTITY_TYPE, ModDisplaySources::associateWithReactorRod)
                .register();
    }

    private static void associateWithReactorRod(DisplaySource source) {
        DisplaySource.BY_BLOCK_ENTITY.add(CNABlockEntityTypes.REACTOR_ROD.get(), source);
    }
}
