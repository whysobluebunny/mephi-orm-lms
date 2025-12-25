package ru.mephi.abondarenko.orm.lms.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record QuizUpsertRequest(
        @NotBlank @Size(max = 255) String title,
        Integer timeLimit,          // например, в минутах
        @NotNull Long moduleId
) {}
