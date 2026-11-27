package com.java.spring.security.filter;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class SecurityUtil {

    private final JwtAuthFilter jwtAuthFilter;

	@Autowired
	PasswordEncoder encoder;

    SecurityUtil(JwtAuthFilter jwtAuthFilter) {
        this.jwtAuthFilter = jwtAuthFilter;
    }
	
	public String getHash(String plainPassword) {
		return this.encoder.encode(plainPassword);
	}
}
