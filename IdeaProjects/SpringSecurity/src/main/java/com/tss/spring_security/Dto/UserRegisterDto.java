package com.tss.spring_security.Dto;

import com.tss.spring_security.entity.Role;
import lombok.Data;
import lombok.RequiredArgsConstructor;

@Data
@RequiredArgsConstructor
public class UserRegisterDto {

    private String username;
    private String password;
    private String roleName;

}
