package ru.mephi.abondarenko.orm.lms.controllers;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import ru.mephi.abondarenko.orm.lms.dto.AnswerOptionUpsertRequest;
import ru.mephi.abondarenko.orm.lms.entities.AnswerOption;
import ru.mephi.abondarenko.orm.lms.services.AnswerOptionService;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/answer-options")
public class AnswerOptionController {
    private final AnswerOptionService answerOptionService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AnswerOption create(@RequestBody @Valid AnswerOptionUpsertRequest req) {
        return answerOptionService.create(req);
    }

    @GetMapping("/{id}")
    public AnswerOption get(@PathVariable Long id) {
        return answerOptionService.get(id);
    }

    @PutMapping("/{id}")
    public AnswerOption update(@PathVariable Long id, @RequestBody @Valid AnswerOptionUpsertRequest req) {
        return answerOptionService.update(id, req);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        answerOptionService.delete(id);
    }
}
