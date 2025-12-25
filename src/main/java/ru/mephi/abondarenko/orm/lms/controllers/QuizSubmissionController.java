package ru.mephi.abondarenko.orm.lms.controllers;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import ru.mephi.abondarenko.orm.lms.dto.QuizSubmissionUpsertRequest;
import ru.mephi.abondarenko.orm.lms.entities.QuizSubmission;
import ru.mephi.abondarenko.orm.lms.services.QuizSubmissionService;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/quiz-submissions")
public class QuizSubmissionController {
    private final QuizSubmissionService quizSubmissionService;

    @GetMapping
    public List<QuizSubmission> list(@RequestParam(required = false) Long quizId,
                                     @RequestParam(required = false) Long studentId) {
        if (quizId != null) {
            return quizSubmissionService.listByQuizId(quizId);
        }
        if (studentId != null) {
            return quizSubmissionService.listByStudentId(studentId);
        }
        return quizSubmissionService.listAll();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public QuizSubmission create(@RequestBody @Valid QuizSubmissionUpsertRequest req) {
        return quizSubmissionService.create(req);
    }

    @GetMapping("/{id}")
    public QuizSubmission get(@PathVariable Long id) {
        return quizSubmissionService.get(id);
    }

    @PutMapping("/{id}")
    public QuizSubmission update(@PathVariable Long id, @RequestBody @Valid QuizSubmissionUpsertRequest req) {
        return quizSubmissionService.update(id, req);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        quizSubmissionService.delete(id);
    }
}
