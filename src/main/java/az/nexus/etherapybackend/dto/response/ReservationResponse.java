package az.nexus.etherapybackend.dto.response;

import java.time.LocalDate;
import java.time.LocalTime;
import lombok.Builder;

@Builder
public record ReservationResponse(
        Long id,
        Long userId,
        Long psychologistId,
        LocalDate date,
        LocalTime time,
        String status
) {}