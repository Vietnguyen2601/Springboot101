package com.example.springboot103.controllers;


import com.example.springboot103.components.JwtTokenProvider;
import com.example.springboot103.dtos.requests.AuthRequest;
import com.example.springboot103.dtos.requests.RefreshTokenRequest;
import com.example.springboot103.dtos.responses.AuthResponse;
import com.example.springboot103.dtos.responses.RefreshTokenResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
@Slf4j
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final JwtTokenProvider jwtTokenProvider;

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody AuthRequest request) {
        log.info("Xac thuc nguoi dung: {}", request.getUsername());
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword())
        );

        log.info("Lay thong tin nguoi dung va role");
        UserDetails userDetails = (UserDetails) authentication.getPrincipal();
        List<String> roles = userDetails.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .toList();

        log.info("Tao JWT tu username va role");
        String token = jwtTokenProvider.generateToken(userDetails.getUsername(), roles);
        return ResponseEntity.ok(new AuthResponse(token));
    }

    @PostMapping("/referesh")
    public ResponseEntity<RefreshTokenResponse> refresh(@Valid @RequestBody RefreshTokenRequest request) {
        String oldToken = request.getToken();
        if (!jwtTokenProvider.validateToken(oldToken)) {
            return ResponseEntity.badRequest().build();
        }

        String username = jwtTokenProvider.getUsername(oldToken);
        List<String> roles = jwtTokenProvider.getRoles(oldToken);
        String newToken = jwtTokenProvider.generateToken(username, roles);
        return ResponseEntity.ok(new RefreshTokenResponse(newToken));

    }
}
