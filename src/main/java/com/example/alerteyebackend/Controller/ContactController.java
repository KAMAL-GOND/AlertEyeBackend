package com.example.alerteyebackend.Controller;

import com.example.alerteyebackend.DTO.ContactResponse;
import com.example.alerteyebackend.DTO.ContactSyncRequest;
import com.example.alerteyebackend.Service.ContactService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/contacts")
@RequiredArgsConstructor
public class ContactController {
    private final ContactService contactService;

    @GetMapping
    public ResponseEntity<List<ContactResponse>> getContacts(@AuthenticationPrincipal String email) {
        return ResponseEntity.ok(contactService.getContacts(email));
    }

    @PostMapping("/batch")
    public ResponseEntity<List<String>> syncBatch(
            @AuthenticationPrincipal String email,
            @Valid @RequestBody List<ContactSyncRequest> requests) {
        return ResponseEntity.ok(contactService.syncBatchContacts(email, requests));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteContact(
            @AuthenticationPrincipal String email,
            @PathVariable String id) {
        contactService.deleteContact(email, id);
        return ResponseEntity.noContent().build();
    }
}
