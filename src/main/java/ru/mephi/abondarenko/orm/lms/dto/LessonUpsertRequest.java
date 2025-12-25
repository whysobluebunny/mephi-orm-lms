package ru.mephi.abondarenko.orm.lms.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record LessonUpsertRequest(
        @NotBlank @Size(max = 255) String title,
        String content,
        String videoUrl,
        @NotNull Long moduleId
) {}
