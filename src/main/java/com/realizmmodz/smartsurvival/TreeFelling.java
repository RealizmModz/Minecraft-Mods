package com.realizmmodz.smartsurvival;

import java.util.ArrayDeque;
import java.util.HashSet;
import java.util.Set;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.level.BlockEvent;

/** Sneak with an appropriate tool to fell connected logs of leaf-covered trees. */
@EventBusSubscriber(modid = SmartSurvival.MOD_ID)
public final class TreeFelling {
    private static final ThreadLocal<Boolean> ACTIVE = ThreadLocal.withInitial(() -> false);
    private TreeFelling() {}

    @SubscribeEvent
    public static void onBreak(BlockEvent.BreakEvent event) {
        if (ACTIVE.get() || event.isCanceled() || !SurvivalConfig.TREE_FELLING.get()) return;
        if (!(event.getPlayer() instanceof ServerPlayer player) || !player.isShiftKeyDown() || player.isCreative()) return;
        if (!(player.level() instanceof ServerLevel level)) return;
        BlockState original = event.getState();
        if (!original.is(BlockTags.LOGS)) return;
        ItemStack tool = player.getMainHandItem();
        if (tool.isEmpty() || !tool.isCorrectToolForDrops(original)) return;
        BlockPos origin = event.getPos().immutable();
        if (!hasNearbyLeaves(level, origin)) return;

        int max = SurvivalConfig.MAX_TREE_LOGS.get();
        ArrayDeque<BlockPos> queue = new ArrayDeque<>();
        Set<BlockPos> visited = new HashSet<>();
        queue.add(origin);
        visited.add(origin);
        int broken = 0;
        ACTIVE.set(true);
        try {
            while (!queue.isEmpty() && broken < max - 1) {
                BlockPos current = queue.removeFirst();
                for (int dx = -1; dx <= 1 && broken < max - 1; dx++) {
                    for (int dy = 0; dy <= 1 && broken < max - 1; dy++) {
                        for (int dz = -1; dz <= 1 && broken < max - 1; dz++) {
                            if (dx == 0 && dy == 0 && dz == 0) continue;
                            BlockPos next = current.offset(dx, dy, dz).immutable();
                            if (Math.abs(next.getX() - origin.getX()) > 8
                                || next.getY() - origin.getY() > 32
                                || Math.abs(next.getZ() - origin.getZ()) > 8) continue;
                            if (!visited.add(next) || !level.hasChunkAt(next)) continue;
                            if (!level.getBlockState(next).is(original.getBlock())) continue;
                            ItemStack held = player.getMainHandItem();
                            if (held.isEmpty() || !held.isCorrectToolForDrops(original)) return;
                            if (SurvivalConfig.PROTECT_TOOLS.get() && held.isDamageableItem()
                                && held.getMaxDamage() - held.getDamageValue()
                                    <= SurvivalConfig.MINIMUM_DURABILITY.get()) return;
                            if (player.gameMode.destroyBlock(next)) {
                                broken++;
                                queue.add(next);
                            }
                        }
                    }
                }
            }
        } finally {
            ACTIVE.remove();
        }
    }

    private static boolean hasNearbyLeaves(ServerLevel level, BlockPos origin) {
        for (int dx = -3; dx <= 3; dx++) {
            for (int dy = 0; dy <= 7; dy++) {
                for (int dz = -3; dz <= 3; dz++) {
                    BlockPos pos = origin.offset(dx, dy, dz);
                    if (level.hasChunkAt(pos) && level.getBlockState(pos).is(BlockTags.LEAVES)) return true;
                }
            }
        }
        return false;
    }
}
