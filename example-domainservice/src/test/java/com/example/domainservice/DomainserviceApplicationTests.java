package com.example.domainservice;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest(classes = DomainserviceItTestApplication.class)
@ExtendWith(SpringExtension.class)
class DomainserviceApplicationTests {

    @Test
    void contextLoads() {
        assertTrue(true);
    }

}
