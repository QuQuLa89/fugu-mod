package com.ququla89.fugumod;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;

/**
 * ふぐ包丁とまな板ブロックで共通利用するフグ捌き処理。
 */
public final class FuguFilletService {
    static final int COOLDOWN_TICKS = 10;
    private static final int FAIL_POISON_DURATION_TICKS = 60;

    private FuguFilletService() {
    }

    /**
     * フグを 1 匹消費して捌き、熟練度に応じて結果アイテムと効果を与えます。
     *
     * @param searchWholeInventory true の場合はメインインベントリ全体からフグを探します
     * @return フグが見つかり捌き処理を実行できた場合は true
     */
    public static boolean tryFillet(Level level, Player player, InteractionHand knifeHand, boolean searchWholeInventory) {
        ItemStack knifeStack = player.getItemInHand(knifeHand);
        if (!knifeStack.is(ModItems.FUGU_KNIFE)) {
            return false;
        }
        if (player.getCooldowns().isOnCooldown(knifeStack.getItem())) {
            return false;
        }

        InteractionHand otherHand = knifeHand == InteractionHand.MAIN_HAND
                ? InteractionHand.OFF_HAND
                : InteractionHand.MAIN_HAND;
        ItemStack targetFish = findPufferfish(player, otherHand, searchWholeInventory);
        if (targetFish.isEmpty()) {
            return false;
        }

        if (level.isClientSide) {
            return true;
        }

        if (!player.getAbilities().instabuild) {
            targetFish.shrink(1);
            EquipmentSlot slot = knifeHand == InteractionHand.MAIN_HAND
                    ? EquipmentSlot.MAINHAND
                    : EquipmentSlot.OFFHAND;
            knifeStack.hurtAndBreak(1, player, slot);
        }

        int currentSkill = FuguAttachments.getSkill(player);
        boolean success = FuguSkillLogic.isSuccess(currentSkill, level.getRandom().nextDouble());
        int newSkill = FuguSkillLogic.incrementSkill(currentSkill);
        FuguAttachments.setSkill(player, newSkill);

        boolean masteredNow = !FuguSkillLogic.isMastered(currentSkill) && FuguSkillLogic.isMastered(newSkill);

        if (success) {
            player.getInventory().placeItemBackInInventory(new ItemStack(ModItems.FUGU_SASHIMI));
            player.getInventory().placeItemBackInInventory(new ItemStack(ModItems.PUFFERFISH_TOXIN_SAC));
            level.playSound(null, player.getX(), player.getY(), player.getZ(),
                    SoundEvents.SHEEP_SHEAR, SoundSource.PLAYERS, 0.8f, 1.1f);

            if (masteredNow) {
                level.playSound(null, player.getX(), player.getY(), player.getZ(),
                        SoundEvents.PLAYER_LEVELUP, SoundSource.PLAYERS, 0.8f, 1.0f);
                player.displayClientMessage(
                        Component.translatable("message.fugumod.mastered").withStyle(ChatFormatting.GOLD),
                        true
                );
            } else {
                player.displayClientMessage(
                        Component.translatable(
                                "message.fugumod.fillet_success",
                                newSkill,
                                FuguSkillLogic.MAX_SKILL,
                                FuguSkillLogic.calculateSuccessPercent(newSkill)
                        ).withStyle(ChatFormatting.GREEN),
                        true
                );
            }
        } else {
            player.getInventory().placeItemBackInInventory(new ItemStack(ModItems.RUINED_PUFFERFISH));
            player.addEffect(new MobEffectInstance(MobEffects.POISON, FAIL_POISON_DURATION_TICKS, 0));
            level.playSound(null, player.getX(), player.getY(), player.getZ(),
                    SoundEvents.PUFFER_FISH_STING, SoundSource.PLAYERS, 0.8f, 1.0f);

            if (masteredNow) {
                level.playSound(null, player.getX(), player.getY(), player.getZ(),
                        SoundEvents.PLAYER_LEVELUP, SoundSource.PLAYERS, 0.8f, 1.0f);
                player.displayClientMessage(
                        Component.translatable("message.fugumod.mastered").withStyle(ChatFormatting.GOLD),
                        true
                );
            } else {
                player.displayClientMessage(
                        Component.translatable(
                                "message.fugumod.fillet_fail",
                                newSkill,
                                FuguSkillLogic.MAX_SKILL,
                                FuguSkillLogic.calculateSuccessPercent(newSkill)
                        ).withStyle(ChatFormatting.DARK_PURPLE),
                        true
                );
            }
        }

        player.getCooldowns().addCooldown(ModItems.FUGU_KNIFE, COOLDOWN_TICKS);
        return true;
    }

    private static ItemStack findPufferfish(Player player, InteractionHand preferredHand, boolean searchWholeInventory) {
        ItemStack preferred = player.getItemInHand(preferredHand);
        if (preferred.is(Items.PUFFERFISH)) {
            return preferred;
        }
        if (!searchWholeInventory) {
            return ItemStack.EMPTY;
        }
        Inventory inv = player.getInventory();
        for (int i = 0; i < inv.getContainerSize(); i++) {
            ItemStack stack = inv.getItem(i);
            if (stack.is(Items.PUFFERFISH)) {
                return stack;
            }
        }
        return ItemStack.EMPTY;
    }
}
