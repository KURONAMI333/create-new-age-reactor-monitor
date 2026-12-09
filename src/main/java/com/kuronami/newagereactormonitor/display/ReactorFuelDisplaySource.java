package com.kuronami.newagereactormonitor.display;

import java.util.List;

import com.kuronami.newagereactormonitor.ReactorReadout;
import com.simibubi.create.content.redstone.displayLink.DisplayLinkContext;
import com.simibubi.create.content.redstone.displayLink.source.PercentOrProgressBarDisplaySource;
import com.simibubi.create.foundation.gui.ModularGuiLineBuilder;

import net.minecraft.network.chat.Component;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;
import org.antarcticgardens.cna.content.nuclear.reactor.rod.ReactorRodBlockEntity;

/**
 * 炉心ロッドの燃料を割合（既定）または文字バーで出す。モードの並びと既定は
 * Create の FillLevelDisplaySource に合わせる。getProgress が null の時は
 * 親が空行を返すので、炉心ロッド以外のブロックでは何も出ない。
 */
public class ReactorFuelDisplaySource extends PercentOrProgressBarDisplaySource {

    @Override
    protected Float getProgress(DisplayLinkContext context) {
        BlockEntity be = context.getSourceBlockEntity();
        if (!(be instanceof ReactorRodBlockEntity rod))
            return null;
        return Math.max(0f, Math.min(1f, ReactorReadout.fuelRatio(rod)));
    }

    @Override
    protected boolean progressBarActive(DisplayLinkContext context) {
        return context.sourceConfig().getInt("Mode") != 0;
    }

    @Override
    protected boolean allowsLabeling(DisplayLinkContext context) {
        return true;
    }

    @Override
    public int getPassiveRefreshTicks() {
        return 20;
    }

    @Override
    @OnlyIn(Dist.CLIENT)
    public void initConfigurationWidgets(DisplayLinkContext context, ModularGuiLineBuilder builder, boolean isFirstLine) {
        super.initConfigurationWidgets(context, builder, isFirstLine);
        if (isFirstLine)
            return;
        builder.addSelectionScrollInput(0, 120,
            (si, l) -> si.forOptions(List.of(
                    Component.translatable("newage_reactor_monitor.display_source.reactor_fuel.percent"),
                    Component.translatable("newage_reactor_monitor.display_source.reactor_fuel.progress_bar")))
                .titled(Component.translatable("newage_reactor_monitor.display_source.reactor_fuel.mode")),
            "Mode");
    }
}
