package com.ququla89.fugumod;

import com.mojang.serialization.Codec;
import net.fabricmc.fabric.api.attachment.v1.AttachmentRegistry;
import net.fabricmc.fabric.api.attachment.v1.AttachmentType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Player;

/**
 * プレイヤー単位で永続化するフグ捌き熟練度 Attachment。
 */
@SuppressWarnings("UnstableApiUsage")
public final class FuguAttachments {
    public static final AttachmentType<Integer> FUGU_SKILL = AttachmentRegistry.create(
            ResourceLocation.fromNamespaceAndPath(FuguMod.MOD_ID, "fugu_skill"),
            builder -> builder
                    .initializer(() -> 0)
                    .persistent(Codec.INT)
                    .copyOnDeath()
    );

    private FuguAttachments() {
    }

    public static int getSkill(Player player) {
        return FuguSkillLogic.clampSkill(player.getAttachedOrCreate(FUGU_SKILL));
    }

    public static void setSkill(Player player, int value) {
        player.setAttached(FUGU_SKILL, FuguSkillLogic.clampSkill(value));
    }

    public static void register() {
        // クラスロードにより AttachmentType を登録する
    }
}
