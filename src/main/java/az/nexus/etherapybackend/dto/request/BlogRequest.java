package az.nexus.etherapybackend.dto.request;


import jakarta.validation.constraints.NotBlank;

public record BlogRequest(
        @NotBlank(message = "Bloq başlığı boş ola bilməz")
        String title,

        @NotBlank(message = "Bloq məzmunu boş ola bilməz")
        String content,

        @NotBlank(message = "Müəllif adı mütləqdir")
        String author,

        @NotBlank(message = "Kateqoriya seçilməlidir")
        String category
) {}