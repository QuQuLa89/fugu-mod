package com.ququla89.fugumod;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemCooldowns;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class FuguFilletServiceTest {

    @Test
    void cooldownDurationMatchesTenTicks() {
        assertEquals(10, FuguFilletService.COOLDOWN_TICKS);
    }

    @Test
    void itemCooldownStaysActiveForTenTicksAndExpiresOnTenthTick() {
        ItemCooldowns cooldowns = new ItemCooldowns();
        Item knifeKey = null;

        assertFalse(cooldowns.isOnCooldown(knifeKey));

        cooldowns.addCooldown(knifeKey, FuguFilletService.COOLDOWN_TICKS);
        assertTrue(cooldowns.isOnCooldown(knifeKey));

        for (int i = 0; i < FuguFilletService.COOLDOWN_TICKS - 1; i++) {
            cooldowns.tick();
            assertTrue(cooldowns.isOnCooldown(knifeKey));
        }

        cooldowns.tick();
        assertFalse(cooldowns.isOnCooldown(knifeKey));
    }
}
