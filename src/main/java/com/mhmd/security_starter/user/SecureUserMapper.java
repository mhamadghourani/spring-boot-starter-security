package com.mhmd.security_starter.user;

public interface SecureUserMapper {
    SecureUserDetails map(String username, String role);
}
