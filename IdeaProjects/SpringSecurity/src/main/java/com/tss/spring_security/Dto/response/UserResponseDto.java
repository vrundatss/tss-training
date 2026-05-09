package com.tss.spring_security.Dto.response;

import com.tss.spring_security.entity.Role;
import lombok.Data;
import lombok.RequiredArgsConstructor;

@Data
@RequiredArgsConstructor
public class UserResponseDto {

    private Long userId;
    private String username;
    private Role role;

}
