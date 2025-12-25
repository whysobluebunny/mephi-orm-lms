package ru.mephi.abondarenko.orm.lms.controllers;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import ru.mephi.abondarenko.orm.lms.dto.SubmissionUpsertRequest;
import ru.mephi.abondarenko.orm.lms.entities.Submission;
import ru.mephi.abondarenko.orm.lms.services.SubmissionService;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/submissions")
public class SubmissionController {
    private final SubmissionService submissionService;

    @GetMapping
    public List<Submission> list(@RequestParam(required = false) Long assignmentId,
                                 @RequestParam(required = false) Long studentId) {
        if (assignmentId != null) {
            return submissionService.listByAssignmentId(assignmentId);
        }
        if (studentId != null) {
            return submissionService.listByStudentId(studentId);
        }
        return submissionService.listAll();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Submission create(@RequestBody @Valid SubmissionUpsertRequest req) {
        return submissionService.create(req);
    }

    @GetMapping("/{id}")
    public Submission get(@PathVariable Long id) {
        return submissionService.get(id);
    }

    @PutMapping("/{id}")
    public Submission update(@PathVariable Long id, @RequestBody @Valid SubmissionUpsertRequest req) {
        return submissionService.update(id, req);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        submissionService.delete(id);
    }
}
