package az.nexus.etherapybackend.dto.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record PsychologistRequest(
        @NotBlank(message = "Psixoloqun adı mütləqdir")
        String name,

        @NotBlank(message = "Psixoloqun soyadı mütləqdir")
        String surname,

        @NotBlank(message = "İxtisaslaşma sahəsi qeyd olunmalıdır")
        String specialization,

        @NotNull(message = "Təcrübə ili boş qala bilməz")
        @Min(value = 0, message = "Təcrübə ili mənfi ola bilməz")
        Integer experience,

        @NotBlank(message = "Təhsil məlumatları daxil edilməlidir")
        String education,

        String certificates,
        String bio,

        @NotBlank(message = "Seansların keçiriləcəyi dillər mütləqdir")
        String languages
) {}