package com.siakad.model;

import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class CourseTest {

    @Test
    void testDefaultConstructor() {
        Course course = new Course();
        assertNotNull(course.getPrerequisites(), "Prerequisite list should be initialized");
        assertEquals(0, course.getPrerequisites().size());
    }

    @Test
    void testParameterizedConstructor() {
        Course course = new Course("CS101", "Algorithms", 3, 40, 10, "Dr. John");
        assertEquals("CS101", course.getCourseCode());
        assertEquals("Algorithms", course.getCourseName());
        assertEquals(3, course.getCredits());
        assertEquals(40, course.getCapacity());
        assertEquals(10, course.getEnrolledCount());
        assertEquals("Dr. John", course.getLecturer());
        assertNotNull(course.getPrerequisites());
        assertEquals(0, course.getPrerequisites().size());
    }

    @Test
    void testSettersAndGetters() {
        Course course = new Course();
        course.setCourseCode("CS102");
        course.setCourseName("Data Structures");
        course.setCredits(4);
        course.setCapacity(50);
        course.setEnrolledCount(15);
        course.setLecturer("Prof. Smith");

        assertEquals("CS102", course.getCourseCode());
        assertEquals("Data Structures", course.getCourseName());
        assertEquals(4, course.getCredits());
        assertEquals(50, course.getCapacity());
        assertEquals(15, course.getEnrolledCount());
        assertEquals("Prof. Smith", course.getLecturer());
    }

    @Test
    void testSetAndGetPrerequisites() {
        Course course = new Course();
        List<String> prerequisites = new ArrayList<>();
        prerequisites.add("MATH101");
        prerequisites.add("CS100");

        course.setPrerequisites(prerequisites);
        assertEquals(2, course.getPrerequisites().size());
        assertTrue(course.getPrerequisites().contains("MATH101"));
        assertTrue(course.getPrerequisites().contains("CS100"));
    }

    @Test
    void testAddPrerequisite() {
        Course course = new Course();
        course.addPrerequisite("CS200");
        course.addPrerequisite("CS300");

        assertEquals(2, course.getPrerequisites().size());
        assertEquals("CS200", course.getPrerequisites().get(0));
        assertEquals("CS300", course.getPrerequisites().get(1));
    }

    @Test
    void testAddPrerequisiteWhenNullList() {
        Course course = new Course();
        course.setPrerequisites(null); // memaksa prerequisites ke null
        course.addPrerequisite("CS999");
        assertNotNull(course.getPrerequisites());
        assertEquals(1, course.getPrerequisites().size());
        assertEquals("CS999", course.getPrerequisites().get(0));
    }
}
