package com.example.alerteyebackend.Controller;


import com.example.alerteyebackend.DTO.SafetyEventREsponse;
import com.example.alerteyebackend.DTO.SafetyEventSyncRequest;
import com.example.alerteyebackend.DTO.SafetyStatsResponse;
import com.example.alerteyebackend.Service.SafetyEventService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/api/v1/events")
public class SafetyEventsController {
    private final SafetyEventService safetyEventService;
    @PostMapping("/batch")
    public ResponseEntity<List<String>> syncBatch(@AuthenticationPrincipal String email , @Valid @RequestBody List<SafetyEventSyncRequest> safetyEventSyncRequest){
        return ResponseEntity.ok(safetyEventService.syncBatchEvent(email , safetyEventSyncRequest));
    }
    @GetMapping
    public ResponseEntity<Page<SafetyEventREsponse>> getEvents(
            @AuthenticationPrincipal String email,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        return ResponseEntity.ok(safetyEventService.getUserEvents(email, page, size));
    }
    @GetMapping("/stats")
    public ResponseEntity<SafetyStatsResponse> getStats(@AuthenticationPrincipal String email) {
        return ResponseEntity.ok(safetyEventService.getStats(email));
    }
}
