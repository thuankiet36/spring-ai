package com.mining_difficulty.mining_difficulty.domain;

public enum FearGreedLevel {
    EXTREME_FEAR(0, 20, 3),
    FEAR(21, 40, 4),
    NEUTRAL(41, 55, 5),
    GREED(56, 75, 7),
    EXTREME_GREED(76, 100, 8);

    private final int min;
    private final int max;
    private final int score;

    FearGreedLevel(int min, int max, int score) {
        this.min = min;
        this.max = max;
        this.score = score;
    }

    public int getScore() {
        return score;
    }

    public static FearGreedLevel fromValue(int value) {
        if (value < 0 || value > 100) {
            throw new IllegalArgumentException("Fear & Greed value must be 0-100");
        }

        for (FearGreedLevel level: values()) {
            if (value >= level.min && value <= level.max) {
                return level;
            }
        }
        return NEUTRAL;
    }
}
