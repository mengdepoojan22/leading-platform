package com.lending.lending_platform.security;

import com.lending.lending_platform.dto.request.LoginRequest;
import com.lending.lending_platform.dto.request.RegisterRequest;
import com.lending.lending_platform.dto.response.ApiResponse;
import com.lending.lending_platform.dto.response.AuthResponse;
import com.lending.lending_platform.dto.response.LoginResponse;
import com.lending.lending_platform.entity.RefreshToken;
import com.lending.lending_platform.entity.Role;
import com.lending.lending_platform.entity.User;
import com.lending.lending_platform.exception.UserAlreadyExistsException;
import com.lending.lending_platform.repository.RoleRepository;
import com.lending.lending_platform.repository.UserRepository;
import com.lending.lending_platform.service.RefreshTokenService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;

    private final RoleRepository roleRepository;

    private final PasswordEncoder passwordEncoder;

    private final JwtUtil jwtUtil;

    private final RefreshTokenService refreshTokenService;

    public ResponseEntity<ApiResponse> register(RegisterRequest request){

        if(userRepository.findByEmail(
                request.getEmail()
        ).isPresent()){

            throw new UserAlreadyExistsException(
                    "User already exists"
            );
        }

        Role role =
                roleRepository.findByName(
                        "ROLE_USER"
                ).orElseThrow();

        User user = new User();

        user.setFullName(
                request.getFullName()
        );

        user.setEmail(
                request.getEmail()
        );

        user.setPassword(
                passwordEncoder.encode(
                        request.getPassword()
                )
        );

        user.setRoles(Set.of(role));

        userRepository.save(user);

        return  ResponseEntity.ok(
                ApiResponse.builder()
                        .success(true)
                        .message("User Registered Successfully")
                        .timestamp(LocalDateTime.now())
                        .build()
        );
    }

    public LoginResponse login(
            LoginRequest request
    ){

        User user =
                userRepository.findByEmail(
                        request.getEmail()
                ).orElseThrow();

        if(!passwordEncoder.matches(
                request.getPassword(),
                user.getPassword()
        )){
            throw new RuntimeException(
                    "Invalid Credentials"
            );
        }

        String accessToken =
                jwtUtil.generateToken(
                        user.getEmail()
                );

        RefreshToken refreshToken =
                refreshTokenService
                        .createRefreshToken(
                                user
                        );

        return LoginResponse.builder()
                .accessToken(accessToken)
                .refreshToken(
                        refreshToken.getToken()
                )
                .build();
    }



}
