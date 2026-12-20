package com.parkingsystem.security.jwt;

import com.parkingsystem.security.config.JwtProperties;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtParser;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.time.Instant;
import java.util.Date;
import java.util.UUID;

@Service
public class JwtService {
    private final SecretKey signingKey;
    private final JwtProperties jwtProperties;
    private final JwtParser jwtParser;
    public JwtService(JwtProperties properties) {
        byte[] keyBytes = Decoders.BASE64.decode(properties.secret());
        this.signingKey = Keys.hmacShaKeyFor(keyBytes);
        this.jwtProperties = properties;
        this.jwtParser = Jwts.parser()
                .verifyWith(signingKey)
                .requireIssuer(properties.issuer())
                .build();
    }

    public String generateAccessToken(Long accountId) {
        Instant now = Instant.now();

        return Jwts.builder()
                .subject(accountId.toString())
                .issuer(jwtProperties.issuer())
                .id(UUID.randomUUID().toString())
                .issuedAt(Date.from(now))
                .expiration(Date.from(now.plusMillis(jwtProperties.accessTokenExpiration())))
                .signWith(signingKey, Jwts.SIG.HS256)
                .compact();
    }
    public Claims parseClaims(String token) {
        return jwtParser
                .parseSignedClaims(token)
                .getPayload();
    }
    public long getAccessTokenExpiresIn() {
        return jwtProperties.accessTokenExpiration() / 1000;
    }



}
