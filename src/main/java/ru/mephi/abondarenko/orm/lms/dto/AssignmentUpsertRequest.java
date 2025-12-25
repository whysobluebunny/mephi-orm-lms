package ru.mephi.abondarenko.orm.lms.dto;

import jakarta.validation.constraints.*;

import java.time.Instant;

public record AssignmentUpsertRequest(
        @NotNull Long lessonId,
        @NotBlank @Size(max = 255) String title,
        @Size(max = 8000) String description,
        @FutureOrPresent Instant dueDate,
        @PositiveOrZero Integer maxScore
) {}
