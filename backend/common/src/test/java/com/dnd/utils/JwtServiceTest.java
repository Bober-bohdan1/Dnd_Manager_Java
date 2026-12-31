package com.dnd.utils;

import com.dnd.utils.properties.JwtProperties;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Encoders;
import io.jsonwebtoken.security.Keys;
import lombok.RequiredArgsConstructor;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.test.util.ReflectionTestUtils;

import javax.crypto.SecretKey;
import java.util.Date;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

@RequiredArgsConstructor
class JwtServiceTest {

    private static final String SECRET =
            Encoders.BASE64.encode(new byte[32]);

    private JwtService jwtService;
    private UserDetails user;

    @BeforeEach
    void setUp() {
        JwtProperties properties = new JwtProperties();
        properties.setSecret(SECRET);

        jwtService = new JwtService(properties);

        ReflectionTestUtils.setField(
                jwtService,
                "secret_key",
                SECRET
        );

        user = User.builder()
                .username("test@email.com")
                .password("password")
                .authorities("ROLE_PLAYER")
                .build();
    }

    @Test
    void shouldGenerateToken() {
        Authentication authentication =
                new UsernamePasswordAuthenticationToken(
                        user,
                        null,
                        user.getAuthorities()
                );

        String token = jwtService.generateToken(authentication);

        assertNotNull(token);
        assertFalse(token.isBlank());
    }

    @Test
    void shouldExtractEmail() {
        String token = createToken("test@email.com", SECRET, futureDate());

        String email = jwtService.extractEmail(token);

        assertEquals("test@email.com", email);
    }

    @Test
    void shouldValidateCorrectToken() {
        String token = createToken("test@email.com", SECRET, futureDate());

        assertTrue(jwtService.validate(token, user));
    }

    @Test
    void shouldRejectTokenForAnotherUser() {
        String token = createToken("another@email.com", SECRET, futureDate());

        assertFalse(jwtService.validate(token, user));
    }

    @Test
    void shouldRejectTokenWithWrongSignature() {
        String anotherSecret =
                Encoders.BASE64.encode(new byte[32]);

        byte[] differentBytes = new byte[32];
        differentBytes[0] = 1;

        anotherSecret = Encoders.BASE64.encode(differentBytes);

        String token = createToken(
                "test@email.com",
                anotherSecret,
                futureDate()
        );

        assertFalse(jwtService.validate(token, user));
    }

    @Test
    void shouldRejectExpiredToken() {
        String token = createToken(
                "test@email.com",
                SECRET,
                new Date(System.currentTimeMillis() - 1000)
        );

        assertFalse(jwtService.validate(token, user));
    }

    @Test
    void shouldRejectMalformedToken() {
        assertFalse(jwtService.validate("not.a.jwt", user));
    }

    private String createToken(
            String email,
            String secret,
            Date expiration
    ) {
        SecretKey key = Keys.hmacShaKeyFor(
                io.jsonwebtoken.io.Decoders.BASE64.decode(secret)
        );

        return Jwts.builder()
                .subject(email)
                .issuedAt(new Date())
                .expiration(expiration)
                .signWith(key)
                .compact();
    }

    private Date futureDate() {
        return new Date(System.currentTimeMillis() + 60_000);
    }
}
