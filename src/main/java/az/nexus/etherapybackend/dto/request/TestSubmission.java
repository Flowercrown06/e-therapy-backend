package az.nexus.etherapybackend.dto.request;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import java.util.List;

public record TestSubmission(
        @NotNull(message = "Test ID boş ola bilməz")
        Long testId,

        @NotEmpty(message = "Cavablar siyahısı boş ola bilməz")
        List<AnswerSubmission> answers
) {}