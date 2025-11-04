package com.acme.ecommerce.auth.web;

import com.acme.ecommerce.auth.config.TokenProvider;
import com.acme.ecommerce.auth.web.dto.AuthDtos.LoginRequest;
import com.acme.ecommerce.auth.web.dto.AuthDtos.RegisterRequest;
import com.acme.ecommerce.auth.web.dto.AuthDtos.TokenResponse;
import jakarta.validation.Valid;
import java.util.HashMap;
import java.util.Map;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.concurrent.ConcurrentHashMap;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final PasswordEncoder passwordEncoder;

    private final Map<String, String> users = new ConcurrentHashMap<>(); // email -> hash
    private final Map<String, String> roles = new ConcurrentHashMap<>(); // email -> role

    public AuthController(PasswordEncoder passwordEncoder) {
        this.passwordEncoder = passwordEncoder;
    }

    @PostMapping("/register")
    public ResponseEntity<Void> register(@Valid @RequestBody RegisterRequest request) {
        String hash = passwordEncoder.encode(request.password());
        users.put(request.email(), hash);
        roles.put(request.email(), request.role() == null ? "USER" : request.role());
        return ResponseEntity.ok().build();
    }

    @PostMapping("/login")
    public ResponseEntity<TokenResponse> login(@Valid @RequestBody LoginRequest request) {
        String hash = users.get(request.email());
        if (hash == null || !passwordEncoder.matches(request.password(), hash)) {
            return ResponseEntity.status(401).build();
        }
        String role = roles.getOrDefault(request.email(), "USER");
        Map<String, Object> claims = new HashMap<>();
        claims.put("role", role);
        String access = TokenProvider.INSTANCE.createAccessToken(request.email(), claims);
        String refresh = TokenProvider.INSTANCE.createRefreshToken(request.email(), claims);
        return ResponseEntity.ok(new TokenResponse(access, refresh));
    }

    @PostMapping("/refresh")
    public ResponseEntity<TokenResponse> refresh(@RequestBody Map<String, String> body) {
        String refresh = body.get("refreshToken");
        try {
            var claims = TokenProvider.INSTANCE.parse(refresh);
            Map<String, Object> newClaims = new HashMap<>();
            newClaims.put("role", claims.get("role", String.class));
            String access = TokenProvider.INSTANCE.createAccessToken(claims.getSubject(), newClaims);
            String newRefresh = TokenProvider.INSTANCE.createRefreshToken(claims.getSubject(), newClaims);
            return ResponseEntity.ok(new TokenResponse(access, newRefresh));
        } catch (Exception e) {
            return ResponseEntity.status(401).build();
        }
    }
}


