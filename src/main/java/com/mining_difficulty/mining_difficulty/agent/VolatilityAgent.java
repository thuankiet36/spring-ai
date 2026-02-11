package com.mining_difficulty.mining_difficulty.agent;

import com.mining_difficulty.mining_difficulty.domain.VolatilityLevel;
import com.mining_difficulty.mining_difficulty.tool.VolatilityTool;
import org.springframework.stereotype.Component;

@Component
public class VolatilityAgent {
    private final VolatilityTool volatilityTool;

    public VolatilityAgent(VolatilityTool volatilityTool) {
        this.volatilityTool = volatilityTool;
    }

    public int analyze() {
        return VolatilityLevel.fromValue(volatilityTool.calculate30d())
                .getScore();
    }
}
