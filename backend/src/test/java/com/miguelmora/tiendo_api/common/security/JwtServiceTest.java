package com.miguelmora.tiendo_api.common.security;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.springframework.security.core.authority.SimpleGrantedAuthority;

import com.miguelmora.tiendo_api.auth.UserRole;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import java.util.UUID;


public class JwtServiceTest {

    private static final String SECRET = "a-test-secret-with-more-than-32-bytes-long!!";
    private static final String OTHER_SECRET = "another-test-secret-with-more-than-32-bytes!!";
    private static final long ONE_HOUR_MS = 3600000;

    private final JwtService jwtService = new JwtService(SECRET, ONE_HOUR_MS);

    private static CustomUserDetails userDetailsTest; 

    @BeforeAll
    static void init(){
        userDetailsTest = new CustomUserDetails(
            UUID.randomUUID(),
            UUID.randomUUID(),
            "usernameTest", 
            "hashedPassword", 
            UserRole.STAFF, 
            List.of(new SimpleGrantedAuthority("ROLE_" + UserRole.STAFF ) ));
    }

    @Test
    public void generateToken_shouldGenerateValidToken(){

        String token = jwtService.generateToken(userDetailsTest);
        assertTrue(jwtService.isTokenValid(token));
    }

    @Test
    public void isTokenValid_shouldReturnFalse_whenSecretIsDifferent() {
        JwtService otherJwtService = new JwtService(OTHER_SECRET, ONE_HOUR_MS);
        String token = otherJwtService.generateToken(userDetailsTest);

        assertFalse(jwtService.isTokenValid(token));
    }

    @Test
    public void extractUsername_shouldReturnCorrectUsername() {
        String token = jwtService.generateToken(userDetailsTest);

        String extractedUsername = jwtService.extractUsername(token);

        assertEquals("usernameTest", extractedUsername);
    }

    @Test
    public void generatedToken_shouldContainTenantAndRole() {
        String token = jwtService.generateToken(userDetailsTest);

        assertEquals(userDetailsTest.getTenantId().toString(), jwtService.extractTenantId(token).toString());
        assertEquals(userDetailsTest.getRole(), jwtService.extractRole(token));
    }

    @Test
    public void isTokenValid_shouldReturnFalse_whenTokenIsExpired() {
        JwtService expiredJwtService = new JwtService(SECRET, -1000);
        String expiredToken = expiredJwtService.generateToken(userDetailsTest);

        assertFalse(jwtService.isTokenValid(expiredToken));
    }
}
