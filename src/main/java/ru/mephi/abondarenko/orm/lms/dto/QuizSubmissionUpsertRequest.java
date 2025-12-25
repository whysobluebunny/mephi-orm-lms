package ru.mephi.abondarenko.orm.lms.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

import java.time.Instant;

public record QuizSubmissionUpsertRequest(
        @NotNull Long quizId,
        @NotNull Long studentId,
        @PositiveOrZero Integer score,
        Instant takenAt
) {}
