package com.mining_difficulty.mining_difficulty.controller;

import com.mining_difficulty.mining_difficulty.agent.CompositeRiskAgent;
import com.mining_difficulty.mining_difficulty.dto.CryptoRiskResult;
import com.mining_difficulty.mining_difficulty.dto.FinalCryptoRiskResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CryptoRiskController {
  private final CompositeRiskAgent compositeRiskAgent;

  public CryptoRiskController(CompositeRiskAgent compositeRiskAgent) {
    this.compositeRiskAgent = compositeRiskAgent;
  }

  @GetMapping("/api/crypto/risk")
  public FinalCryptoRiskResult analyze() {
    return compositeRiskAgent.analyze();
  }
}
