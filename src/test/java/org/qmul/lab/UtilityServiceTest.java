package org.qmul.lab;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class UtilityServiceTest {

    @Test
    void testGreet() {
        UtilityService service = new UtilityService();
        assertEquals("Hello, Alim!", service.greet("Alim"));
    }

    @Test
    void testException() {
        UtilityService service = new UtilityService();
        assertThrows(IllegalArgumentException.class, () -> service.greet(""));
    }

    @Test
    void testAdd() {
        UtilityService service = new UtilityService();
        assertEquals(5, service.add(2, 3));
    }
}
