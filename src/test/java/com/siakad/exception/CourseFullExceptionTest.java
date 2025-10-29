package com.siakad.exception;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CourseFullExceptionTest {

    @Test
    void testMessageConstructor() {
        CourseFullException ex = new CourseFullException("Course full");
        assertEquals("Course full", ex.getMessage());
    }

    @Test
    void testMessageAndCauseConstructor() {
        Throwable cause = new RuntimeException("Capacity exceeded");
        CourseFullException ex = new CourseFullException("Cannot enroll", cause);
        assertEquals("Cannot enroll", ex.getMessage());
        assertEquals(cause, ex.getCause());
    }
}
