package az.nexus.etherapybackend.dto.request;


import jakarta.validation.constraints.NotNull;

public record AnswerSubmission(
        @NotNull(message = "Sual ID boş ola bilməz")
        Long questionId,

        @NotNull(message = "Cavab ID boş ola bilməz")
        Long answerId
) {}