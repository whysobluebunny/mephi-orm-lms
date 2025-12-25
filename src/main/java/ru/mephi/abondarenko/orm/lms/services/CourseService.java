package ru.mephi.abondarenko.orm.lms.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import ru.mephi.abondarenko.orm.lms.dto.CourseUpsertRequest;
import ru.mephi.abondarenko.orm.lms.entities.Category;
import ru.mephi.abondarenko.orm.lms.entities.Course;
import ru.mephi.abondarenko.orm.lms.entities.User;
import ru.mephi.abondarenko.orm.lms.repositories.CategoryRepository;
import ru.mephi.abondarenko.orm.lms.repositories.CourseRepository;
import ru.mephi.abondarenko.orm.lms.repositories.UserRepository;

import java.util.List;

import static org.springframework.http.HttpStatus.NOT_FOUND;

@Service
@RequiredArgsConstructor
@Transactional
public class CourseService {
    private final CourseRepository courseRepository;
    private final CategoryRepository categoryRepository;
    private final UserRepository userRepository;

    public Course create(CourseUpsertRequest req) {
        Course c = new Course();
        apply(c, req);
        return courseRepository.save(c);
    }

    public List<Course> findAll() {
        return courseRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Course get(Long id) {
        return courseRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(NOT_FOUND, "Course not found: " + id));
    }

    public Course update(Long id, CourseUpsertRequest req) {
        Course c = get(id);
        apply(c, req);
        return courseRepository.save(c);
    }

    public void delete(Long id) {
        if (!courseRepository.existsById(id)) {
            throw new ResponseStatusException(NOT_FOUND, "Course not found: " + id);
        }
        courseRepository.deleteById(id);
    }

    private void apply(Course c, CourseUpsertRequest req) {
        Category category = categoryRepository.findById(req.categoryId())
                .orElseThrow(() -> new ResponseStatusException(NOT_FOUND, "Category not found: " + req.categoryId()));
        User teacher = userRepository.findById(req.teacherId())
                .orElseThrow(() -> new ResponseStatusException(NOT_FOUND, "Teacher(User) not found: " + req.teacherId()));

        c.setTitle(req.title());
        c.setDescription(req.description());
        c.setDuration(req.duration());
        c.setStartDate(req.startDate());
        c.setCategory(category);
        c.setTeacher(teacher);
    }
}
