package com.kuronami.newagereactormonitor.display;

import com.kuronami.newagereactormonitor.ReactorReadout;
import com.simibubi.create.content.redstone.displayLink.DisplayLinkContext;
import com.simibubi.create.content.redstone.displayLink.source.SingleLineDisplaySource;
import com.simibubi.create.content.redstone.displayLink.target.DisplayTargetStats;

import net.minecraft.network.chat.MutableComponent;
import net.minecraft.world.level.block.entity.BlockEntity;
import org.antarcticgardens.cna.content.nuclear.reactor.rod.ReactorRodBlockEntity;

/**
 * 炉心ロッドの熱を「温度 (割合%)」の1行で出す。色は New Age のゴーグル表示と同じ段。
 * 対象は炉心ロッドだけなので、他のブロックに付いた表示リンクでは空行を返す。
 * 文字列に数字以外（{@code ˚T}・{@code %}・{@code ∞}）を含むため、数字専用の
 * {@code NumericSingleLineDisplaySource} ではなく、英字セットを使う
 * {@code SingleLineDisplaySource} を親にする。
 */
public class ReactorHeatDisplaySource extends SingleLineDisplaySource {

    @Override
    protected MutableComponent provideLine(DisplayLinkContext context, DisplayTargetStats stats) {
        BlockEntity be = context.getSourceBlockEntity();
        if (!(be instanceof ReactorRodBlockEntity rod))
            return EMPTY_LINE;
        return ReactorReadout.heatLine(rod);
    }

    @Override
    protected boolean allowsLabeling(DisplayLinkContext context) {
        return true;
    }

    @Override
    public int getPassiveRefreshTicks() {
        return 20;
    }
}
