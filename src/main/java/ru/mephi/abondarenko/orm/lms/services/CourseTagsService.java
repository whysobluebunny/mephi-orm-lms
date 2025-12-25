package ru.mephi.abondarenko.orm.lms.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import ru.mephi.abondarenko.orm.lms.entities.Course;
import ru.mephi.abondarenko.orm.lms.entities.Tag;
import ru.mephi.abondarenko.orm.lms.repositories.CourseRepository;
import ru.mephi.abondarenko.orm.lms.repositories.TagRepository;

import java.util.HashSet;
import java.util.Set;

import static org.springframework.http.HttpStatus.NOT_FOUND;

@Service
@RequiredArgsConstructor
@Transactional
public class CourseTagsService {
    private final CourseRepository courseRepository;
    private final TagRepository tagRepository;

    public Course setTags(Long courseId, Set<Long> tagIds) {
        Course c = courseRepository.findById(courseId)
                .orElseThrow(() -> new ResponseStatusException(NOT_FOUND, "Course not found: " + courseId));

        Set<Tag> tags = new HashSet<>(tagRepository.findAllById(tagIds));
        if (tags.size() != tagIds.size()) {
            throw new ResponseStatusException(NOT_FOUND, "Some tagIds not found");
        }

        c.setTags(tags);
        return courseRepository.save(c);
    }
}
