package ru.mephi.abondarenko.orm.lms.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.mephi.abondarenko.orm.lms.entities.CourseReview;

public interface CourseReviewRepository extends JpaRepository<CourseReview, Long> {
}
