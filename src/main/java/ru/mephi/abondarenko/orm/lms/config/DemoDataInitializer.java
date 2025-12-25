package ru.mephi.abondarenko.orm.lms.config;

import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.transaction.annotation.Transactional;
import ru.mephi.abondarenko.orm.lms.entities.*;
import ru.mephi.abondarenko.orm.lms.entities.Module;
import ru.mephi.abondarenko.orm.lms.repositories.*;

import java.time.Instant;
import java.util.Set;

@Configuration
@RequiredArgsConstructor
public class DemoDataInitializer {

    @Bean
    @Profile("dev")
    CommandLineRunner demoDataRunner(
            UserRepository userRepository,
            ProfileRepository profileRepository,
            CategoryRepository categoryRepository,
            TagRepository tagRepository,
            CourseRepository courseRepository,
            ModuleRepository moduleRepository,
            LessonRepository lessonRepository,
            AssignmentRepository assignmentRepository,
            EnrollmentRepository enrollmentRepository,
            SubmissionRepository submissionRepository,
            QuizRepository quizRepository,
            QuestionRepository questionRepository,
            AnswerOptionRepository answerOptionRepository,
            QuizSubmissionRepository quizSubmissionRepository,
            CourseReviewRepository courseReviewRepository
    ) {
        return args -> init(
                userRepository,
                profileRepository,
                categoryRepository,
                tagRepository,
                courseRepository,
                moduleRepository,
                lessonRepository,
                assignmentRepository,
                enrollmentRepository,
                submissionRepository,
                quizRepository,
                questionRepository,
                answerOptionRepository,
                quizSubmissionRepository,
                courseReviewRepository
        );
    }

