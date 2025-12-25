package ru.mephi.abondarenko.orm.lms.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record CourseReviewUpsertRequest(
        @NotNull Long studentId,
        @NotNull Long courseId,
        @NotNull @Min(1) @Max(5) Integer rating,
        String comment
) {}
