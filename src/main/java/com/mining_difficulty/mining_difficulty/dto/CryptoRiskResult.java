package com.mining_difficulty.mining_difficulty.dto;

public record CryptoRiskResult(
    int fearGreedScore, int volatilityScore, int newsScore, int finalRiskScore) {}
