package com.example.security;


import java.util.Date;

import org.springframework.security.config.annotation.rsocket.RSocketSecurity.JwtSpec;
import org.springframework.stereotype.Component;

import com.example.Enum.Role;

import java.util.Date;
import java.util.jar.JarException;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.SignatureAlgorithm;

import org.springframework.stereotype.Component;
import io.jsonwebtoken.*;



@Component
public class JWTUtil {
	private static final String SECRET_KEY="zidio_secret_key";
	


    public String generateToken(String email, Role role) {
        return Jwts.builder()
                .setSubject(email)
                .claim("role", role)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + 36000))
                .signWith(SignatureAlgorithm.HS256, SECRET_KEY)
                .compact();
    }
	
    public String extractUsername(String token) {
        return getClaims(token).getSubject();
    }
    public Claims getClaims(String token) {
    	return 
    	Jwts.parser()
        .setSigningKey(SECRET_KEY)
        .parseClaimsJws(token)
        .getBody();
    }


	}

	

