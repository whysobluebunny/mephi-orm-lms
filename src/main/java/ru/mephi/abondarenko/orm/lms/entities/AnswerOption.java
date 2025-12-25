package ru.mephi.abondarenko.orm.lms.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import ru.mephi.abondarenko.orm.lms.entities.core.AbstractEntity;

@Getter
@Setter
@Entity
@Table(name = "answer_options")
public class AnswerOption extends AbstractEntity {
    @NotNull
    @JsonIgnore // ошибки загрузки связанных сущностей
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "question_id", nullable = false)
    private Question question;

    @NotBlank
    @Column(nullable = false)
    private String text;

    @NotNull
    @Column(nullable = false, name = "is_correct")
    private boolean isCorrect;
}