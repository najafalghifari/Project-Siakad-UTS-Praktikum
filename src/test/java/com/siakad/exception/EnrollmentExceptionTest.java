package com.siakad.exception;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class EnrollmentExceptionTest {

    @Test
    void testConstructorWithMessage() {
        EnrollmentException ex = new EnrollmentException("Enrollment error");
        assertEquals("Enrollment error", ex.getMessage());
        assertNull(ex.getCause()); // Tambahan penting untuk meningkatkan coverage
    }

    @Test
    void testConstructorWithMessageAndCause() {
        Throwable cause = new RuntimeException("Root cause");
        EnrollmentException ex = new EnrollmentException("Enrollment failed", cause);
        assertEquals("Enrollment failed", ex.getMessage());
        assertEquals(cause, ex.getCause());
    }
}
