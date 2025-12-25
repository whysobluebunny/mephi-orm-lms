package ru.mephi.abondarenko.orm.lms;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.*;

import org.springframework.test.context.ActiveProfiles;
import ru.mephi.abondarenko.orm.lms.dto.QuizUpsertRequest;
import ru.mephi.abondarenko.orm.lms.dto.QuestionUpsertRequest;
import ru.mephi.abondarenko.orm.lms.dto.AnswerOptionUpsertRequest;
import ru.mephi.abondarenko.orm.lms.dto.CourseUpsertRequest;
import ru.mephi.abondarenko.orm.lms.dto.ModuleUpsertRequest;

import ru.mephi.abondarenko.orm.lms.entities.*;
import ru.mephi.abondarenko.orm.lms.entities.Module;

import static org.assertj.core.api.Assertions.assertThat;

@ActiveProfiles("test")
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class QuizFlowRestIT extends BaseSpringBootIT {

    @Autowired TestRestTemplate rest;

    @Test
    void createQuizQuestionOptionsAndReadBack() {
        // 1) teacher
        User teacher = new User();
        teacher.setName("TeacherQ");
        teacher.setEmail("teacher_quiz@test.com");
        teacher.setRole("TEACHER");

        ResponseEntity<User> teacherResp = rest.postForEntity("/api/users", teacher, User.class);
        assertThat(teacherResp.getStatusCode()).isEqualTo(HttpStatus.CREATED);
        Long teacherId = teacherResp.getBody().getId();
        assertThat(teacherId).isNotNull();

        // 2) category
        Category cat = new Category();
        cat.setName("QuizCat");

        ResponseEntity<Category> catResp = rest.postForEntity("/api/categories", cat, Category.class);
        assertThat(catResp.getStatusCode()).isEqualTo(HttpStatus.CREATED);
        Long catId = catResp.getBody().getId();
        assertThat(catId).isNotNull();

        // 3) course
        CourseUpsertRequest courseReq = new CourseUpsertRequest(
                "CourseQuiz",
                "desc",
                null,
                null,
                catId,
                teacherId
        );

        ResponseEntity<Course> courseResp = rest.postForEntity("/api/courses", courseReq, Course.class);
        assertThat(courseResp.getStatusCode()).isEqualTo(HttpStatus.CREATED);
        Long courseId = courseResp.getBody().getId();
        assertThat(courseId).isNotNull();

        // 4) module
        ModuleUpsertRequest moduleReq = new ModuleUpsertRequest(
                "ModuleQuiz",
                1,
                null,
                courseId
        );

        ResponseEntity<Module> moduleResp = rest.postForEntity("/api/modules", moduleReq, Module.class);
        assertThat(moduleResp.getStatusCode()).isEqualTo(HttpStatus.CREATED);
        Long moduleId = moduleResp.getBody().getId();
        assertThat(moduleId).isNotNull();

        // 5) quiz
        QuizUpsertRequest quizReq = new QuizUpsertRequest(
                "Quiz1",
                10,
                moduleId
        );

        ResponseEntity<Quiz> quizResp = rest.postForEntity("/api/quizzes", quizReq, Quiz.class);
        assertThat(quizResp.getStatusCode()).isEqualTo(HttpStatus.CREATED);
        Long quizId = quizResp.getBody().getId();
        assertThat(quizId).isNotNull();

        // 6) question
        QuestionUpsertRequest questionReq = new QuestionUpsertRequest(
                quizId,
                "2+2=?",
                "SINGLE_CHOICE"
        );

        ResponseEntity<Question> questionResp = rest.postForEntity("/api/questions", questionReq, Question.class);
        assertThat(questionResp.getStatusCode()).isEqualTo(HttpStatus.CREATED);
        Long questionId = questionResp.getBody().getId();
        assertThat(questionId).isNotNull();

        // 7) answer options
        AnswerOptionUpsertRequest opt1 = new AnswerOptionUpsertRequest(questionId, "4", true);
        ResponseEntity<AnswerOption> opt1Resp = rest.postForEntity("/api/answer-options", opt1, AnswerOption.class);
        assertThat(opt1Resp.getStatusCode()).isEqualTo(HttpStatus.CREATED);
        assertThat(opt1Resp.getBody().getId()).isNotNull();

        AnswerOptionUpsertRequest opt2 = new AnswerOptionUpsertRequest(questionId, "5", false);
        ResponseEntity<AnswerOption> opt2Resp = rest.postForEntity("/api/answer-options", opt2, AnswerOption.class);
        assertThat(opt2Resp.getStatusCode()).isEqualTo(HttpStatus.CREATED);
        assertThat(opt2Resp.getBody().getId()).isNotNull();

        // 8) read back question
        ResponseEntity<Question> questionGet = rest.getForEntity("/api/questions/" + questionId, Question.class);
        assertThat(questionGet.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(questionGet.getBody().getText()).isEqualTo("2+2=?");

        // 9) read back quiz
        ResponseEntity<Quiz> quizGet = rest.getForEntity("/api/quizzes/" + quizId, Quiz.class);
        assertThat(quizGet.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(quizGet.getBody().getTitle()).isEqualTo("Quiz1");
    }
}
