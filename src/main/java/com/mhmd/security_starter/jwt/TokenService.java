package com.mhmd.security_starter.jwt;

public interface TokenService{
    String issue(String username, String role);
    String extractUsername(String token);
    boolean isValid(String token);
    String extractRole(String token);
}
