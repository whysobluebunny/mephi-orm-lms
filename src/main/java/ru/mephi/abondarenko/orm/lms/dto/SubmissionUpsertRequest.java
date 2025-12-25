package ru.mephi.abondarenko.orm.lms.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

import java.time.Instant;

public record SubmissionUpsertRequest(
        @NotNull Long assignmentId,
        @NotNull Long studentId,
        Instant submittedAt,
        String content,
        @PositiveOrZero Integer score,
        String feedback
) {}
