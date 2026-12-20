package com.realizmmodz.smartsurvival;

import java.util.ArrayDeque;
import java.util.HashSet;
import java.util.Set;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.level.BlockEvent;

/**
 * Sneak to mine a bounded connected vein of matching ore blocks.
 * Uses the normal player break path so drops, permissions and tool wear apply.
 */
@EventBusSubscriber(modid = SmartSurvival.MOD_ID)
public final class VeinMining {
    private static final ThreadLocal<Boolean> ACTIVE = ThreadLocal.withInitial(() -> false);
    private VeinMining() {}

    @SubscribeEvent
    public static void onBreak(BlockEvent.BreakEvent event) {
        if (ACTIVE.get() || !SurvivalConfig.VEIN_MINING.get()) return;
        if (!(event.getPlayer() instanceof ServerPlayer player)) return;
        if (!player.isShiftKeyDown() || player.isCreative()) return;
        if (!(player.level() instanceof ServerLevel level)) return;
        BlockState original = event.getState();
        if (!original.is(BlockTags.MINEABLE_WITH_PICKAXE) || !isOre(original)) return;
        if (player.getMainHandItem().isEmpty()) return;

        int max = SurvivalConfig.MAX_VEIN_BLOCKS.get();
        ArrayDeque<BlockPos> queue = new ArrayDeque<>();
        Set<BlockPos> visited = new HashSet<>();
        queue.add(event.getPos().immutable());
        visited.add(event.getPos().immutable());
        int broken = 0;

        ACTIVE.set(true);
        try {
            while (!queue.isEmpty() && broken < max - 1) {
                BlockPos current = queue.removeFirst();
                for (int dx = -1; dx <= 1; dx++) {
                    for (int dy = -1; dy <= 1; dy++) {
                        for (int dz = -1; dz <= 1; dz++) {
                            if (dx == 0 && dy == 0 && dz == 0) continue;
                            BlockPos next = current.offset(dx, dy, dz).immutable();
                            if (!visited.add(next) || visited.size() > max * 27) continue;
                            if (!level.getBlockState(next).is(original.getBlock())) continue;
                            if (broken >= max - 1) break;
                            if (player.getMainHandItem().isEmpty()) return;
                            if (player.getMainHandItem().isDamageableItem()
                                && player.getMainHandItem().getMaxDamage() - player.getMainHandItem().getDamageValue()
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

    private static boolean isOre(BlockState state) {
        return state.is(Blocks.COAL_ORE) || state.is(Blocks.DEEPSLATE_COAL_ORE)
            || state.is(Blocks.IRON_ORE) || state.is(Blocks.DEEPSLATE_IRON_ORE)
            || state.is(Blocks.COPPER_ORE) || state.is(Blocks.DEEPSLATE_COPPER_ORE)
            || state.is(Blocks.GOLD_ORE) || state.is(Blocks.DEEPSLATE_GOLD_ORE)
            || state.is(Blocks.REDSTONE_ORE) || state.is(Blocks.DEEPSLATE_REDSTONE_ORE)
            || state.is(Blocks.LAPIS_ORE) || state.is(Blocks.DEEPSLATE_LAPIS_ORE)
            || state.is(Blocks.DIAMOND_ORE) || state.is(Blocks.DEEPSLATE_DIAMOND_ORE)
            || state.is(Blocks.EMERALD_ORE) || state.is(Blocks.DEEPSLATE_EMERALD_ORE)
            || state.is(Blocks.NETHER_QUARTZ_ORE) || state.is(Blocks.NETHER_GOLD_ORE)
            || state.is(Blocks.ANCIENT_DEBRIS);
    }
}
