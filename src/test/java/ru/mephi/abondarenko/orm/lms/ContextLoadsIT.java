package ru.mephi.abondarenko.orm.lms;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

@ActiveProfiles("test")
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class ContextLoadsIT extends BaseSpringBootIT {

    @Test
    void contextLoads() {
        // если Spring поднялся — тест ок
    }
}
