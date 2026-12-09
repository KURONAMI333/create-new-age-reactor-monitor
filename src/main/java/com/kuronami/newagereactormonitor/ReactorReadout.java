package com.kuronami.newagereactormonitor;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;

import org.antarcticgardens.cna.config.CNAConfig;
import org.antarcticgardens.cna.content.nuclear.reactor.rod.ReactorRodBlockEntity;
import org.antarcticgardens.cna.util.StringFormatUtil;

/**
 * 炉心の温度・燃料の読み方を1か所にまとめる。温度の色分けは Create: New Age の
 * {@code HeatBlockEntity.addToolTips} と同じ段（0.65 / 0.75 / 0.90 / 1.00）に揃える。
 */
public final class ReactorReadout {

    /** 燃料1個ぶんの炉心燃料値（create_new_age:nuclear/energy_28800）。 */
    public static final int FUEL_PER_ITEM = 28800;

    /**
     * 炉心ロッド1本あたりの燃料容量。New Age の
     * {@code ReactorFuelAcceptorBlockEntity.tick} が、受け入れた燃料を結び付いた
     * ロッドへ均等に配るときにロッド1本を 345600（= 28800 × 12）で頭打ちにする。
     * New Age 側のハードコード値に合わせている。
     */
    public static final int FUEL_PER_ROD = 345600;

    private ReactorReadout() {
    }

    public static float overheatingMultiplier() {
        return CNAConfig.getServer().overheatingMultiplier.get().floatValue();
    }

    /** 炉心が溶ける温度。New Age の表示と同じく maxHeat() × overheatingMultiplier。 */
    public static float meltdownHeat(ReactorRodBlockEntity rod) {
        return rod.maxHeat() * overheatingMultiplier();
    }

    public static float heatRatio(ReactorRodBlockEntity rod) {
        float meltdown = meltdownHeat(rod);
        if (meltdown <= 0) {
            return rod.getHeat() > 0 ? 1f : 0f;
        }
        return rod.getHeat() / meltdown;
    }

    public static int heatPercent(ReactorRodBlockEntity rod) {
        return clampPercent(heatRatio(rod));
    }

    public static float fuelRatio(ReactorRodBlockEntity rod) {
        return rod.fuel / (float) FUEL_PER_ROD;
    }

    public static int fuelPercent(ReactorRodBlockEntity rod) {
        return clampPercent(fuelRatio(rod));
    }

    private static int clampPercent(float ratio) {
        return Math.max(0, Math.min(100, (int) (ratio * 100)));
    }

    /**
     * New Age の温度色と同じ段。0.65 未満は水色、0.65 以上で黄、0.75 以上で金、
     * 0.90 以上で赤、溶融温度以上で暗赤。温度上限が無効（負）なら水色。
     */
    public static ChatFormatting heatColor(ReactorRodBlockEntity rod) {
        float meltdown = meltdownHeat(rod);
        if (meltdown < 0) {
            return ChatFormatting.AQUA;
        }
        float heat = rod.getHeat();
        if (heat >= meltdown) {
            return ChatFormatting.DARK_RED;
        }
        if (heat >= meltdown * 0.9) {
            return ChatFormatting.RED;
        }
        if (heat >= meltdown * 0.75) {
            return ChatFormatting.GOLD;
        }
        if (heat >= meltdown * 0.65) {
            return ChatFormatting.YELLOW;
        }
        return ChatFormatting.AQUA;
    }

    /**
     * 例: {@code 12.3k ˚T (47%)}。値の書式は New Age の温度表示に合わせる。
     * 溶融温度が無効（overheatingMultiplier が 0 以下）の時は、New Age のツールチップと
     * 同じく割合の代わりに {@code ∞} を出す。
     */
    public static MutableComponent heatLine(ReactorRodBlockEntity rod) {
        String ratio = meltdownHeat(rod) <= 0 ? "∞" : heatPercent(rod) + "%";
        return temperature(rod.getHeat())
                .append(Component.literal(" (" + ratio + ")"))
                .withStyle(heatColor(rod));
    }

    public static MutableComponent temperature(float value) {
        return Component.translatable("create.tooltip.create_new_age.temperature",
                StringFormatUtil.formatFloat(value));
    }
}
