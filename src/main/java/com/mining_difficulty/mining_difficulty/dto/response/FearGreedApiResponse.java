package com.mining_difficulty.mining_difficulty.dto.response;

import com.mining_difficulty.mining_difficulty.dto.FearGreedDataDto;

import java.util.List;

public class FearGreedApiResponse {
    private List<FearGreedDataDto> data;

    public List<FearGreedDataDto> getData() { return data; }

    public void setData(List<FearGreedDataDto> data) {
        this.data = data;
    }
}
