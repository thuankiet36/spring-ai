package com.mining_difficulty.mining_difficulty.tool;

import com.mining_difficulty.mining_difficulty.dto.FearGreedDataDto;
import com.mining_difficulty.mining_difficulty.dto.response.FearGreedApiResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class FearGreedTool {
    private static final String API =
            "https://api.alternative.me/fng/?limit=1";

    private final RestTemplate restTemplate;

    public FearGreedTool(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }


    public FearGreedDataDto getLatest() {
        return restTemplate
                .getForObject(API, FearGreedApiResponse.class)
                .getData().get(0);
    }
}
