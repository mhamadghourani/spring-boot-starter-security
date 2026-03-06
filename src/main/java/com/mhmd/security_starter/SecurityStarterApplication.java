package com.mhmd.security_starter;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.security.autoconfigure.UserDetailsServiceAutoConfiguration;

@SpringBootApplication(exclude = {UserDetailsServiceAutoConfiguration.class})
public class SecurityStarterApplication {

	public static void main(String[] args) {

		SpringApplication.run(SecurityStarterApplication.class, args);
		System.out.println("Starter-security: hello its Mhmd");
	}

}
