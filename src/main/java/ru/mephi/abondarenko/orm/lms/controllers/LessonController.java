package ru.mephi.abondarenko.orm.lms.controllers;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import ru.mephi.abondarenko.orm.lms.dto.LessonUpsertRequest;
import ru.mephi.abondarenko.orm.lms.entities.Lesson;
import ru.mephi.abondarenko.orm.lms.services.LessonService;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/lessons")
public class LessonController {
    private final LessonService lessonService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Lesson create(@RequestBody @Valid LessonUpsertRequest req) {
        return lessonService.create(req);
    }

    @GetMapping("/{id}")
    public Lesson get(@PathVariable Long id) {
        return lessonService.get(id);
    }

    @PutMapping("/{id}")
    public Lesson update(@PathVariable Long id, @RequestBody @Valid LessonUpsertRequest req) {
        return lessonService.update(id, req);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        lessonService.delete(id);
    }
}
