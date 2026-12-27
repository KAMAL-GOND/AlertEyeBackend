package com.example.alerteyebackend.DTO;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ContactResponse {
    private String id;
    private String name;
    private String phoneNumber;
}