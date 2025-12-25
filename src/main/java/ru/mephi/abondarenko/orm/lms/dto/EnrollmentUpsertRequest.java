package ru.mephi.abondarenko.orm.lms.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

import java.time.Instant;

public record EnrollmentUpsertRequest(
        @NotNull Long studentId,
        @NotNull Long courseId,
        Instant enrollDate,
        @NotBlank
        @Pattern(regexp = "ACTIVE|INACTIVE|COMPLETED")
        String status
) {}
