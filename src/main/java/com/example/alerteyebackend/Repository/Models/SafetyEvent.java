package com.example.alerteyebackend.Repository.Models;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(
        name = "safety_events",
        indexes = {
                @Index(
                        name = "index_event_user",
                        columnList = "user_id, timestamp DESC"
                )
        }
)
public class SafetyEvent {
    @Id
    @Column(length = 36, nullable = false, updatable = false)
    private String id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private EventType type;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private Severity severity;

    @Column(nullable = false)
    private Long timestamp; // Epoch millis from device

    private Double latitude;
    private Double longitude;
    private Float speedKmh;
}
