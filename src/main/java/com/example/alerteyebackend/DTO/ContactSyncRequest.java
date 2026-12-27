package com.example.alerteyebackend.DTO;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ContactSyncRequest {
    @NotBlank
    private String id;
    @NotBlank private String name;
    @NotBlank private String phoneNumber;
}

//@Data
//@Builder
//public class ContactResponse {
//    private String id;
//    private String name;
//    private String phoneNumber;
//}