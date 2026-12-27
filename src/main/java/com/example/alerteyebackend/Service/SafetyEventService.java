package com.example.alerteyebackend.Service;

import com.example.alerteyebackend.DTO.SafetyEventREsponse;
import com.example.alerteyebackend.DTO.SafetyEventSyncRequest;
import com.example.alerteyebackend.DTO.SafetyStatsResponse;
import com.example.alerteyebackend.Repository.Models.EventType;
import com.example.alerteyebackend.Repository.Models.SafetyEvent;
import com.example.alerteyebackend.Repository.Models.User;
import com.example.alerteyebackend.Repository.SafetyEventReopsitory;
import com.example.alerteyebackend.Repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class SafetyEventService {
    private SafetyEventReopsitory safetyEventReopsitory;
    private UserRepository userRepository;

    @Transactional
    public List<String> syncBatchEvent(String email, List<SafetyEventSyncRequest> requests) {
        User user = findUser(email);
        List<String> syncedIds = new ArrayList<>();
        for (SafetyEventSyncRequest request : requests) {
            if (!safetyEventReopsitory.existsById(request.getId())) {
                SafetyEvent safetyEvent = SafetyEvent.builder().id(request.getId()).user(user).type(request.getType()).severity(request.getSeverity()).
                        timestamp(request.getTimestamp()).latitude(request.getLatitude()).longitude(request.getLongitude()).speedKmh(request.getSpeed()).build();
                safetyEventReopsitory.save(safetyEvent);
            }
            syncedIds.add(request.getId());
        }
        return syncedIds;

    }

    @Transactional
    public Page<SafetyEventREsponse> getUserEvents(String email, int page, int size) {
        User user = findUser(email);
        return SafetyEventReopsitory.findByUserOrderByTimestampDesc(user, PageRequest.of(page, size))
                .map(e -> SafetyEventREsponse.builder()
                        .id(e.getId())
                        .type(e.getType())
                        .severity(e.getSeverity())
                        .timestamp(e.getTimestamp())
                        .latitude(e.getLatitude())
                        .longitude(e.getLongitude())
                        .speedKmh(e.getSpeedKmh())
                        .build());
    }
    @Transactional
    public SafetyStatsResponse getStats(String email) {
        User user = findUser(email);
        return SafetyStatsResponse.builder()
                .totalEvents(safetyEventReopsitory.countByUser(user))
                .drowsinessCount(safetyEventReopsitory.countByUserAndType(user, EventType.DROWSINESS))
                .phoneUseCount(safetyEventReopsitory.countByUserAndType(user, EventType.PHONE_USE))
                .distractionCount(safetyEventReopsitory.countByUserAndType(user, EventType.DISTRACTION))
                .yawningCount(safetyEventReopsitory.countByUserAndType(user, EventType.YAWNING))
                .drinkingCount(safetyEventReopsitory.countByUserAndType(user, EventType.DRINKING))
                .build();
    }
    private User findUser(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new IllegalStateException("Authenticated user not found"));
    }
}