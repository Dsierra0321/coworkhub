package com.coworkhub;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(properties = "spring.profiles.active=h2")
class CoworkhubApplicationTests {

    @Test
    void contextLoads() {
    }

}
