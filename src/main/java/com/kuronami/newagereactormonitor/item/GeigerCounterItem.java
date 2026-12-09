package com.kuronami.newagereactormonitor.item;

import com.kuronami.newagereactormonitor.ReactorReadout;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.chunk.LevelChunk;
import org.antarcticgardens.cna.content.nuclear.reactor.rod.ReactorRodBlockEntity;

/**
 * 手に持っている間、近くの炉心ロッドの熱をアクションバーに出す。表示は
 * Going Nuclear の GeigerCounterItem と同じく 10 tick 間隔・保持時のみ。
 * サーバー側で読むのは、熱の値がクライアントへ同期される間隔に左右されないため。
 */
public class GeigerCounterItem extends Item {

    private static final int SCAN_INTERVAL_TICKS = 10;
    private static final int SCAN_RADIUS_BLOCKS = 16;

    public GeigerCounterItem(Properties properties) {
        super(properties);
    }

    @Override
    public void inventoryTick(ItemStack stack, Level level, Entity entity, int slotId, boolean isSelected) {
        if (level.isClientSide || !(entity instanceof ServerPlayer player))
            return;
        if (!isSelected && player.getOffhandItem() != stack)
            return;
        if (level.getGameTime() % SCAN_INTERVAL_TICKS != 0)
            return;

        ReactorRodBlockEntity rod = findNearestRod(player);
        if (rod == null) {
            player.displayClientMessage(Component.translatable("newage_reactor_monitor.geiger.no_reactor")
                    .withStyle(ChatFormatting.GRAY), true);
            return;
        }
        player.displayClientMessage(ReactorReadout.heatLine(rod), true);
    }

    /**
     * チャンク単位で周囲1チャンクを見て、半径内で最も近い炉心ロッドを返す。
     * 33³ のブロック走査を避けるため、読み込み済みのチャンクだけを見る。
     */
    private static ReactorRodBlockEntity findNearestRod(ServerPlayer player) {
        int centerX = player.blockPosition().getX() >> 4;
        int centerZ = player.blockPosition().getZ() >> 4;
        double maxDistanceSqr = (double) SCAN_RADIUS_BLOCKS * SCAN_RADIUS_BLOCKS;

        ReactorRodBlockEntity nearest = null;
        double nearestDistanceSqr = Double.MAX_VALUE;

        for (int offsetX = -1; offsetX <= 1; offsetX++) {
            for (int offsetZ = -1; offsetZ <= 1; offsetZ++) {
                LevelChunk chunk = player.level()
                        .getChunkSource()
                        .getChunkNow(centerX + offsetX, centerZ + offsetZ);
                if (chunk == null)
                    continue;
                for (BlockEntity be : chunk.getBlockEntities().values()) {
                    if (!(be instanceof ReactorRodBlockEntity rod))
                        continue;
                    double distanceSqr = player.blockPosition().distSqr(be.getBlockPos());
                    if (distanceSqr > maxDistanceSqr || distanceSqr >= nearestDistanceSqr)
                        continue;
                    nearestDistanceSqr = distanceSqr;
                    nearest = rod;
                }
            }
        }
        return nearest;
    }
}
