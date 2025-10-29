package com.siakad.model;

import org.junit.jupiter.api.Test;
import java.time.LocalDateTime;
import static org.junit.jupiter.api.Assertions.*;

class EnrollmentTest {

    @Test
    void testDefaultConstructor() {
        Enrollment enrollment = new Enrollment();
        assertNull(enrollment.getEnrollmentId());
        assertNull(enrollment.getStudentId());
        assertNull(enrollment.getCourseCode());
        assertNull(enrollment.getEnrollmentDate());
        assertNull(enrollment.getStatus());
    }

    @Test
    void testParameterizedConstructor() {
        LocalDateTime now = LocalDateTime.now();
        Enrollment enrollment = new Enrollment("ENR001", "STU123", "CS101", now, "PENDING");

        assertEquals("ENR001", enrollment.getEnrollmentId());
        assertEquals("STU123", enrollment.getStudentId());
        assertEquals("CS101", enrollment.getCourseCode());
        assertEquals(now, enrollment.getEnrollmentDate());
        assertEquals("PENDING", enrollment.getStatus());
    }

    @Test
    void testSetAndGetEnrollmentId() {
        Enrollment enrollment = new Enrollment();
        enrollment.setEnrollmentId("ENR002");
        assertEquals("ENR002", enrollment.getEnrollmentId());
    }

    @Test
    void testSetAndGetStudentId() {
        Enrollment enrollment = new Enrollment();
        enrollment.setStudentId("STU456");
        assertEquals("STU456", enrollment.getStudentId());
    }
}
