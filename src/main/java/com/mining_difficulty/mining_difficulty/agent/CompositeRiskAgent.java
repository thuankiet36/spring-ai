package com.mining_difficulty.mining_difficulty.agent;

import com.mining_difficulty.mining_difficulty.dto.CryptoRiskResult;
import org.springframework.stereotype.Component;

@Component
public class CompositeRiskAgent {
    private final FearGreedAgent fearGreedAgent;
    private final VolatilityAgent volatilityAgent;
    private final NewsSentimentAgent newsAgent;

    public CompositeRiskAgent(FearGreedAgent fearGreedAgent,
                              VolatilityAgent volatilityAgent,
                              NewsSentimentAgent newsAgent) {
        this.fearGreedAgent = fearGreedAgent;
        this.volatilityAgent = volatilityAgent;
        this.newsAgent = newsAgent;
    }

    public CryptoRiskResult analyze() {
        int fg = fearGreedAgent.analyze();
        int vol = volatilityAgent.analyze();
        int news = newsAgent.analyze();

        int finalScore = Math.round((fg + vol + news) / 3.0f);

        return new CryptoRiskResult(fg, vol, news, finalScore);
    }
}
