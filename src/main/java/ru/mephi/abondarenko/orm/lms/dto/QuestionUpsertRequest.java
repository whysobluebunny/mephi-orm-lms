package ru.mephi.abondarenko.orm.lms.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record QuestionUpsertRequest(
        @NotNull Long quizId,
        @NotBlank @Size(max = 8000) String text,
        @NotBlank String type
) {}
