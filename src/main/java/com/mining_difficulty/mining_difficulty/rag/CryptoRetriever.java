package com.mining_difficulty.mining_difficulty.rag;

import org.springframework.stereotype.Service;

@Service
public class CryptoRetriever {
    public String retrieve(String query) {
        return """
        Cointelegraph reports increased regulatory pressure on exchanges,
        while Bitcoin ETF inflows remain strong.
        """;
    }
}
