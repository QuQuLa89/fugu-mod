package com.ququla89.fugumod;

import com.mojang.brigadier.arguments.IntegerArgumentType;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;

/**
 * 熟練度の確認とテスト用設定を行う /fuguskill コマンド。
 */
public final class FuguCommands {
    private FuguCommands() {
    }

    public static void register() {
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) ->
                dispatcher.register(Commands.literal("fuguskill")
                        .then(Commands.literal("get")
                                .executes(context -> {
                                    ServerPlayer player = context.getSource().getPlayerOrException();
                                    int skill = FuguAttachments.getSkill(player);
                                    int percent = FuguSkillLogic.calculateSuccessPercent(skill);
                                    context.getSource().sendSuccess(
                                            () -> Component.translatable("command.fugumod.skill_get", skill, FuguSkillLogic.MAX_SKILL, percent),
                                            false
                                    );
                                    return skill;
                                }))
                        .then(Commands.literal("set")
                                .requires(source -> source.hasPermission(2))
                                .then(Commands.argument("level", IntegerArgumentType.integer(0, FuguSkillLogic.MAX_SKILL))
                                        .executes(context -> {
                                            ServerPlayer player = context.getSource().getPlayerOrException();
                                            int level = IntegerArgumentType.getInteger(context, "level");
                                            FuguAttachments.setSkill(player, level);
                                            int percent = FuguSkillLogic.calculateSuccessPercent(level);
                                            context.getSource().sendSuccess(
                                                    () -> Component.translatable("command.fugumod.skill_set", level, FuguSkillLogic.MAX_SKILL, percent),
                                                    true
                                            );
                                            return level;
                                        }))))
        );
    }
}
