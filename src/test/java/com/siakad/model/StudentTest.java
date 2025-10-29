package com.siakad.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class StudentTest {

    @Test
    void testDefaultConstructor() {
        Student student = new Student();
        assertNull(student.getStudentId());
        assertNull(student.getName());
        assertNull(student.getEmail());
        assertNull(student.getMajor());
        assertEquals(0, student.getSemester());
        assertEquals(0.0, student.getGpa());
        assertNull(student.getAcademicStatus());
    }

    @Test
    void testParameterizedConstructor() {
        Student student = new Student("S001", "John Doe", "john@example.com", "Computer Science",
                3, 3.5, "ACTIVE");

        assertEquals("S001", student.getStudentId());
        assertEquals("John Doe", student.getName());
        assertEquals("john@example.com", student.getEmail());
        assertEquals("Computer Science", student.getMajor());
        assertEquals(3, student.getSemester());
        assertEquals(3.5, student.getGpa());
        assertEquals("ACTIVE", student.getAcademicStatus());
    }

    @Test
    void testSetAndGetStudentId() {
        Student student = new Student();
        student.setStudentId("S002");
        assertEquals("S002", student.getStudentId());
    }

    @Test
    void testSetAndGetName() {
        Student student = new Student();
        student.setName("Alice");
        assertEquals("Alice", student.getName());
    }

    @Test
    void testSetAndGetEmail() {
        Student student = new Student();
        student.setEmail("alice@example.com");
        assertEquals("alice@example.com", student.getEmail());
    }

    @Test
    void testSetAndGetMajor() {
        Student student = new Student();
        student.setMajor("Information Systems");
        assertEquals("Information Systems", student.getMajor());
    }

    @Test
    void testSetAndGetSemester() {
        Student student = new Student();
        student.setSemester(4);
        assertEquals(4, student.getSemester());
    }

    @Test
    void testSetAndGetGpa() {
        Student student = new Student();
        student.setGpa(3.8);
        assertEquals(3.8, student.getGpa());
    }

    @Test
    void testSetAndGetAcademicStatus() {
        Student student = new Student();
        student.setAcademicStatus("PROBATION");
        assertEquals("PROBATION", student.getAcademicStatus());
    }
}
