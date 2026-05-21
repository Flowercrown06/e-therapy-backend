package az.nexus.etherapybackend.dto.request;

import az.nexus.etherapybackend.enums.WorkType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record VacancyRequest(
        @NotBlank(message = "Vakansiya adı mütləqdir")
        String title,

        @NotBlank(message = "Məkan qeyd olunmalıdır")
        String location,

        @NotNull(message = "İş növü (REMOTE, HYBRID, ON_SITE) mütləqdir")
        WorkType type,

        @NotBlank(message = "İşin təsviri daxil edilməlidir")
        String description,

        @NotBlank(message = "Tələblər daxil edilməlidir")
        String requirements
) {}