package az.nexus.etherapybackend.dto.request;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;
import java.time.LocalTime;

public record ReservationRequest(
        @NotNull(message = "Psixoloq seçilməlidir")
        Long psychologistId,

        @NotNull(message = "Tarix seçilməlidir")
        @FutureOrPresent(message = "Keçmiş tarixə rezervasiya etmək olmaz")
        LocalDate date,

        @NotNull(message = "Saat seçilməlidir")
        LocalTime time
) {}