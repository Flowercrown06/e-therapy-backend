package az.nexus.etherapybackend.dto.response;

import az.nexus.etherapybackend.enums.WorkType;
import lombok.Builder;

@Builder
public record VacancyResponse(
        Long id,
        String title,
        String location,
        WorkType type,
        String description,
        String requirements
) {}