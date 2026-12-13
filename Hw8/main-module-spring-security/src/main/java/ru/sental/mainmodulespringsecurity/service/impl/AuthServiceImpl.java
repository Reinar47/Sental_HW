package ru.sental.mainmodulespringsecurity.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;
import ru.sental.mainmodulespringsecurity.config.security.JwtService;
import ru.sental.mainmodulespringsecurity.model.dto.request.LoginRequest;
import ru.sental.mainmodulespringsecurity.model.dto.response.LoginResponse;
import ru.sental.mainmodulespringsecurity.service.AuthService;



@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    @Override public LoginResponse login(LoginRequest request) {
        try {
            Authentication auth = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword()));
            String role = auth.getAuthorities().iterator().next().getAuthority().replace("ROLE_", "");
            String token = jwtService.generateToken(request.getEmail(), role);
            return new LoginResponse(token);
        } catch (BadCredentialsException e) {
            throw new BadCredentialsException("Login failed: invalid email or password");
        }
    }
}
