package com.autobilltracker.security.jwt;

import io.jsonwebtoken.Claims;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;

@Service
public class JwtServiceImpl implements  JwtService{

    private final JwtSigner signer;
    private final JwtValidator validator;

    public JwtServiceImpl(JwtSigner signer, JwtValidator validator) {
        this.signer = signer;
        this.validator = validator;
    }

    @Override
    public String generateJwt(Long userId, String email, String timezone, String role) {
        return signer.sign(userId,email,timezone,role);
    }


    @Override
    public Boolean isTokenValid(String token) {
        return validator.validate(token);
    }

    @Override
    public Claims parseClaims(String token) {
        return validator.getClaims(token);
    }

}
