package ru.mephi.abondarenko.orm.lms;

import org.hibernate.LazyInitializationException;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import org.springframework.test.context.ActiveProfiles;
import ru.mephi.abondarenko.orm.lms.entities.*;
import ru.mephi.abondarenko.orm.lms.entities.Module;
import ru.mephi.abondarenko.orm.lms.repositories.*;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

@ActiveProfiles("test")
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class LazyInitSpringBootIT extends BaseSpringBootIT {

    @Autowired UserRepository userRepository;
    @Autowired CategoryRepository categoryRepository;
    @Autowired CourseRepository courseRepository;
    @Autowired ModuleRepository moduleRepository;

    @Test
    void lazyCollectionAccessOutsideTransactionShouldThrow() {
        User teacher = new User();
        teacher.setName("T");
        teacher.setEmail("lazy_teacher@test.com");
        teacher.setRole("TEACHER");
        teacher = userRepository.save(teacher);

        Category cat = new Category();
        cat.setName("LazyCat");
        cat = categoryRepository.save(cat);

        Course course = new Course();
        course.setTitle("LazyCourse");
        course.setTeacher(teacher);
        course.setCategory(cat);
        course = courseRepository.save(course);

        Module m = new Module();
        m.setTitle("M");
        m.setCourse(course);
        moduleRepository.save(m);

        Course loaded = courseRepository.findById(course.getId()).orElseThrow();

        assertThatThrownBy(() -> loaded.getModules().size())
                .isInstanceOf(LazyInitializationException.class);
    }
}
