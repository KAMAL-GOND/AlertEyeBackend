package com.example.alerteyebackend.DTO;

import com.example.alerteyebackend.Repository.Models.EventType;
import com.example.alerteyebackend.Repository.Models.Severity;
import lombok.Data;

@Data
public class SafetyEventSyncRequest {
    private String Id;
    private EventType type;
    private Severity severity;
    private Long timestamp;
    private double latitude;
    private double longitude;
    private Float speed;
}
