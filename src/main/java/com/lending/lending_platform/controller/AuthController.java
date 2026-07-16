package com.lending.lending_platform.controller;

import com.lending.lending_platform.dto.request.LoginRequest;
import com.lending.lending_platform.dto.request.LogoutRequest;
import com.lending.lending_platform.dto.request.RefreshTokenRequest;
import com.lending.lending_platform.dto.request.RegisterRequest;
import com.lending.lending_platform.dto.response.ApiResponse;
import com.lending.lending_platform.dto.response.AuthResponse;
import com.lending.lending_platform.dto.response.LoginResponse;
import com.lending.lending_platform.entity.RefreshToken;
import com.lending.lending_platform.entity.User;
import com.lending.lending_platform.repository.RefreshTokenRepository;
import com.lending.lending_platform.repository.UserRepository;
import com.lending.lending_platform.security.AuthService;
import com.lending.lending_platform.security.JwtUtil;
import com.lending.lending_platform.service.RefreshTokenService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    private final RefreshTokenRepository refreshTokenRepository;

    private final RefreshTokenService refreshTokenService;

    private final UserRepository userRepository;

    @PostMapping("/register")
    public ResponseEntity<?> register(@Valid
            @RequestBody RegisterRequest request
    ){

        return ResponseEntity.ok(
                authService.register(request)
        );
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(
            @RequestBody LoginRequest request
    ){

        return ResponseEntity.ok(
                authService.login(request)
        );
    }

    @PostMapping("/refresh")
    public ResponseEntity<?> refreshToken(@RequestBody RefreshTokenRequest request) {

        RefreshToken refreshToken =
                refreshTokenRepository
                        .findByToken(
                                request.getRefreshToken()
                        )
                        .orElseThrow(
                                () -> new RuntimeException(
                                        "Refresh Token Not Found"
                                )
                        );

        refreshTokenService
                .verifyExpiration(
                        refreshToken
                );

        String accessToken =
                JwtUtil.generateToken(refreshToken.getUser().getEmail());

        return ResponseEntity.ok(
                LoginResponse.builder()
                        .accessToken(accessToken)
                        .refreshToken(
                                refreshToken.getToken()
                        )
                        .build()
        );
    }

    @PostMapping("/logout")
    public ResponseEntity<?> logout(
            @RequestBody
            LogoutRequest request
    ) {

        User user =
                userRepository
                        .findByEmail(
                                request.getEmail()
                        )
                        .orElseThrow(
                                () -> new RuntimeException(
                                        "User Not Found"
                                )
                        );

        refreshTokenService
                .deleteByUser(user);

        return ResponseEntity.ok(
                "Logged Out Successfully"
        );
    }
}
