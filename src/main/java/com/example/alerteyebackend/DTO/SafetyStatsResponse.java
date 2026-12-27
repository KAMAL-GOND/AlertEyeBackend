package com.example.alerteyebackend.DTO;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class SafetyStatsResponse {
    private long totalEvents;
    private long drowsinessCount;
    private long phoneUseCount;
    private long distractionCount;
    private long yawningCount;
    private long drinkingCount;
}