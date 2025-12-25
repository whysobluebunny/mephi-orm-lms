package ru.mephi.abondarenko.orm.lms.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public record CourseUpsertRequest(
        @NotBlank @Size(max = 255) String title,
        @Size(max = 4000) String description,
        String duration,
        LocalDate startDate,
        @NotNull Long categoryId,
        @NotNull Long teacherId
) {
}
