package com.example.alerteyebackend.DTO;

import com.example.alerteyebackend.Repository.Models.EventType;
import com.example.alerteyebackend.Repository.Models.Severity;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class SafetyEventSyncRequest {
    @NotBlank(message = "Event id is required")
    private String id;

    @NotNull(message = "Event type is required")
    private EventType type;

    @NotNull(message = "Severity is required")
    private Severity severity;

    @NotNull(message = "Timestamp is required")
    private Long timestamp;

    private Double latitude;
    private Double longitude;
    private Float speedKmh;
}
