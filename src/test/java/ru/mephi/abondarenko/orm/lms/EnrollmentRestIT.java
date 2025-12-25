package ru.mephi.abondarenko.orm.lms;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.test.context.ActiveProfiles;
import ru.mephi.abondarenko.orm.lms.dto.CourseUpsertRequest;
import ru.mephi.abondarenko.orm.lms.dto.EnrollmentUpsertRequest;
import ru.mephi.abondarenko.orm.lms.entities.Category;
import ru.mephi.abondarenko.orm.lms.entities.Course;
import ru.mephi.abondarenko.orm.lms.entities.Enrollment;
import ru.mephi.abondarenko.orm.lms.entities.User;

import static org.assertj.core.api.Assertions.assertThat;

@ActiveProfiles("test")
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class EnrollmentRestIT extends BaseSpringBootIT {

    @Autowired
    TestRestTemplate rest;

    @Test
    void enrollmentsListByStudentIdShouldReturnResults() {
        // teacher
        User teacher = new User();
        teacher.setName("TeacherE");
        teacher.setEmail("teacher_enr@test.com");
        teacher.setRole("TEACHER");
        Long teacherId = rest.postForEntity("/api/users", teacher, User.class).getBody().getId();

        // student
        User student = new User();
        student.setName("StudentE");
        student.setEmail("student_enr@test.com");
        student.setRole("STUDENT");
        Long studentId = rest.postForEntity("/api/users", student, User.class).getBody().getId();

        // category
        Category cat = new Category();
        cat.setName("CatEnr");
        Long catId = rest.postForEntity("/api/categories", cat, Category.class).getBody().getId();

        // course
        CourseUpsertRequest courseReq = new CourseUpsertRequest(
                "CourseEnr",
                "desc",
                null,
                null,
                catId,
                teacherId
        );
        Long courseId = rest.postForEntity("/api/courses", courseReq, Course.class).getBody().getId();

        // enrollment
        EnrollmentUpsertRequest enrReq = new EnrollmentUpsertRequest(studentId, courseId, null, "ACTIVE");
        ResponseEntity<Enrollment> enrResp = rest.postForEntity("/api/enrollments", enrReq, Enrollment.class);
        assertThat(enrResp.getStatusCode()).isEqualTo(HttpStatus.CREATED);

        // list by studentId
        ResponseEntity<Enrollment[]> listResp =
                rest.getForEntity("/api/enrollments?studentId=" + studentId, Enrollment[].class);

        assertThat(listResp.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(listResp.getBody()).isNotNull();
        assertThat(listResp.getBody().length).isGreaterThanOrEqualTo(1);
    }

    @Test
    void duplicateEnrollmentShouldReturnConflict() {
        // teacher
        User teacher = new User();
        teacher.setName("TeacherE2");
        teacher.setEmail("teacher_enr2@test.com");
        teacher.setRole("TEACHER");
        Long teacherId = rest.postForEntity("/api/users", teacher, User.class).getBody().getId();

        // student
        User student = new User();
        student.setName("StudentE2");
        student.setEmail("student_enr2@test.com");
        student.setRole("STUDENT");
        Long studentId = rest.postForEntity("/api/users", student, User.class).getBody().getId();

        // category
        Category cat = new Category();
        cat.setName("CatEnr2");
        Long catId = rest.postForEntity("/api/categories", cat, Category.class).getBody().getId();

        // course
        CourseUpsertRequest courseReq = new CourseUpsertRequest(
                "CourseEnr2",
                "desc",
                null,
                null,
                catId,
                teacherId
        );
        Long courseId = rest.postForEntity("/api/courses", courseReq, Course.class).getBody().getId();

        EnrollmentUpsertRequest req = new EnrollmentUpsertRequest(studentId, courseId, null, "ACTIVE");

        ResponseEntity<String> first = rest.postForEntity("/api/enrollments", req, String.class);
        assertThat(first.getStatusCode()).isEqualTo(HttpStatus.CREATED);

        ResponseEntity<String> second = rest.postForEntity("/api/enrollments", req, String.class);
        assertThat(second.getStatusCode()).isEqualTo(HttpStatus.CONFLICT);
    }

}
