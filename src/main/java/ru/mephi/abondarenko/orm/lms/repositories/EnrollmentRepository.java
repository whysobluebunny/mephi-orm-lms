package ru.mephi.abondarenko.orm.lms.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.mephi.abondarenko.orm.lms.entities.Enrollment;

import java.util.List;

public interface EnrollmentRepository extends JpaRepository<Enrollment, Long> {
    List<Enrollment> findByStudentId(Long studentId);
    List<Enrollment> findByCourseId(Long courseId);
    boolean existsByStudentIdAndCourseId(Long studentId, Long courseId);
}
