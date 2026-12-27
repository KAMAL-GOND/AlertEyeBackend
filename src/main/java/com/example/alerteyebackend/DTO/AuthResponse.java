package com.example.alerteyebackend.DTO;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
@AllArgsConstructor
public class AuthResponse {
    private String acesstoken;
    private String TokenType;
    private long ExpiresIn;
    private String userId;
    private String email;
    private String fullName;

}
