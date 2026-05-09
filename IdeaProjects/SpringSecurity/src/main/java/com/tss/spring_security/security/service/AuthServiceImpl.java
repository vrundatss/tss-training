package com.tss.spring_security.security.service;


import com.tss.spring_security.Dto.UserLoginDto;
import com.tss.spring_security.Dto.UserRegisterDto;
import com.tss.spring_security.Dto.response.UserResponseDto;
import com.tss.spring_security.entity.Role;
import com.tss.spring_security.entity.User;
import com.tss.spring_security.exception.UserApiException;
import com.tss.spring_security.repository.RoleRepo;
import com.tss.spring_security.repository.UserRepo;
import com.tss.spring_security.security.JwtTokenProvider;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService{

    private final AuthenticationManager authenticationManager;
    private final UserRepo userRepo;
    private final RoleRepo roleRepo;
    private final PasswordEncoder passwordEncoder;
    private final JwtTokenProvider tokenProvider;

    @Override
    public UserResponseDto register(UserRegisterDto registerDto){

        if(userRepo.existsByUsername(registerDto.getUsername())) {
            throw new UserApiException("User already exists", HttpStatus.BAD_REQUEST);
        }

        User user = new User();
        user.setUsername(registerDto.getUsername());
        user.setPassword(passwordEncoder.encode(registerDto.getPassword()));

        Role userRole = roleRepo.findByRoleName(registerDto.getRoleName());

        if (userRole == null) {
            throw new UserApiException("Role not found", HttpStatus.BAD_REQUEST);
        }

        user.setRole(userRole);

        user = userRepo.save(user);

        UserResponseDto dto = new UserResponseDto();
        dto.setUserId(user.getUserId());
        dto.setUsername(user.getUsername());

        return dto;
    }

    @Override
    public String login(UserLoginDto loginDto){
        try{
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(loginDto.getUsername() , loginDto.getPassword())
            );

            SecurityContextHolder.getContext().setAuthentication(authentication);

            String token = tokenProvider.generateToken(authentication);

            return  token;
        }catch (BadCredentialsException e){
            throw  new UserApiException("Username and password is incorrect" , HttpStatus.NOT_FOUND);
        }
    }

}
