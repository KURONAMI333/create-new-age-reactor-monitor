package com.kuronami.newagereactormonitor.mixin;

import com.kuronami.newagereactormonitor.ReactorReadout;
import com.simibubi.create.content.redstone.thresholdSwitch.ThresholdSwitchObservable;

import net.minecraft.network.chat.MutableComponent;
import org.antarcticgardens.cna.content.nuclear.reactor.rod.ReactorRodBlockEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

/**
 * 炉心ロッドを Create の Threshold Switch から読めるようにする。閾値は熱そのもの、
 * 最大値は New Age の暴走温度（maxHeat × overheatingMultiplier）。
 * Create: New Age は必須依存なので、対象クラスが無ければ Mixin 設定
 * （required・defaultRequire=1）どおり起動時に失敗させる。
 */
@Mixin(value = ReactorRodBlockEntity.class, remap = false)
public abstract class ReactorRodThresholdMixin implements ThresholdSwitchObservable {

    @Shadow
    public float heat;

    @Shadow
    public abstract float maxHeat();

    @Override
    public int getMaxValue() {
        float meltdown = maxHeat() * ReactorReadout.overheatingMultiplier();
        return meltdown <= 0 ? 0 : (int) meltdown;
    }

    @Override
    public int getMinValue() {
        return 0;
    }

    @Override
    public int getCurrentValue() {
        return (int) heat;
    }

    @Override
    public MutableComponent format(int value) {
        return ReactorReadout.temperature(value);
    }
}
