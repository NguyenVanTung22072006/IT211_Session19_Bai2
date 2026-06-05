package com.example.it211_session19_bai2;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

import javax.crypto.SecretKey;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Date;

public class SecureTokenService {
    private static final long ACCESS_TOKEN_EXPIRATION_MINUTES = 15;
    private SecretKey getSigningKey() {
        String secret = System.getenv("JWT_SECRET_KEY");
        if (secret == null || secret.length() < 32) {
            throw new RuntimeException("JWT_SECRET_KEY phải tồn tại và >= 32 ký tự");
        }
        return Keys.hmacShaKeyFor(secret.getBytes());
    }

    public String generateAccessToken(String username) {
        Instant now = Instant.now();
        Instant expiry = now.plus(
                ACCESS_TOKEN_EXPIRATION_MINUTES,
                ChronoUnit.MINUTES
        );

        return Jwts.builder()
                .subject(username)
                .issuedAt(Date.from(now))
                .expiration(Date.from(expiry))
                .signWith(getSigningKey())
                .compact();
    }

    public boolean validateToken(String token) {
        try {
            Jwts.parser()
                    .verifyWith(getSigningKey())
                    .build()
                    .parseSignedClaims(token);
            return true;
        } catch (Exception e) {
            System.out.println("Token validation failed: " + e.getMessage());
            return false;
        }
    }

    public Claims getClaims(String token) {
        return Jwts.parser()
                .verifyWith(getSigningKey())
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

    public long getExpirationMinutes() {
        return ACCESS_TOKEN_EXPIRATION_MINUTES;
    }
}