    @Transactional
    void init(
            UserRepository userRepository,
            ProfileRepository profileRepository,
            CategoryRepository categoryRepository,
            TagRepository tagRepository,
            CourseRepository courseRepository,
            ModuleRepository moduleRepository,
            LessonRepository lessonRepository,
            AssignmentRepository assignmentRepository,
            EnrollmentRepository enrollmentRepository,
            SubmissionRepository submissionRepository,
            QuizRepository quizRepository,
            QuestionRepository questionRepository,
            AnswerOptionRepository answerOptionRepository,
            QuizSubmissionRepository quizSubmissionRepository,
            CourseReviewRepository courseReviewRepository
    ) {
        // чтобы при каждом dev-запуске не плодить дубли
        if (courseRepository.count() > 0 || userRepository.count() > 0) {
            return;
        }

        // Users
        User teacher = new User();
        teacher.setName("Demo Teacher");
        teacher.setEmail("teacher@demo.local");
        teacher.setRole("TEACHER");
        teacher = userRepository.save(teacher);

        User student1 = new User();
        student1.setName("Demo Student 1");
        student1.setEmail("student1@demo.local");
        student1.setRole("STUDENT");
        student1 = userRepository.save(student1);

        User student2 = new User();
        student2.setName("Demo Student 2");
        student2.setEmail("student2@demo.local");
        student2.setRole("STUDENT");
        student2 = userRepository.save(student2);

        // Profile (1-1)
        // ну тут соре - конфликт имен
        ru.mephi.abondarenko.orm.lms.entities.Profile profile = new ru.mephi.abondarenko.orm.lms.entities.Profile();
        profile.setUser(teacher);
        profile.setBio("Demo teacher profile");
        profile.setAvatarUrl("https://example.com/avatar.png");
        profileRepository.save(profile);

        // Category
        Category cat = new Category();
        cat.setName("Programming");
        cat = categoryRepository.save(cat);

        // Tags (M-M)
        Tag javaTag = new Tag();
        javaTag.setName("Java");
        javaTag = tagRepository.save(javaTag);

        Tag hibernateTag = new Tag();
        hibernateTag.setName("Hibernate");
        hibernateTag = tagRepository.save(hibernateTag);

        // Course
        Course course = new Course();
        course.setTitle("Java + Hibernate (Demo)");
        course.setDescription("Demo course for checking CRUD and relations");
        course.setTeacher(teacher);
        course.setCategory(cat);
        course.setTags(Set.of(javaTag, hibernateTag));
        course = courseRepository.save(course);

        // Modules
        Module m1 = new Module();
        m1.setCourse(course);
        m1.setTitle("Module 1: Basics");
        m1.setOrderIndex(1);
        m1 = moduleRepository.save(m1);

        Module m2 = new Module();
        m2.setCourse(course);
        m2.setTitle("Module 2: JPA");
        m2.setOrderIndex(2);
        m2 = moduleRepository.save(m2);

        // Lessons
        Lesson l11 = new Lesson();
        l11.setModule(m1);
        l11.setTitle("Lesson 1: Intro");
        l11.setContent("Demo content");
        l11 = lessonRepository.save(l11);

        Lesson l21 = new Lesson();
        l21.setModule(m2);
        l21.setTitle("Lesson 2: Entities");
        l21.setContent("Demo content");
        l21 = lessonRepository.save(l21);

        // Assignments
        Assignment a1 = new Assignment();
        a1.setLesson(l11);
        a1.setTitle("Assignment 1");
        a1.setDescription("Create first entity");
        a1.setMaxScore(100);
        a1.setDueDate(Instant.now().plusSeconds(7 * 24 * 3600));
        a1 = assignmentRepository.save(a1);

        Assignment a2 = new Assignment();
        a2.setLesson(l21);
        a2.setTitle("Assignment 2");
        a2.setDescription("Add relations");
        a2.setMaxScore(100);
        a2.setDueDate(Instant.now().plusSeconds(14 * 24 * 3600));
        a2 = assignmentRepository.save(a2);

        // Enrollment (link entity)
        Enrollment e1 = new Enrollment();
        e1.setStudent(student1);
        e1.setCourse(course);
        e1.setStatus("ACTIVE");
        e1.setEnrollDate(Instant.now());
        enrollmentRepository.save(e1);

        Enrollment e2 = new Enrollment();
        e2.setStudent(student2);
        e2.setCourse(course);
        e2.setStatus("ACTIVE");
        e2.setEnrollDate(Instant.now());
        enrollmentRepository.save(e2);

        // Submission
        Submission s1 = new Submission();
        s1.setAssignment(a1);
        s1.setStudent(student1);
        s1.setSubmittedAt(Instant.now());
        s1.setContent("My solution (demo)");
        s1.setScore(85);
        s1.setFeedback("Good job");
        submissionRepository.save(s1);

        // Quiz
        Quiz quiz = new Quiz();
        quiz.setModule(m1);
        quiz.setTitle("Quiz 1 (Demo)");
        quiz.setTimeLimit(10);
        quiz = quizRepository.save(quiz);

        // Question
        Question q = new Question();
        q.setQuiz(quiz);
        q.setText("What is JPA?");
        q.setType("SINGLE_CHOICE");
        q = questionRepository.save(q);

        // Answer options
        AnswerOption o1 = new AnswerOption();
        o1.setQuestion(q);
        o1.setText("Java Persistence API");
        o1.setCorrect(true);
        answerOptionRepository.save(o1);

        AnswerOption o2 = new AnswerOption();
        o2.setQuestion(q);
        o2.setText("Java Printing API");
        o2.setCorrect(false);
        answerOptionRepository.save(o2);

        // Quiz submission
        QuizSubmission qs = new QuizSubmission();
        qs.setQuiz(quiz);
        qs.setStudent(student1);
        qs.setScore(1);
        qs.setTakenAt(Instant.now());
        quizSubmissionRepository.save(qs);

        // Course review
        CourseReview r = new CourseReview();
        r.setCourse(course);
        r.setStudent(student1);
        r.setRating(5);
        r.setComment("Nice demo course");
        courseReviewRepository.save(r);
    }
}
