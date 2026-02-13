package com.mining_difficulty.mining_difficulty.agent;

import com.mining_difficulty.mining_difficulty.domain.NewsSentimentLevel;
import com.mining_difficulty.mining_difficulty.dto.AgentResult;
import com.mining_difficulty.mining_difficulty.tool.RssNewsTool;
import org.springframework.stereotype.Component;

@Component
public class NewsSentimentAgent {
  private final RssNewsTool rssNewsTool;

  public NewsSentimentAgent(RssNewsTool rssNewsTool) {
    this.rssNewsTool = rssNewsTool;
  }

  public AgentResult analyze() {
    var news = rssNewsTool.fetchLatest(10);

    long negative =
        news.stream()
            .filter(
                n -> n.title().toLowerCase().matches(".*(hack|crash|ban|lawsuit|liquidation).*"))
            .count();

    int score;
    String sentiment;

    if (negative >= 4) {
      score = 8;
      sentiment = "NEGATIVE";
    } else if (negative >= 2) {
      score = 5;
      sentiment = "NEUTRAL";
    } else {
      score = 3;
      sentiment = "POSITIVE";
    }

    return new AgentResult(
        score,
        negative + "/10 headlines classified " + sentiment,
        Math.min(1.0, news.size() / 10.0));
  }
}
