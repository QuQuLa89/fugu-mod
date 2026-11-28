package com.ququla89.fugumod;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.registry.FabricBrewingRecipeRegistryBuilder;
import net.minecraft.world.item.alchemy.Potions;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Fugu Mod エントリーポイント。
 */
public class FuguMod implements ModInitializer {
    public static final String MOD_ID = "fugumod";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        FuguAttachments.register();
        ModBlocks.register();
        ModItems.register();
        FuguCommands.register();

        FabricBrewingRecipeRegistryBuilder.BUILD.register(builder ->
                builder.addMix(Potions.AWKWARD, ModItems.PUFFERFISH_TOXIN_SAC, Potions.POISON)
        );

        LOGGER.info("Fugu Mod initialized!");
    }
}
