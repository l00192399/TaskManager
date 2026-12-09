package com.example.taskmanager;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class HomeControllerTest {

    @Test
    void testHomeRedirect() {
        HomeController controller = new HomeController();

        assertEquals("redirect:/tasks", controller.home());
    }
}
