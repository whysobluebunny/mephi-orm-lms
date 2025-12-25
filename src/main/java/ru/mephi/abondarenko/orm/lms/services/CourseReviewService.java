package ru.mephi.abondarenko.orm.lms.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import ru.mephi.abondarenko.orm.lms.dto.CourseReviewUpsertRequest;
import ru.mephi.abondarenko.orm.lms.entities.Course;
import ru.mephi.abondarenko.orm.lms.entities.CourseReview;
import ru.mephi.abondarenko.orm.lms.entities.User;
import ru.mephi.abondarenko.orm.lms.repositories.CourseRepository;
import ru.mephi.abondarenko.orm.lms.repositories.CourseReviewRepository;
import ru.mephi.abondarenko.orm.lms.repositories.UserRepository;

import static org.springframework.http.HttpStatus.NOT_FOUND;

@Service
@RequiredArgsConstructor
@Transactional
public class CourseReviewService {
    private final CourseReviewRepository courseReviewRepository;
    private final UserRepository userRepository;
    private final CourseRepository courseRepository;

    public CourseReview create(CourseReviewUpsertRequest req) {
        CourseReview r = new CourseReview();
        apply(r, req);
        return courseReviewRepository.save(r);
    }

    @Transactional(readOnly = true)
    public CourseReview get(Long id) {
        return courseReviewRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(NOT_FOUND, "CourseReview not found: " + id));
    }

    public CourseReview update(Long id, CourseReviewUpsertRequest req) {
        CourseReview r = get(id);
        apply(r, req);
        return courseReviewRepository.save(r);
    }

    public void delete(Long id) {
        if (!courseReviewRepository.existsById(id)) {
            throw new ResponseStatusException(NOT_FOUND, "CourseReview not found: " + id);
        }
        courseReviewRepository.deleteById(id);
    }

    private void apply(CourseReview r, CourseReviewUpsertRequest req) {
        User student = userRepository.findById(req.studentId())
                .orElseThrow(() -> new ResponseStatusException(NOT_FOUND, "User(student) not found: " + req.studentId()));
        Course course = courseRepository.findById(req.courseId())
                .orElseThrow(() -> new ResponseStatusException(NOT_FOUND, "Course not found: " + req.courseId()));

        r.setStudent(student);
        r.setCourse(course);
        r.setRating(req.rating());
        r.setComment(req.comment());
    }
}
