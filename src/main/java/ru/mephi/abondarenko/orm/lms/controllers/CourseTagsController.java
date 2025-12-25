package ru.mephi.abondarenko.orm.lms.controllers;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import ru.mephi.abondarenko.orm.lms.dto.CourseTagsUpdateRequest;
import ru.mephi.abondarenko.orm.lms.entities.Course;
import ru.mephi.abondarenko.orm.lms.services.CourseTagsService;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/courses")
public class CourseTagsController {
    private final CourseTagsService courseTagsService;

    @PutMapping("/{id}/tags")
    public Course setTags(@PathVariable Long id, @RequestBody @Valid CourseTagsUpdateRequest req) {
        return courseTagsService.setTags(id, req.tagIds());
    }
}
