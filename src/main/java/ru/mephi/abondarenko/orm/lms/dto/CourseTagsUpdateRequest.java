package ru.mephi.abondarenko.orm.lms.dto;

import jakarta.validation.constraints.NotNull;

import java.util.Set;

public record CourseTagsUpdateRequest(
        @NotNull Set<Long> tagIds
) {}
