package com.realizmmodz.smartsurvival;

import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.level.BlockEvent;

/**
 * Server-side durability guard. Cancels the break before a protected tool
 * can lose additional durability, and throttles action-bar notifications.
 */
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
        if (remaining > SurvivalConfig.MINIMUM_DURABILITY.get()) return;

        event.setCanceled(true);
        // A held mouse button can fire this event repeatedly; show at most
        // one warning per second rather than flooding the action bar.
        if (player.tickCount % 20 == 0) {
            player.displayClientMessage(
                Component.translatable("message.smartsurvival.tool_protected", remaining), true);
        }
    }
}
