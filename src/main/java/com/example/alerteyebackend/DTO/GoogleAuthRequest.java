package com.example.alerteyebackend.DTO;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class GoogleAuthRequest {
    @NotBlank(message = "Google id token is required")
    private String idToken;

}
