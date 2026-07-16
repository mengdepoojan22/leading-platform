package com.lending.lending_platform.service;

import com.lending.lending_platform.entity.RefreshToken;
import com.lending.lending_platform.entity.User;
import com.lending.lending_platform.repository.RefreshTokenRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class RefreshTokenService {

    private final RefreshTokenRepository
            refreshTokenRepository;

    public RefreshToken createRefreshToken(
            User user
    ) {

        refreshTokenRepository.deleteByUser(user);

        RefreshToken token =
                RefreshToken.builder()
                        .token(
                                UUID.randomUUID()
                                        .toString()
                        )
                        .expiryDate(
                                LocalDateTime.now()
                                        .plusDays(7)
                        )
                        .user(user)
                        .build();

        return refreshTokenRepository.save(
                token
        );
    }

    public RefreshToken verifyExpiration(
            RefreshToken token
    ) {

        if(token.getExpiryDate()
                .isBefore(
                        LocalDateTime.now()
                )) {

            refreshTokenRepository.delete(token);

            throw new RuntimeException(
                    "Refresh Token Expired"
            );
        }

        return token;
    }

    public void deleteByUser(
            User user
    ) {
        refreshTokenRepository
                .deleteByUser(user);
    }

}
