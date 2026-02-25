package com.autobilltracker.security.jwt;

import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Date;

@Component
public class JwtSigner {

    private final SecretKey signingKey;

    public JwtSigner(SecretKey signingKey) {
        this.signingKey = signingKey;
    }

    public String sign(Long userId, String email, String timezone, String role) {
        return Jwts.builder()
                .setSubject(email)
                .claim("userId",userId)
                .claim("role",role)
                .claim("timezone",timezone)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + getExpiryByRole(role)))
                .signWith(signingKey, SignatureAlgorithm.HS256)
                .compact();
    }

    private long getExpiryByRole(String role) {
        return switch(role){
            case "ADMIM" -> 30 * 60 * 1000L;
            case "USER" -> 24 * 60 * 60 * 1000l;
            default -> throw new JwtException("No valid role...");
        };
    }
}
