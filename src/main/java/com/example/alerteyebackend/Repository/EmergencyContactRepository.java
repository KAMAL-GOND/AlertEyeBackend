package com.example.alerteyebackend.Repository;

import com.example.alerteyebackend.Repository.Models.EmergencyContact;
import com.example.alerteyebackend.Repository.Models.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface EmergencyContactRepository extends JpaRepository<EmergencyContact, String> {
    List<EmergencyContact> findByUserOrderByNameAsc(User user);
    Optional<EmergencyContact> findByIdAndUser(String id,User user );

}
