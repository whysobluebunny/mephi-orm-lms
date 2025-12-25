package ru.mephi.abondarenko.orm.lms.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;
import ru.mephi.abondarenko.orm.lms.entities.core.AbstractEntity;

@Getter
@Setter
@Entity
@Table(name = "tags")
public class Tag extends AbstractEntity {
    @Column(nullable = false, unique = true)
    @NotBlank
    private String name;
}