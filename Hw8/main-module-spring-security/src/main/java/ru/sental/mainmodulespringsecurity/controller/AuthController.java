package ru.sental.mainmodulespringsecurity.controller;


import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.sental.mainmodulespringsecurity.model.dto.request.LoginRequest;
import ru.sental.mainmodulespringsecurity.model.dto.response.LoginResponse;
import ru.sental.mainmodulespringsecurity.service.impl.AuthServiceImpl;


@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthServiceImpl authService;

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest request) {

        return ResponseEntity.ok(authService.login(request));
    }
}