package com.mining_difficulty.mining_difficulty.agent;

import com.mining_difficulty.mining_difficulty.domain.FearGreedLevel;
import com.mining_difficulty.mining_difficulty.tool.FearGreedTool;
import org.springframework.stereotype.Component;

@Component
public class FearGreedAgent {
    private final FearGreedTool fearGreedTool;

    public FearGreedAgent(FearGreedTool fearGreedTool) {
        this.fearGreedTool = fearGreedTool;
    }

    public int analyze() {
        return FearGreedLevel.fromValue(fearGreedTool.getLatest().value()).getScore();
    }
}
