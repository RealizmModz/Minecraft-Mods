package com.realizmmodz.smartsurvival;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.level.BlockEvent;

@EventBusSubscriber(modid = SmartSurvival.MOD_ID)
public final class ToolProtection {
    private ToolProtection() {}

    @SubscribeEvent
    public static void onBlockBreak(BlockEvent.BreakEvent event) {
        Player player = event.getPlayer();
        if (player == null || player.isCreative() || !SurvivalConfig.PROTECT_TOOLS.get()) return;
        ItemStack held = player.getMainHandItem();
        if (!held.isDamageableItem()) return;
        int remaining = held.getMaxDamage() - held.getDamageValue();
        if (remaining <= SurvivalConfig.MINIMUM_DURABILITY.get()) event.setCanceled(true);
    }
}
