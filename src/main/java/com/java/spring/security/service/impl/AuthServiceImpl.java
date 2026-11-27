package com.java.spring.security.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.stereotype.Service;

import com.java.spring.security.dao.UserRepository;
import com.java.spring.security.dto.UserDto;
import com.java.spring.security.entity.Role;
import com.java.spring.security.entity.User;
import com.java.spring.security.filter.JwtAuthFilter;
import com.java.spring.security.filter.JwtService;
import com.java.spring.security.filter.SecurityUtil;
import com.java.spring.security.service2.AuthService;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class AuthServiceImpl implements AuthService{

    private final JwtAuthFilter jwtAuthFilter;

	@Autowired
	SecurityUtil securityUtil;
	
	@Autowired
	UserRepository userRepository;
	
	@Autowired
	AuthenticationManager authenticationManager;
	
	@Autowired
	JwtService jwtService;

    AuthServiceImpl(JwtAuthFilter jwtAuthFilter) {
        this.jwtAuthFilter = jwtAuthFilter;
    }
	
	@Override
	public void register(UserDto userDto) throws Exception {
		
		User existingUser=this.userRepository.findByUsername(userDto.getUsername());
		
		if(existingUser!=null) {
			throw new Exception("user already exists");
		}
		else {
			User user=new User();
			user.setUsername(userDto.getUsername());
			user.setPassword(securityUtil.getHash(userDto.getPassword()));
			
			Role role1=new Role();
			role1.setRole("ROLE_USER");
			user.getRoles().add(role1);
			
			this.userRepository.save(user);
			
			userDto.setPassword(user.getPassword());
		}
		
	}

	@Override
	public String login(UserDto userDto) {
		
		log.info("Login attemp "+userDto.getUsername());
		authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(userDto.getUsername(), userDto.getPassword()));
		log.info("login ok"+ userDto.getUsername());
		User user=userRepository.findByUsername(userDto.getUsername());
		return jwtService.generateToken(user);
	}

}
