package com.example.alerteyebackend.Service;

import com.example.alerteyebackend.DTO.SafetyEventResponse;
import com.example.alerteyebackend.DTO.SafetyEventSyncRequest;
import com.example.alerteyebackend.DTO.SafetyStatsResponse;
import com.example.alerteyebackend.Repository.Models.EventType;
import com.example.alerteyebackend.Repository.Models.SafetyEvent;
import com.example.alerteyebackend.Repository.Models.User;
import com.example.alerteyebackend.Repository.SafetyEventRepository;
import com.example.alerteyebackend.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class SafetyEventService {
    private final SafetyEventRepository safetyEventRepository;
    private final UserRepository userRepository;

    @Transactional
    public List<String> syncBatchEvents(String email, List<SafetyEventSyncRequest> requests) {
        User user = findUser(email);
        List<String> syncedIds = new ArrayList<>();

        for (SafetyEventSyncRequest request : requests) {
            Optional<SafetyEvent> existing = safetyEventRepository.findById(request.getId());
            if (existing.isEmpty()) {
                SafetyEvent safetyEvent = SafetyEvent.builder()
                        .id(request.getId())
                        .user(user)
                        .type(request.getType())
                        .severity(request.getSeverity())
                        .timestamp(request.getTimestamp())
                        .latitude(request.getLatitude())
                        .longitude(request.getLongitude())
                        .speedKmh(request.getSpeedKmh())
                        .build();
                safetyEventRepository.save(safetyEvent);
                syncedIds.add(request.getId());
            } else if (existing.get().getUser().getId().equals(user.getId())) {
                // Already synced by this user (idempotent retry)
                syncedIds.add(request.getId());
            }
        }
        return syncedIds;
    }

    @Transactional(readOnly = true)
    public Page<SafetyEventResponse> getUserEvents(String email, int page, int size) {
        User user = findUser(email);
        return safetyEventRepository.findByUserOrderByTimestampDesc(user, PageRequest.of(page, size))
                .map(e -> SafetyEventResponse.builder()
                        .id(e.getId())
                        .type(e.getType())
                        .severity(e.getSeverity())
                        .timestamp(e.getTimestamp())
                        .latitude(e.getLatitude())
                        .longitude(e.getLongitude())
                        .speedKmh(e.getSpeedKmh())
                        .build());
    }

    @Transactional(readOnly = true)
    public SafetyStatsResponse getStats(String email) {
        User user = findUser(email);
        return SafetyStatsResponse.builder()
                .totalEvents(safetyEventRepository.countByUser(user))
                .drowsinessCount(safetyEventRepository.countByUserAndType(user, EventType.DROWSINESS))
                .phoneUseCount(safetyEventRepository.countByUserAndType(user, EventType.PHONE_USE))
                .distractionCount(safetyEventRepository.countByUserAndType(user, EventType.DISTRACTION))
                .yawningCount(safetyEventRepository.countByUserAndType(user, EventType.YAWNING))
                .drinkingCount(safetyEventRepository.countByUserAndType(user, EventType.DRINKING))
                .build();
    }

    private User findUser(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new IllegalStateException("Authenticated user not found"));
    }
}
