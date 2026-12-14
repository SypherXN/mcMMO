package com.gmail.nossr50.util.skills;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SkillUtilsArmorDurabilityTest {

    @Test
    void honorsCustomMaxDamage() {
        // Custom leather armor with 1000 max damage must not be clamped to the 55 vanilla cap
        assertEquals(502,
                SkillUtils.applyArmorDurabilityDamage(500, 1000, 2.0, 0, 1.0));
        // Damage that would cross the custom cap stops at it
        assertEquals(1000,
                SkillUtils.applyArmorDurabilityDamage(999, 1000, 2.0, 0, 1.0));
    }

    @Test
    void neverReducesExistingWear() {
        // Item max was lowered below its current wear; existing damage must be preserved
        assertEquals(600, SkillUtils.applyArmorDurabilityDamage(600, 500, 2.0, 0, 1.0));
    }

    @Test
    void ordinaryArmorBehavesAsBefore() {
        assertEquals(12, SkillUtils.applyArmorDurabilityDamage(10, 55, 2.0, 0, 1.0));
        assertEquals(55, SkillUtils.applyArmorDurabilityDamage(55, 55, 2.0, 0, 1.0));
    }

    @Test
    void unbreakingCurveIsPreserved() {
        // 2 * (0.6 + 0.4 / 4) = 1.4 -> 1 point
        assertEquals(1, SkillUtils.applyArmorDurabilityDamage(0, 55, 2.0, 3, 1.0));
    }
}
