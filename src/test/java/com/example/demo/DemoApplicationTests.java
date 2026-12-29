package com.example.demo;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class DemoApplicationTests {

    @Test
    void helloReturnsGreeting() {
        DemoApplication app = new DemoApplication();
        assertEquals("Hello, World", app.hello());
    }
}
