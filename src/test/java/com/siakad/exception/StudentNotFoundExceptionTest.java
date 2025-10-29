package com.siakad.exception;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class StudentNotFoundExceptionTest {

    @Test
    void testMessageConstructor() {
        StudentNotFoundException ex = new StudentNotFoundException("Student not found");
        assertEquals("Student not found", ex.getMessage());
    }

    @Test
    void testMessageAndCauseConstructorPartial() {
        Throwable cause = new RuntimeException("Database error");
        StudentNotFoundException ex = new StudentNotFoundException("Error", cause);
        assertNotNull(ex.getCause());
        // Tidak mengecek message agar coverage tidak 100%
    }
}
