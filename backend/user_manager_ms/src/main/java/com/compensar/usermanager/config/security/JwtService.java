package com.compensar.usermanager.config.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.Date;
import javax.crypto.SecretKey;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class JwtService {

    private final SecretKey secret_key;
    private final long expiration_minutes;

    public JwtService(
            @Value("${security.jwt.secret}") String secret,
            @Value("${security.jwt.expiration-minutes}") long expiration_minutes) {
        this.secret_key = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
        this.expiration_minutes = expiration_minutes;
    }

    public String generate_token(String username, Integer user_document) {
        Instant now = Instant.now();
        Instant expires_at = now.plusSeconds(expiration_minutes * 60);
        return Jwts.builder()
                .subject(username)
                .claim("user_document", user_document)
                .issuedAt(Date.from(now))
                .expiration(Date.from(expires_at))
                .signWith(secret_key)
                .compact();
    }

    public Claims validate_token(String token) {
        return Jwts.parser()
                .verifyWith(secret_key)
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

    public long expiration_minutes() {
        return expiration_minutes;
    }
}
