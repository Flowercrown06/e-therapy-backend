package az.nexus.etherapybackend.service;

import az.nexus.etherapybackend.dto.request.LoginRequest;
import az.nexus.etherapybackend.dto.request.RegisterRequest;
import az.nexus.etherapybackend.dto.response.LoginResponse;

public interface AuthService {
    void register(RegisterRequest request);
    LoginResponse login(LoginRequest request);
}