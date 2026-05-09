package com.tss.spring_security.Dto;

import lombok.Data;
import lombok.RequiredArgsConstructor;

@Data
@RequiredArgsConstructor
public class UserLoginDto {
    private String username;
    private String password;
}
