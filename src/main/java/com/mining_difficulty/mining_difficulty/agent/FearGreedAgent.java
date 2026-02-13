package com.mining_difficulty.mining_difficulty.agent;

import com.mining_difficulty.mining_difficulty.domain.FearGreedLevel;
import com.mining_difficulty.mining_difficulty.dto.AgentResult;
import com.mining_difficulty.mining_difficulty.tool.FearGreedTool;
import org.springframework.stereotype.Component;

@Component
public class FearGreedAgent {
  private final FearGreedTool fearGreedTool;

  public FearGreedAgent(FearGreedTool fearGreedTool) {
    this.fearGreedTool = fearGreedTool;
  }

  public AgentResult analyze() {
    var data = fearGreedTool.getLatest();
    var level = FearGreedLevel.fromValue(data.value());

    return new AgentResult(
        level.getScore(), "Fear & Greed Index = " + data.value() + " (" + level.name() + ")", 0.9);
  }
}
