package com.mining_difficulty.mining_difficulty.agent;

import com.mining_difficulty.mining_difficulty.domain.VolatilityLevel;
import com.mining_difficulty.mining_difficulty.dto.AgentResult;
import com.mining_difficulty.mining_difficulty.tool.VolatilityTool;
import org.springframework.stereotype.Component;

@Component
public class VolatilityAgent {
  private final VolatilityTool volatilityTool;

  public VolatilityAgent(VolatilityTool volatilityTool) {
    this.volatilityTool = volatilityTool;
  }

  public AgentResult analyze() {
    double v = volatilityTool.calculate30d();
    var level = VolatilityLevel.fromValue(v);

    return new AgentResult(
        level.getScore(), "30-day volatility = " + v + "% (" + level.name() + ")", 0.6);
  }
}
