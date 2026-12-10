package com.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class MessageServiceTest {

    @Test
    void shouldReturnApplicationMessage() {

        MessageService service = new MessageService();

        String result = service.getMessage();

        assertEquals(
            "Hello from Level 6 CI/CD!",
            result
        );
    }
}
