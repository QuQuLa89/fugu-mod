package com.ququla89.fugumod;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class FuguSkillLogicTest {

    @Test
    void initialSkillHasTenPercentSuccessRate() {
        assertEquals(0.10, FuguSkillLogic.calculateSuccessRate(0), 1e-9);
        assertEquals(10, FuguSkillLogic.calculateSuccessPercent(0));
        assertFalse(FuguSkillLogic.isMastered(0));
    }

    @Test
    void successRateScalesByTenPercentPerPracticeAndCapsAtHundred() {
        assertEquals(20, FuguSkillLogic.calculateSuccessPercent(1));
        assertEquals(50, FuguSkillLogic.calculateSuccessPercent(4));
        assertEquals(90, FuguSkillLogic.calculateSuccessPercent(8));
        assertEquals(100, FuguSkillLogic.calculateSuccessPercent(9));
        assertEquals(100, FuguSkillLogic.calculateSuccessPercent(10));
    }

    @Test
    void skillIsClampedToValidRange() {
        assertEquals(0, FuguSkillLogic.clampSkill(-5));
        assertEquals(10, FuguSkillLogic.clampSkill(99));
        assertEquals(10, FuguSkillLogic.calculateSuccessPercent(-3));
        assertEquals(100, FuguSkillLogic.calculateSuccessPercent(42));
    }

    @Test
    void rollBoundaryDeterminesSuccessAccurately() {
        assertTrue(FuguSkillLogic.isSuccess(0, 0.099));
        assertFalse(FuguSkillLogic.isSuccess(0, 0.100));
        assertTrue(FuguSkillLogic.isSuccess(9, 0.999));
    }

    @Test
    void incrementSkillStopsAtMaxAndMarksMastered() {
        int skill = 0;
        for (int i = 0; i < 9; i++) {
            skill = FuguSkillLogic.incrementSkill(skill);
            assertFalse(FuguSkillLogic.isMastered(skill));
        }
        skill = FuguSkillLogic.incrementSkill(skill);
        assertEquals(FuguSkillLogic.MAX_SKILL, skill);
        assertTrue(FuguSkillLogic.isMastered(skill));
        assertEquals(FuguSkillLogic.MAX_SKILL, FuguSkillLogic.incrementSkill(skill));
    }
}
