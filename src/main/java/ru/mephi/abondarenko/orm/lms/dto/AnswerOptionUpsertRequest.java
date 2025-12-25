package ru.mephi.abondarenko.orm.lms.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record AnswerOptionUpsertRequest(
        @NotNull Long questionId,
        @NotBlank @Size(max = 2000) String text,
        boolean isCorrect
) {}
