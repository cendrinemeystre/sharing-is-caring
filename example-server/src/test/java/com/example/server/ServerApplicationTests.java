package com.example.server;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest(classes = ServerItApplication.class)
@ExtendWith(SpringExtension.class)
class ServerApplicationTests {

    @Test
    void contextLoads() {
        assertTrue(true);
    }

}
