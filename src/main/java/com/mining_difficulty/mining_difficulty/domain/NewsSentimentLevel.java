package com.mining_difficulty.mining_difficulty.domain;

public enum NewsSentimentLevel {

    NEGATIVE(8),
    NEUTRAL(5),
    POSITIVE(3);

    private final int score;

    NewsSentimentLevel(int score) {
        this.score = score;
    }

    public int getScore() {
        return score;
    }
}
