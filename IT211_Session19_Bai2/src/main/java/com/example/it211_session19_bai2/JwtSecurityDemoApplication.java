package com.example.it211_session19_bai2;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

import javax.crypto.SecretKey;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Date;

public class JwtSecurityDemoApplication {
    public static void main(String[] args) {
        SecureTokenService service = new SecureTokenService();
        System.out.println("===== TẠO TOKEN HỢP LỆ =====");
        String validToken = service.generateAccessToken("alice");
        System.out.println("Token:");
        System.out.println(validToken);
        System.out.println("Valid = " + service.validateToken(validToken));
        System.out.println("Subject = " + service.getClaims(validToken).getSubject());
        System.out.println("\n===== GIẢ LẬP ATTACKER =====");
        String attackerSecret = "AttackerSecretKey12345678901234567890";
        SecretKey attackerKey = Keys.hmacShaKeyFor(attackerSecret.getBytes());
        String forgedToken = Jwts.builder()
                .subject("admin")
                .issuedAt(new Date())
                .expiration(Date.from(Instant.now().plus(15, ChronoUnit.MINUTES)))
                        .signWith(attackerKey)
                        .compact();

        System.out.println("Forged Token:");
        System.out.println(forgedToken);
        System.out.println("Validation Result = " + service.validateToken(forgedToken));
        System.out.println("\n===== THÔNG TIN HẾT HẠN =====");
        System.out.println("Access Token sống " + service.getExpirationMinutes() + " phút");
        System.out.println("Token sẽ hết hạn sau 15 phút.");
        System.out.println("Để test thực tế có thể:");
        System.out.println("Thread.sleep(15 * 60 * 1000L);");
        System.out.println("Sau đó validate lại token.");
    }
}