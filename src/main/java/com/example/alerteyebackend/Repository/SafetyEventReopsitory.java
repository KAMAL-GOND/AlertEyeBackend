package com.example.alerteyebackend.Repository;

import com.example.alerteyebackend.Repository.Models.EventType;
import com.example.alerteyebackend.Repository.Models.SafetyEvent;
import com.example.alerteyebackend.Repository.Models.User;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;



public interface SafetyEventReopsitory extends JpaRepository<SafetyEvent, String> {
    long countByUser(User user);
    long countByUserAndType(User user, EventType type);
    static Page<SafetyEvent> findByUserOrderByTimestampDesc(User user, Pageable pageable);

}
