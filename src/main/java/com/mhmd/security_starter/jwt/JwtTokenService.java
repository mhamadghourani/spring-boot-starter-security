package com.mhmd.security_starter.jwt;

import com.mhmd.security_starter.config.SecureProperties;
import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;

import javax.crypto.SecretKey;
import java.util.Date;

public class JwtTokenService implements TokenService {

    private final SecureProperties secureProperties;
    private final SecretKey key;

    public JwtTokenService(SecureProperties secureProperties) {
        this.secureProperties = secureProperties;
        this.key = Keys.hmacShaKeyFor(secureProperties.getSecret().getBytes());
    }

    @Override
    public String issue(String username, String role) {
        return Jwts.builder()
                .setSubject(username)
                .claim("role", role) // safer than addClaims
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + secureProperties.getExpiration()))
                .signWith(key, SignatureAlgorithm.HS256)
                .compact();
    }

    @Override
    public String extractUsername(String token) {
        return parse(token).getBody().getSubject();
    }

    @Override
    public boolean isValid(String token) {
        try {
            parse(token);
            return true;
        } catch (JwtException ex) {
            return false;
        }
    }

    @Override
    public String extractRole(String token) {
        return parse(token).getBody().get("role", String.class);
    }

    private Jws<Claims> parse(String token) {
        // ✅ Use parserBuilder() for modern JJWT
        return Jwts.parserBuilder()
                .setSigningKey(key)
                .build()
                .parseClaimsJws(token);
    }
}
