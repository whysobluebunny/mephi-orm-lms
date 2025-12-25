package ru.mephi.abondarenko.orm.lms.controllers;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import ru.mephi.abondarenko.orm.lms.dto.CourseReviewUpsertRequest;
import ru.mephi.abondarenko.orm.lms.entities.CourseReview;
import ru.mephi.abondarenko.orm.lms.services.CourseReviewService;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/course-reviews")
public class CourseReviewController {
    private final CourseReviewService courseReviewService;

    @PostMapping
    public CourseReview create(@RequestBody @Valid CourseReviewUpsertRequest req) {
        return courseReviewService.create(req);
    }

    @GetMapping("/{id}")
    public CourseReview get(@PathVariable Long id) {
        return courseReviewService.get(id);
    }

    @PutMapping("/{id}")
    public CourseReview update(@PathVariable Long id, @RequestBody @Valid CourseReviewUpsertRequest req) {
        return courseReviewService.update(id, req);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        courseReviewService.delete(id);
    }
}
