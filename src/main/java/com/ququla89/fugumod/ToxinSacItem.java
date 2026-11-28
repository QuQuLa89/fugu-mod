package com.ququla89.fugumod;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;

import java.util.List;

/**
 * 毒のポーションの醸造素材になるフグの毒袋アイテム。
 */
public class ToxinSacItem extends Item {
    public ToxinSacItem(Properties properties) {
        super(properties);
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltipComponents, TooltipFlag tooltipFlag) {
        tooltipComponents.add(Component.translatable("tooltip.fugumod.pufferfish_toxin_sac").withStyle(ChatFormatting.DARK_PURPLE));
    }
}
