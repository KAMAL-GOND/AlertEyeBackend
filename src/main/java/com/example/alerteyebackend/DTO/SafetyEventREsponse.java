package com.example.alerteyebackend.DTO;

import com.example.alerteyebackend.Repository.Models.EventType;
import com.example.alerteyebackend.Repository.Models.Severity;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class SafetyEventREsponse {
    private String id;
    private EventType type;

    private Severity severity;
    private Long timestamp;
    private Double latitude;
    private Double longitude;
    private Float speedKmh;
}
