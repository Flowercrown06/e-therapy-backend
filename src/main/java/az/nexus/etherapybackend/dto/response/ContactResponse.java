package az.nexus.etherapybackend.dto.response;
import lombok.Builder;

import java.time.LocalDateTime;

@Builder
public record ContactResponse(
        Long id,
        String name,
        String email,
        String message,
        LocalDateTime createdAt
) {}