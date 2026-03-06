package com.mhmd.security_starter.autoconfigure;

import com.mhmd.security_starter.config.SecureProperties;
import com.mhmd.security_starter.config.SecurityConfiguration;
import com.mhmd.security_starter.jwt.JwtAuthenticationFilter;
import com.mhmd.security_starter.jwt.JwtTokenService;
import com.mhmd.security_starter.jwt.TokenService;
import com.mhmd.security_starter.user.DefaultSecureUserDetails;
import com.mhmd.security_starter.user.SecureUserMapper;
import jakarta.annotation.PostConstruct;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;


@AutoConfiguration(before = org.springframework.boot.security.autoconfigure.SecurityAutoConfiguration.class)
@EnableConfigurationProperties(SecureProperties.class)
@Import(SecurityConfiguration.class)
public class SecurityAutoConfiguration {
    @Bean
    @ConditionalOnMissingBean(TokenService.class)
    @ConditionalOnProperty(prefix = "secure", name = {"secret","expiration"})
    public TokenService tokenService(SecureProperties properties){
        return new JwtTokenService(properties);
    }

    @Bean
    @ConditionalOnMissingBean(SecureUserMapper.class)
    public SecureUserMapper secureUserMapper() {
        return new DefaultSecureUserDetails();
    }

    @Bean
    @ConditionalOnMissingBean(JwtAuthenticationFilter.class)
    public JwtAuthenticationFilter jwtAuthenticationFilter(TokenService tokenService, SecureUserMapper secureUserMapper){
        return new JwtAuthenticationFilter(tokenService, secureUserMapper);
    }

    @PostConstruct
    public void testing(){
        System.out.println(">>> custom Security Loaded <<<");
    }
}
