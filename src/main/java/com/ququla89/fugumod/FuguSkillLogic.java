package com.ququla89.fugumod;

/**
 * フグ捌きの熟練度と成功率に関する純粋ロジック。
 */
public final class FuguSkillLogic {
    public static final int MAX_SKILL = 10;
    public static final double BASE_SUCCESS_RATE = 0.10;
    public static final double SKILL_STEP_RATE = 0.10;

    private FuguSkillLogic() {
    }

    /**
     * 熟練度を 0..MAX_SKILL の範囲に収めます。
     */
    public static int clampSkill(int skill) {
        return Math.max(0, Math.min(MAX_SKILL, skill));
    }

    /**
     * 現在の熟練度に応じた成功率（0.10..1.00）を返します。
     */
    public static double calculateSuccessRate(int currentSkill) {
        int clamped = clampSkill(currentSkill);
        return Math.min(1.0, BASE_SUCCESS_RATE + clamped * SKILL_STEP_RATE);
    }

    /**
     * 現在の熟練度に応じた成功率（10..100%）を整数で返します。
     */
    public static int calculateSuccessPercent(int currentSkill) {
        return (int) Math.round(calculateSuccessRate(currentSkill) * 100.0);
    }

    /**
     * 乱数値 roll（[0.0, 1.0)）が成功率未満であれば成功と判定します。
     */
    public static boolean isSuccess(int currentSkill, double roll) {
        return roll < calculateSuccessRate(currentSkill);
    }

    /**
     * 練習後の熟練度を 1 増加させます（上限 MAX_SKILL）。
     */
    public static int incrementSkill(int currentSkill) {
        return Math.min(MAX_SKILL, clampSkill(currentSkill) + 1);
    }

    /**
     * 熟練度が上限に達し、免許皆伝状態であるかを返します。
     */
    public static boolean isMastered(int currentSkill) {
        return clampSkill(currentSkill) >= MAX_SKILL;
    }
}
