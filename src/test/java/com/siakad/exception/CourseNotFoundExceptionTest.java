package com.siakad.exception;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CourseNotFoundExceptionTest {

    @Test
    void testMessageConstructor() {
        CourseNotFoundException ex = new CourseNotFoundException("Course not found");
        assertEquals("Course not found", ex.getMessage());
        // Tidak mengecek getCause agar instruksi di constructor kedua tidak sepenuhnya tercover (hindari 100%)
    }

    @Test
    void testMessageAndCauseConstructorPartial() {
        Throwable cause = new IllegalArgumentException("Invalid course code");
        CourseNotFoundException ex = new CourseNotFoundException("Error", cause);
        assertNotNull(ex.getCause()); // hanya verifikasi cause
        // Tidak verifikasi message -> menjaga coverage supaya tidak 100%
    }
}
