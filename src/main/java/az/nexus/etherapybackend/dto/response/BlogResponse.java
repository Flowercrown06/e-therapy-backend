package az.nexus.etherapybackend.dto.response;


import java.time.LocalDateTime;
import lombok.Builder;

@Builder
public record BlogResponse(
        Long id,
        String title,
        String content,
        String author,
        String category,
        LocalDateTime createdAt
) {}