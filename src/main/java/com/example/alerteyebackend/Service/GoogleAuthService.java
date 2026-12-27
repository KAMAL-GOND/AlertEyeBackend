package com.example.alerteyebackend.Service;

import com.example.alerteyebackend.DTO.AuthResponse;
import com.example.alerteyebackend.Repository.Models.User;
import com.example.alerteyebackend.Repository.UserRepository;
import com.example.alerteyebackend.Security.JwtService;
import com.google.api.client.googleapis.auth.oauth2.GoogleIdToken;
import com.google.api.client.googleapis.auth.oauth2.GoogleIdTokenVerifier;
import com.google.api.client.googleapis.javanet.GoogleNetHttpTransport;
import com.google.api.client.json.gson.GsonFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collections;

@Service
public class GoogleAuthService {
    private final UserRepository userRepository;
    private final JwtService jwtService;
    private final GoogleIdTokenVerifier googleIdTokenVerifier;

    public GoogleAuthService(
            UserRepository userRepository,
            JwtService jwtService,
            @Value("${google.client-id}") String googleClientId
    ) throws Exception {
        this.userRepository = userRepository;
        this.jwtService = jwtService;
        this.googleIdTokenVerifier = new GoogleIdTokenVerifier.Builder(
                GoogleNetHttpTransport.newTrustedTransport(),
                GsonFactory.getDefaultInstance()
        ).setAudience(Collections.singletonList(googleClientId)).build();
    }

    @Transactional
    public AuthResponse authenticateWithGoogle(String idTokenString) {
        GoogleIdToken idToken;
        try {
            idToken = googleIdTokenVerifier.verify(idTokenString);
        } catch (Exception e) {
            throw new BadCredentialsException("Failed to verify Google ID token", e);
        }
        if (idToken == null) {
            throw new BadCredentialsException("Invalid or expired Google ID token");
        }

        GoogleIdToken.Payload payload = idToken.getPayload();
        if (!Boolean.TRUE.equals(payload.getEmailVerified())) {
            throw new BadCredentialsException("Google email address is not verified");
        }

        String email = payload.getEmail();
        String subId = payload.getSubject();
        String name = (String) payload.get("name");

        User user = userRepository.findByEmail(email)
                .map(existing -> {
                    if (existing.getGoogleSubId() == null) existing.setGoogleSubId(subId);
                    if (name != null) existing.setFullName(name);
                    return existing;
                })
                .orElseGet(() -> userRepository.save(User.builder()
                        .email(email)
                        .googleSubId(subId)
                        .fullName(name)
                        .provider("GOOGLE")
                        .build()));

        String appJwt = jwtService.generateToken(user.getEmail(), user.getId());
        return AuthResponse.builder()
                .accessToken(appJwt)
                .tokenType("Bearer")
                .expiresInMs(jwtService.getExpirationMs())
                .userId(user.getId())
                .email(user.getEmail())
                .fullName(user.getFullName())
                .build();
    }
}
