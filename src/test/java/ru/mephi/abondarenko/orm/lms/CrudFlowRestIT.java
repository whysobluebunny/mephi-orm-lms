package ru.mephi.abondarenko.orm.lms;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.*;

import org.springframework.test.context.ActiveProfiles;
import ru.mephi.abondarenko.orm.lms.dto.CourseUpsertRequest;
import ru.mephi.abondarenko.orm.lms.dto.LessonUpsertRequest;
import ru.mephi.abondarenko.orm.lms.dto.ModuleUpsertRequest;
import ru.mephi.abondarenko.orm.lms.entities.Category;
import ru.mephi.abondarenko.orm.lms.entities.Course;
import ru.mephi.abondarenko.orm.lms.entities.Lesson;
import ru.mephi.abondarenko.orm.lms.entities.Module;
import ru.mephi.abondarenko.orm.lms.entities.User;

import static org.assertj.core.api.Assertions.assertThat;

@ActiveProfiles("test")
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class CrudFlowRestIT extends BaseSpringBootIT {

    @Autowired TestRestTemplate rest;

    @Test
    void createCourseModuleLessonAndReadBack() {
        // 1) create teacher
        User teacher = new User();
        teacher.setName("Teacher");
        teacher.setEmail("teacher_it@test.com");
        teacher.setRole("TEACHER");

        ResponseEntity<User> teacherResp = rest.postForEntity("/api/users", teacher, User.class);
        assertThat(teacherResp.getStatusCode()).isEqualTo(HttpStatus.CREATED);
        Long teacherId = teacherResp.getBody().getId();
        assertThat(teacherId).isNotNull();

        // 2) create category
        Category cat = new Category();
        cat.setName("Programming_IT");

        ResponseEntity<Category> catResp = rest.postForEntity("/api/categories", cat, Category.class);
        assertThat(catResp.getStatusCode()).isEqualTo(HttpStatus.CREATED);
        Long catId = catResp.getBody().getId();
        assertThat(catId).isNotNull();

        // 3) create course
        CourseUpsertRequest courseReq = new CourseUpsertRequest(
                "Java IT",
                "Intro",
                null,
                null,
                catId,
                teacherId
        );

        ResponseEntity<Course> courseResp = rest.postForEntity("/api/courses", courseReq, Course.class);
        assertThat(courseResp.getStatusCode()).isEqualTo(HttpStatus.CREATED);
        Long courseId = courseResp.getBody().getId();
        assertThat(courseId).isNotNull();

        // 4) create module
        ModuleUpsertRequest moduleReq = new ModuleUpsertRequest(
                "Basics",
                1,
                null,
                courseId
        );

        ResponseEntity<Module> moduleResp = rest.postForEntity("/api/modules", moduleReq, Module.class);
        assertThat(moduleResp.getStatusCode()).isEqualTo(HttpStatus.CREATED);
        Long moduleId = moduleResp.getBody().getId();
        assertThat(moduleId).isNotNull();

        // 5) create lesson
        LessonUpsertRequest lessonReq = new LessonUpsertRequest(
                "JPA",
                "content",
                null,
                moduleId
        );

        ResponseEntity<Lesson> lessonResp = rest.postForEntity("/api/lessons", lessonReq, Lesson.class);
        assertThat(lessonResp.getStatusCode()).isEqualTo(HttpStatus.CREATED);
        Long lessonId = lessonResp.getBody().getId();
        assertThat(lessonId).isNotNull();

        // 6) read back: GET /api/lessons/{id}
        ResponseEntity<Lesson> lessonGet = rest.getForEntity("/api/lessons/" + lessonId, Lesson.class);
        assertThat(lessonGet.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(lessonGet.getBody().getTitle()).isEqualTo("JPA");

        // 7) update user via PUT
        teacher.setName("Teacher Updated");
        HttpEntity<User> putTeacher = new HttpEntity<>(teacher, new HttpHeaders());

        ResponseEntity<User> updated = rest.exchange(
                "/api/users/" + teacherId,
                HttpMethod.PUT,
                putTeacher,
                User.class
        );

        assertThat(updated.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(updated.getBody().getName()).isEqualTo("Teacher Updated");

        // 8) delete lesson (проверим 404)
        rest.delete("/api/lessons/" + lessonId);
        ResponseEntity<String> afterDelete = rest.getForEntity("/api/lessons/" + lessonId, String.class);
        assertThat(afterDelete.getStatusCode()).isEqualTo(HttpStatus.NOT_FOUND);
    }
}
