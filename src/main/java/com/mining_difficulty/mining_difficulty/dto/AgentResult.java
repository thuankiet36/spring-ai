package com.mining_difficulty.mining_difficulty.dto;

public record AgentResult(
        int score,
        String explanation,
        double confidence
) {}
