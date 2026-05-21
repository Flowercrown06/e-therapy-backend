
package az.nexus.etherapybackend.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record RegisterRequest(
        @NotBlank(message = "Ad boş qala bilməz")
        String name,

        @NotBlank(message = "Soyad boş qala bilməz")
        String surname,

        @NotBlank(message = "Email boş qala bilməz")
        @Email(message = "Düzgün email formatı daxil edin")
        String email,


        @NotBlank(message = "Şifrə boş qala bilməz")
        @Size(min = 8, message = "Şifrə ən azı 8 simvol olmalıdır")
        @Pattern(
                 regexp = "^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z]).{8,}$",
                 message = "Şifrə ən azı 1 reqem, 1 boyuk ve 1 kicik herfden ibaret olmalidir"
         )
        String password
) {}