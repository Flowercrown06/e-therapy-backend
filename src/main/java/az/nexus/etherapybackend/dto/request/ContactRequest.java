package az.nexus.etherapybackend.dto.request;


import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record ContactRequest(
        @NotBlank(message = "Adınız mütləqdir")
        String name,

        @NotBlank(message = "Email boş qala bilməz")
        @Email(message = "Düzgün email formatı daxil edin")
        String email,

        @NotBlank(message = "Mesaj hissəsi boş ola bilməz")
        String message
) {}