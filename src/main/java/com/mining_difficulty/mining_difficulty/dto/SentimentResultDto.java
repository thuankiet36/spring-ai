package com.mining_difficulty.mining_difficulty.dto;

import com.mining_difficulty.mining_difficulty.domain.NewsSentimentLevel;

public record SentimentResultDto(
    NewsSentimentLevel sentimentLevel, double confidence, String reason) {}
