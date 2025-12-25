package ru.mephi.abondarenko.orm.lms.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record TagUpsertRequest(
        @NotBlank @Size(max = 255) String name
) {}
