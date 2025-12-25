package ru.mephi.abondarenko.orm.lms.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record ModuleUpsertRequest(
        @NotBlank @Size(max = 255) String title,
        Integer orderIndex,
        @Size(max = 4000) String description,
        @NotNull Long courseId
) {}
