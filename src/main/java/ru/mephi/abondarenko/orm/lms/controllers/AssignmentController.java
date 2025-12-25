package ru.mephi.abondarenko.orm.lms.controllers;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import ru.mephi.abondarenko.orm.lms.dto.AssignmentUpsertRequest;
import ru.mephi.abondarenko.orm.lms.entities.Assignment;
import ru.mephi.abondarenko.orm.lms.services.AssignmentService;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/assignments")
public class AssignmentController {
    private final AssignmentService assignmentService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Assignment create(@RequestBody @Valid AssignmentUpsertRequest req) {
        return assignmentService.create(req);
    }

    @GetMapping("/{id}")
    public Assignment get(@PathVariable Long id) {
        return assignmentService.get(id);
    }

    @PutMapping("/{id}")
    public Assignment update(@PathVariable Long id, @RequestBody @Valid AssignmentUpsertRequest req) {
        return assignmentService.update(id, req);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        assignmentService.delete(id);
    }
}
