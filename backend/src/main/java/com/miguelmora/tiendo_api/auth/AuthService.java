package com.miguelmora.tiendo_api.auth;

import com.miguelmora.tiendo_api.common.security.CustomUserDetails;
import com.miguelmora.tiendo_api.common.security.JwtService;
import com.miguelmora.tiendo_api.auth.dtos.LoginRequest;
import com.miguelmora.tiendo_api.auth.dtos.LoginResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    public LoginResponse login(LoginRequest request){
        Authentication authentication = authenticationManager.authenticate(
                UsernamePasswordAuthenticationToken.unauthenticated(request.username(), request.password())
        );

        CustomUserDetails userDetails = (CustomUserDetails) authentication.getPrincipal();

        return new LoginResponse(
                jwtService.generateToken(userDetails),
                userDetails.getUsername(),
                userDetails.getRole().name()
        );
    }

}
