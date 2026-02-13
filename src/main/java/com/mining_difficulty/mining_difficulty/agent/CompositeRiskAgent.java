package com.mining_difficulty.mining_difficulty.agent;

import com.mining_difficulty.mining_difficulty.dto.AgentResult;
import com.mining_difficulty.mining_difficulty.dto.CryptoRiskResult;
import com.mining_difficulty.mining_difficulty.dto.FinalCryptoRiskResult;
import org.springframework.stereotype.Component;

@Component
public class CompositeRiskAgent {
  private final FearGreedAgent fearGreedAgent;
  private final VolatilityAgent volatilityAgent;
  private final NewsSentimentAgent newsAgent;

  public CompositeRiskAgent(
      FearGreedAgent fearGreedAgent,
      VolatilityAgent volatilityAgent,
      NewsSentimentAgent newsAgent) {
    this.fearGreedAgent = fearGreedAgent;
    this.volatilityAgent = volatilityAgent;
    this.newsAgent = newsAgent;
  }

  public FinalCryptoRiskResult analyze() {
    AgentResult fg = fearGreedAgent.analyze();
    AgentResult vol = volatilityAgent.analyze();
    AgentResult news = newsAgent.analyze();

    int finalScore = Math.round((fg.score() + vol.score() + news.score()) / 3.0f);
    double confidence = (fg.confidence() + vol.confidence() + news.confidence()) / 3.0;

    return new FinalCryptoRiskResult(fg, vol, news, finalScore, confidence);
  }
}
