package az.nexus.etherapybackend.dto.response;

import lombok.Builder;

import java.time.LocalDateTime;

@Builder
public record ApplicationResponse(
        Long id,
        String name,
        String email,
        String cvFilePath,
        String coverLetter,
        LocalDateTime appliedAt
) {}