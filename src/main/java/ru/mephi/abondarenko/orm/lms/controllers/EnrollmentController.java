package ru.mephi.abondarenko.orm.lms.controllers;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import ru.mephi.abondarenko.orm.lms.dto.EnrollmentUpsertRequest;
import ru.mephi.abondarenko.orm.lms.entities.Enrollment;
import ru.mephi.abondarenko.orm.lms.services.EnrollmentService;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/enrollments")
public class EnrollmentController {
    private final EnrollmentService enrollmentService;

    @GetMapping
    public List<Enrollment> list(@RequestParam(required = false) Long studentId,
                                 @RequestParam(required = false) Long courseId) {
        if (studentId != null) {
            return enrollmentService.listByStudentId(studentId);
        }
        if (courseId != null) {
            return enrollmentService.listByCourseId(courseId);
        }
        return enrollmentService.listAll();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Enrollment create(@RequestBody @Valid EnrollmentUpsertRequest req) {
        return enrollmentService.create(req);
    }

    @GetMapping("/{id}")
    public Enrollment get(@PathVariable Long id) {
        return enrollmentService.get(id);
    }

    @PutMapping("/{id}")
    public Enrollment update(@PathVariable Long id, @RequestBody @Valid EnrollmentUpsertRequest req) {
        return enrollmentService.update(id, req);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        enrollmentService.delete(id);
    }
}
