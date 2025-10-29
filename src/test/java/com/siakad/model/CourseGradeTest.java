package com.siakad.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CourseGradeTest {

    @Test
    void testDefaultConstructor() {
        CourseGrade grade = new CourseGrade();
        // Default constructor does not initialize fields, so they should be default values
        assertNull(grade.getCourseCode());
        assertEquals(0, grade.getCredits());
        assertEquals(0.0, grade.getGradePoint());
    }

    @Test
    void testParameterizedConstructor() {
        CourseGrade grade = new CourseGrade("CS101", 3, 4.0);
        assertEquals("CS101", grade.getCourseCode());
        assertEquals(3, grade.getCredits());
        assertEquals(4.0, grade.getGradePoint());
    }

    @Test
    void testSetAndGetCourseCode() {
        CourseGrade grade = new CourseGrade();
        grade.setCourseCode("CS102");
        assertEquals("CS102", grade.getCourseCode());
    }

    @Test
    void testSetAndGetCredits() {
        CourseGrade grade = new CourseGrade();
        grade.setCredits(4);
        assertEquals(4, grade.getCredits());
    }

    @Test
    void testSetAndGetGradePoint() {
        CourseGrade grade = new CourseGrade();
        grade.setGradePoint(3.5);
        assertEquals(3.5, grade.getGradePoint());
    }
}
