package ru.sental.mainmodulespringsecurity.service;

import ru.sental.mainmodulespringsecurity.model.dto.request.LoginRequest;
import ru.sental.mainmodulespringsecurity.model.dto.response.LoginResponse;

public interface AuthService {
    LoginResponse login(LoginRequest request);
}
