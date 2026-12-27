package com.example.alerteyebackend.Controller;

import com.example.alerteyebackend.DTO.AuthResponse;
import com.example.alerteyebackend.DTO.GoogleAuthRequest;
import com.example.alerteyebackend.Service.GoogleAuthService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@AllArgsConstructor
@RequestMapping("/api/v1/auth")
public class AuthController {
    private final GoogleAuthService googleAuthService;
    @PostMapping("/google")
    public ResponseEntity<AuthResponse> loginWithgoogle(@Valid @RequestBody GoogleAuthRequest googleAuthRequest){
        return ResponseEntity.ok(googleAuthService.authenticateWithGoogle(googleAuthRequest.getIdToken()));

    }

}
