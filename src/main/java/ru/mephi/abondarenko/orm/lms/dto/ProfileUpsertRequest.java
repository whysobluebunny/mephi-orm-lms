package ru.mephi.abondarenko.orm.lms.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record ProfileUpsertRequest(
        @NotNull Long userId,
        @Size(max = 4000) String bio,
        @Size(max = 1000) String avatarUrl
) {}
