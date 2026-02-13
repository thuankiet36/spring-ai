package com.mining_difficulty.mining_difficulty.dto;

public record FinalCryptoRiskResult(
    AgentResult fearGreed,
    AgentResult volatility,
    AgentResult news,
    int finalScore,
    double confidence) {}
