package ru.mephi.abondarenko.orm.lms.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import ru.mephi.abondarenko.orm.lms.dto.EnrollmentUpsertRequest;
import ru.mephi.abondarenko.orm.lms.entities.Course;
import ru.mephi.abondarenko.orm.lms.entities.Enrollment;
import ru.mephi.abondarenko.orm.lms.entities.User;
import ru.mephi.abondarenko.orm.lms.repositories.CourseRepository;
import ru.mephi.abondarenko.orm.lms.repositories.EnrollmentRepository;
import ru.mephi.abondarenko.orm.lms.repositories.UserRepository;

import java.time.Instant;
import java.util.List;

import static org.springframework.http.HttpStatus.NOT_FOUND;

@Service
@RequiredArgsConstructor
@Transactional
public class EnrollmentService {
    private final EnrollmentRepository enrollmentRepository;
    private final UserRepository userRepository;
    private final CourseRepository courseRepository;

    @Transactional(readOnly = true)
    public List<Enrollment> listAll() {
        return enrollmentRepository.findAll();
    }

    @Transactional(readOnly = true)
    public List<Enrollment> listByStudentId(Long studentId) {
        return enrollmentRepository.findByStudentId(studentId);
    }

    @Transactional(readOnly = true)
    public List<Enrollment> listByCourseId(Long courseId) {
        return enrollmentRepository.findByCourseId(courseId);
    }


    public Enrollment create(EnrollmentUpsertRequest req) {
        Enrollment e = new Enrollment();
        apply(e, req, true);
        return enrollmentRepository.save(e);
    }

    @Transactional(readOnly = true)
    public Enrollment get(Long id) {
        return enrollmentRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(NOT_FOUND, "Enrollment not found: " + id));
    }

    public Enrollment update(Long id, EnrollmentUpsertRequest req) {
        Enrollment e = get(id);
        apply(e, req, false);
        return enrollmentRepository.save(e);
    }

    public void delete(Long id) {
        if (!enrollmentRepository.existsById(id)) {
            throw new ResponseStatusException(NOT_FOUND, "Enrollment not found: " + id);
        }
        enrollmentRepository.deleteById(id);
    }

    private void apply(Enrollment e, EnrollmentUpsertRequest req, boolean isCreate) {
        User student = userRepository.findById(req.studentId())
                .orElseThrow(() -> new ResponseStatusException(NOT_FOUND, "User(student) not found: " + req.studentId()));
        Course course = courseRepository.findById(req.courseId())
                .orElseThrow(() -> new ResponseStatusException(NOT_FOUND, "Course not found: " + req.courseId()));

        e.setStudent(student);
        e.setCourse(course);

        if (req.enrollDate() != null) {
            e.setEnrollDate(req.enrollDate());
        } else if (isCreate && e.getEnrollDate() == null) {
            e.setEnrollDate(Instant.now());
        }

        e.setStatus(req.status());
    }
}
