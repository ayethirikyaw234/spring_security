package com.java.spring.security.service2;

import com.java.spring.security.dto.UserDto;

public interface AuthService {

	public void register(UserDto userDto) throws Exception;
	public String login(UserDto userDto);
}
