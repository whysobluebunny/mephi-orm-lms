package ru.mephi.abondarenko.orm.lms;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.*;

import org.springframework.test.context.ActiveProfiles;
import ru.mephi.abondarenko.orm.lms.dto.*;
import ru.mephi.abondarenko.orm.lms.entities.*;
import ru.mephi.abondarenko.orm.lms.entities.Module;

import static org.assertj.core.api.Assertions.assertThat;

@ActiveProfiles("test")
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class SubmissionRestIT extends BaseSpringBootIT {

    @Autowired TestRestTemplate rest;

    @Test
    void duplicateSubmissionShouldReturnConflict() {
        // teacher
        User teacher = new User();
        teacher.setName("TeacherS");
        teacher.setEmail("teacher_sub@test.com");
        teacher.setRole("TEACHER");
        Long teacherId = rest.postForEntity("/api/users", teacher, User.class).getBody().getId();

        // student
        User student = new User();
        student.setName("StudentS");
        student.setEmail("student_sub@test.com");
        student.setRole("STUDENT");
        Long studentId = rest.postForEntity("/api/users", student, User.class).getBody().getId();

        // category
        Category cat = new Category();
        cat.setName("CatSub");
        Long catId = rest.postForEntity("/api/categories", cat, Category.class).getBody().getId();

        // course
        CourseUpsertRequest courseReq = new CourseUpsertRequest(
                "CourseSub",
                "desc",
                null,
                null,
                catId,
                teacherId
        );
        Long courseId = rest.postForEntity("/api/courses", courseReq, Course.class).getBody().getId();

        // module
        ModuleUpsertRequest moduleReq = new ModuleUpsertRequest("MSub", 1, null, courseId);
        Long moduleId = rest.postForEntity("/api/modules", moduleReq, Module.class).getBody().getId();

        // lesson
        LessonUpsertRequest lessonReq = new LessonUpsertRequest("LSub", "c", null, moduleId);
        Long lessonId = rest.postForEntity("/api/lessons", lessonReq, Lesson.class).getBody().getId();

        // assignment
        AssignmentUpsertRequest asgReq = new AssignmentUpsertRequest(lessonId, "A1", "d", null, 100);
        Long assignmentId = rest.postForEntity("/api/assignments", asgReq, Assignment.class).getBody().getId();

        // submission 1
        SubmissionUpsertRequest subReq = new SubmissionUpsertRequest(
                assignmentId,
                studentId,
                null,
                "answer",
                null,
                null
        );

        ResponseEntity<String> first = rest.postForEntity("/api/submissions", subReq, String.class);
        assertThat(first.getStatusCode()).isEqualTo(HttpStatus.CREATED);

        // submission 2 (duplicate)
        ResponseEntity<String> second = rest.postForEntity("/api/submissions", subReq, String.class);
        assertThat(second.getStatusCode()).isEqualTo(HttpStatus.CONFLICT);
    }
}
