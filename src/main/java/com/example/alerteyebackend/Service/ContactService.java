package com.example.alerteyebackend.Service;

import com.example.alerteyebackend.DTO.ContactResponse;
import com.example.alerteyebackend.DTO.ContactSyncRequest;
import com.example.alerteyebackend.Repository.EmergencyContactRepository;
import com.example.alerteyebackend.Repository.Models.EmergencyContact;
import com.example.alerteyebackend.Repository.Models.User;
import com.example.alerteyebackend.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ContactService {
    private final EmergencyContactRepository contactRepository;
    private final UserRepository userRepository;

    @Transactional(readOnly = true)
    public List<ContactResponse> getContacts(String email) {
        User user = findUser(email);
        return contactRepository.findByUserOrderByNameAsc(user).stream()
                .map(c -> ContactResponse.builder()
                        .id(c.getId())
                        .name(c.getName())
                        .phoneNumber(c.getPhoneNumber())
                        .build())
                .toList();
    }

    @Transactional
    public List<String> syncBatchContacts(String email, List<ContactSyncRequest> requests) {
        User user = findUser(email);
        List<String> syncedIds = new ArrayList<>();
        for (ContactSyncRequest req : requests) {
            EmergencyContact contact = contactRepository.findByIdAndUser(req.getId(), user)
                    .orElseGet(() -> EmergencyContact.builder()
                            .id(req.getId())
                            .user(user)
                            .build());
            contact.setName(req.getName());
            contact.setPhoneNumber(req.getPhoneNumber());
            contactRepository.save(contact);
            syncedIds.add(req.getId());
        }
        return syncedIds;
    }

    @Transactional
    public void deleteContact(String email, String contactId) {
        User user = findUser(email);
        EmergencyContact contact = contactRepository.findByIdAndUser(contactId, user)
                .orElseThrow(() -> new IllegalArgumentException("Contact not found"));
        contactRepository.delete(contact);
    }

    private User findUser(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new IllegalStateException("Authenticated user not found"));
    }
}
