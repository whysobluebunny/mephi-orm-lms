package ru.mephi.abondarenko.orm.lms.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Getter;
import lombok.Setter;
import ru.mephi.abondarenko.orm.lms.entities.core.AbstractEntity;

import java.time.Instant;

@Getter
@Setter
@Entity
@Table(name = "enrollments", uniqueConstraints = @UniqueConstraint(columnNames = {"student_id", "course_id"}))
public class Enrollment extends AbstractEntity {
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "student_id", nullable = false)
    @JsonIgnore
    @NotNull(message = "Студент обязателен")
    private User student;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "course_id", nullable = false)
    @JsonIgnore
    @NotNull(message = "Курс обязателен")
    private Course course;

    @Column(name = "enrol_date")
    private Instant enrollDate = Instant.now();

    @Column(nullable = false)
    @NotBlank
    @Pattern(regexp = "ACTIVE|INACTIVE|COMPLETED")
    private String status = "ACTIVE";
}