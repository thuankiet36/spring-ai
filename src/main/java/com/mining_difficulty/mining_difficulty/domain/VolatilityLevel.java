package com.mining_difficulty.mining_difficulty.domain;

public enum VolatilityLevel {
    LOW(0, 2, 3),
    MEDIUM(2, 5, 5),
    HIGH(5, 100, 8);

    private final double min;
    private final double max;
    private final int score;

    VolatilityLevel(double min, double max, int score) {
        this.min = min;
        this.max = max;
        this.score = score;
    }

    public int getScore() { return score; }

    public static VolatilityLevel fromValue(double v) {
        for (VolatilityLevel level : values()) {
            if (v >= level.min && v < level.max) return level;
        }
        return MEDIUM;
    }
}
