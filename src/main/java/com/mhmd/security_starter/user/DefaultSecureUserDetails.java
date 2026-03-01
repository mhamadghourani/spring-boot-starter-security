package com.mhmd.security_starter.user;

import org.springframework.security.core.authority.SimpleGrantedAuthority;

import java.util.Collections;


public class DefaultSecureUserDetails implements SecureUserMapper {

    @Override
    public SecureUserDetails map(String username, String role) {
        return new SecureUserDetails(
                username,
                Collections.singletonList(
                        new SimpleGrantedAuthority("ROLE_" + role)
                )
        );
    }
}
