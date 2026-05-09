package com.tss.spring_security.security.service;

import com.tss.spring_security.Dto.UserLoginDto;
import com.tss.spring_security.Dto.UserRegisterDto;
import com.tss.spring_security.Dto.response.UserResponseDto;

public interface AuthService {
    UserResponseDto register(UserRegisterDto registerDto);

    String login(UserLoginDto loginDto);
}
