package com.dnd.utils;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtBuilder;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;
import java.util.Date;

@Component
public class JwtService {
    private String secret_key;

    public JwtService() throws NoSuchAlgorithmException {
        KeyGenerator key = KeyGenerator.getInstance("HmacSHA256");
        SecretKey sk =  key.generateKey();
        secret_key = Base64.getEncoder().encodeToString(sk.getEncoded());
    }

    public String generateToken(Authentication authentication) {
        Date now = new Date();

        return Jwts.builder()
                .subject(authentication.getName())
                .claim("role",authentication.getAuthorities())
                .issuedAt(now)
                .expiration(new Date(now.getTime() + 1000 * 60 * 60 * 30))
                .signWith(getSecretKey())
                .compact();
    }
    public SecretKey getSecretKey(){
        byte[] key = Decoders.BASE64.decode(secret_key);
        return Keys.hmacShaKeyFor(key);
    }

    private Claims extractAllClaims(String token) {
        return Jwts.parser()
                .verifyWith(getSecretKey())
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

    public String extractEmail(String token) {
        return extractAllClaims(token).getSubject();
    }

    public boolean validate(String token, UserDetails user) {
        try {
            String email = extractEmail(token);

            return email.equals(user.getUsername()) && extractAllClaims(token).getExpiration().after(new Date());

        } catch (JwtException | IllegalArgumentException e) {
                return false;
        }

    }
}
