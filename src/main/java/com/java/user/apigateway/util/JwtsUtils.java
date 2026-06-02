package com.java.user.apigateway.util;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;
import java.security.Key;

@Component
public class JwtsUtils {

    @Value("${jwt.secret}")
    private String secret;

//    public String createToken(){
//        String token = Jwts.builder()
//                .setSubject("Asim")
//                .claim("role", "USER")
//                .signWith(Keys.hmacShaKeyFor(secret.getBytes()))
//                .compact();
//        return token;
//    }


    public Claims extractAllClaims(String token) {
        System.out.println("secret "+secret);
        Key key = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));

        return Jwts.parser()
                .setSigningKey(key)
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

    public String extractUsername(String token) {
        return extractAllClaims(token).getSubject();
    }

    public String extractRole(String token) {
        return extractAllClaims(token).get("role", String.class);
    }
}
