package az.nexus.etherapybackend.controller;

 import az.nexus.etherapybackend.dto.request.LoginRequest;
 import az.nexus.etherapybackend.dto.request.RegisterRequest;
 import az.nexus.etherapybackend.dto.response.ApiResponse;
 import az.nexus.etherapybackend.dto.response.LoginResponse;
 import az.nexus.etherapybackend.service.AuthService;
 import jakarta.validation.Valid;
 import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;


@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<ApiResponse<String>> register(@Valid @RequestBody RegisterRequest request) {
        authService.register(request);

        return ResponseEntity.ok(ApiResponse.<String>builder()
                .success(true)
                .message("Qeydiyyat uğurla tamamlandı")
                .timestamp(LocalDateTime.now())
                .build());
    }

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<LoginResponse>> authenticate(@Valid @RequestBody LoginRequest request) {
        LoginResponse response = authService.login(request);

        return ResponseEntity.ok(ApiResponse.<LoginResponse>builder()
                .success(true)
                .message("Sistemə giriş uğurludur")
                .data(response)
                .timestamp(LocalDateTime.now())
                .build());
    }
}