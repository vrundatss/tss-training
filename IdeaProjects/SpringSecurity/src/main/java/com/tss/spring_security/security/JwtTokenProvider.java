package com.tss.spring_security.security;

import java.util.*;

import com.tss.spring_security.exception.UserApiException;
import io.jsonwebtoken.*;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;

@Component
public class JwtTokenProvider {

    @Value("${app-jwt-secret}")
    private String jwtSecret;

    @Value("${app-jwt-expiration-milliseconds}")
    private long jwtExpirationDate;

    public String generateToken(Authentication authentication){
        String username = authentication.getName();
        Date currentDate = new Date();
        Date expireDate = new Date(currentDate.getTime() + jwtExpirationDate);


        String token = Jwts.builder().claims()
                .subject(username)
                .issuedAt(currentDate)
                .expiration(expireDate)
                .and()
                .signWith(key())
                .claim("role",
                        authentication.getAuthorities()
                                .stream()
                                .map(GrantedAuthority::getAuthority)
                                .toList())
                                .compact();

        return token;
    }

    private SecretKey key() {
        return Keys.hmacShaKeyFor(Decoders.BASE64.decode(jwtSecret));
        // returns Keys.hmacShaKeyFor(jwtSecret.getBytes());
    }


    public boolean validateToken(String token){
        try{
            Jwts.parser()
                    .verifyWith(key())
                    .build()
                    .parseSignedClaims(token);
            return true;
        }catch(MalformedJwtException exception){
            throw new UserApiException("Invalid JWT Token" , HttpStatus.BAD_REQUEST);
        }catch(ExpiredJwtException exception){
            throw new UserApiException("Expired JWT Token" ,HttpStatus.BAD_REQUEST);
        }catch(UnsupportedJwtException exception){
            throw new UserApiException("Unsupported JWT Token" ,HttpStatus.BAD_REQUEST);
        }catch(IllegalArgumentException exception){
            throw new UserApiException("JWT claims string is empty" , HttpStatus.BAD_REQUEST);
        }catch(Exception exception){
            throw new UserApiException("Invalid Credentials" , HttpStatus.BAD_REQUEST);
        }
    }

    public String getUsername(String token){
        Claims claims = Jwts.parser()
                .verifyWith(key())
                .build()
                .parseSignedClaims(token)
                .getPayload();

        String username = claims.getSubject();
        return username;
    }


}
