package com.mhmd.security_starter.jwt;

import com.mhmd.security_starter.user.SecureUserDetails;
import com.mhmd.security_starter.user.SecureUserMapper;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private final TokenService tokenService;
    private final SecureUserMapper mapper;

    public JwtAuthenticationFilter(TokenService tokenService, SecureUserMapper mapper){
        this.mapper = mapper;
        this.tokenService = tokenService;
    }

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain
    ) throws ServletException, IOException {
        String authHeader = request.getHeader("Authorization");

        if(authHeader != null && authHeader.toLowerCase().startsWith("bearer ")){
            String token = authHeader.substring(7);

            if(tokenService.isValid(token)){
                String username = tokenService.extractUsername(token);
                String role = tokenService.extractRole(token);
                SecureUserDetails userDetails = mapper.map(username, role);

                UsernamePasswordAuthenticationToken auth =
                        new UsernamePasswordAuthenticationToken(
                                username,
                                null,
                                userDetails.getAuthorities());
                SecurityContextHolder.getContext().setAuthentication(auth);
            }
        }
        filterChain.doFilter(request,response);
    }
}
