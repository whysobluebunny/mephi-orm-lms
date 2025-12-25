package ru.mephi.abondarenko.orm.lms.controllers;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import ru.mephi.abondarenko.orm.lms.dto.QuizUpsertRequest;
import ru.mephi.abondarenko.orm.lms.entities.Quiz;
import ru.mephi.abondarenko.orm.lms.services.QuizService;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/quizzes")
public class QuizController {
    private final QuizService quizService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Quiz create(@RequestBody @Valid QuizUpsertRequest req) {
        return quizService.create(req);
    }

    @GetMapping("/{id}")
    public Quiz get(@PathVariable Long id) {
        return quizService.get(id);
    }

    @PutMapping("/{id}")
    public Quiz update(@PathVariable Long id, @RequestBody @Valid QuizUpsertRequest req) {
        return quizService.update(id, req);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        quizService.delete(id);
    }
}
