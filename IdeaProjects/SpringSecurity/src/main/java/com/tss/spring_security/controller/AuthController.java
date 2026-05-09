package com.tss.spring_security.controller;

import com.tss.spring_security.Dto.UserLoginDto;
import com.tss.spring_security.Dto.UserRegisterDto;
import com.tss.spring_security.Dto.response.UserResponseDto;
import com.tss.spring_security.security.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<UserResponseDto> register(@RequestBody UserRegisterDto userRegisterDto){

        return ResponseEntity.ok(authService.register(userRegisterDto));

    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody UserLoginDto loginDto){
        return  ResponseEntity.ok(authService.login(loginDto));
    }


}
