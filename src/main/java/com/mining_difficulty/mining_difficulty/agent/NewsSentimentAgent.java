package com.mining_difficulty.mining_difficulty.agent;

import com.mining_difficulty.mining_difficulty.domain.NewsSentimentLevel;
import com.mining_difficulty.mining_difficulty.tool.RssNewsTool;
import org.springframework.stereotype.Component;

@Component
public class NewsSentimentAgent {
    private final RssNewsTool rssNewsTool;

    public NewsSentimentAgent(RssNewsTool rssNewsTool) {
        this.rssNewsTool = rssNewsTool;
    }

    public int analyze() {
        var news = rssNewsTool.fetchLatest(10);

        long negative = news.stream()
                .filter(n -> n.title().toLowerCase()
                        .matches(".*(hack|crash|ban|lawsuit|liquidation).*"))
                .count();
        if (negative >= 4) return NewsSentimentLevel.NEGATIVE.getScore();
        if (negative >= 2) return NewsSentimentLevel.NEUTRAL.getScore();

        return NewsSentimentLevel.POSITIVE.getScore();
    }
}
