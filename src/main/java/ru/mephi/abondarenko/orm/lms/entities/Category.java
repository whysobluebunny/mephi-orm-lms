package ru.mephi.abondarenko.orm.lms.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import ru.mephi.abondarenko.orm.lms.entities.core.AbstractEntity;

@Getter
@Setter
@Entity
@Table(name = "categories")
public class Category extends AbstractEntity {
    @Column(nullable = false, unique = true)
    @NotBlank
    @Size(max = 255)
    private String name;
}