package com.ququla89.fugumod;

import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;

/**
 * MODで追加するアイテムの登録管理。
 */
public final class ModItems {
    public static final Item FUGU_KNIFE = registerItem(
            "fugu_knife",
            new FuguKnifeItem(new Item.Properties().stacksTo(1).durability(128))
    );

    public static final Item FUGU_SASHIMI = registerItem(
            "fugu_sashimi",
            new Item(new Item.Properties().food(new FoodProperties.Builder()
                    .nutrition(6)
                    .saturationModifier(0.8f)
                    .effect(new MobEffectInstance(MobEffects.REGENERATION, 100, 0), 1.0f)
                    .build()))
    );

    public static final Item RUINED_PUFFERFISH = registerItem(
            "ruined_pufferfish",
            new Item(new Item.Properties().food(new FoodProperties.Builder()
                    .nutrition(2)
                    .saturationModifier(0.1f)
                    .effect(new MobEffectInstance(MobEffects.POISON, 200, 1), 1.0f)
                    .effect(new MobEffectInstance(MobEffects.CONFUSION, 160, 0), 1.0f)
                    .effect(new MobEffectInstance(MobEffects.HUNGER, 200, 0), 1.0f)
                    .build()))
    );

    public static final Item PUFFERFISH_TOXIN_SAC = registerItem(
            "pufferfish_toxin_sac",
            new ToxinSacItem(new Item.Properties())
    );

    private ModItems() {
    }

    private static Item registerItem(String name, Item item) {
        return Registry.register(
                BuiltInRegistries.ITEM,
                ResourceLocation.fromNamespaceAndPath(FuguMod.MOD_ID, name),
                item
        );
    }

    public static void register() {
        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.TOOLS_AND_UTILITIES)
                .register(entries -> entries.accept(FUGU_KNIFE));

        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.FOOD_AND_DRINKS)
                .register(entries -> {
                    entries.accept(FUGU_SASHIMI);
                    entries.accept(RUINED_PUFFERFISH);
                });

        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.INGREDIENTS)
                .register(entries -> entries.accept(PUFFERFISH_TOXIN_SAC));

        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.FUNCTIONAL_BLOCKS)
                .register(entries -> entries.accept(ModBlocks.CUTTING_BOARD));
    }
}
