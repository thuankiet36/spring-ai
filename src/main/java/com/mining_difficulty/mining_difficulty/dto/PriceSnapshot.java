package com.mining_difficulty.mining_difficulty.dto;

public record PriceSnapshot(String symbol, double priceUsd, double change24h) {
}
