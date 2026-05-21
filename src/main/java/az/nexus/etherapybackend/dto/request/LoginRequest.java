package az.nexus.etherapybackend.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record LoginRequest(
        @NotBlank(message = "Email boş qala bilməz")
        @Email(message = "Düzgün email formatı daxil edin")
        String email,

        @NotBlank(message = "Şifrə hər hansı bir dəyər olmalıdır")
        String password
) {}