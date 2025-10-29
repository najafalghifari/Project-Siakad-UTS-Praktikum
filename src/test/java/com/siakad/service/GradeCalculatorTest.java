package com.siakad.service;

import com.siakad.model.CourseGrade;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class GradeCalculatorTest {

    private final GradeCalculator calculator = new GradeCalculator();

    // ======================= TEST calculateGPA() =======================

    @Test
    void testCalculateGPA_Normal() {
        List<CourseGrade> grades = Arrays.asList(
                new CourseGrade("CS101", 3, 4.0), // A
                new CourseGrade("CS102", 2, 3.0)  // B
        );
        double expected = (4.0 * 3 + 3.0 * 2) / 5.0; // (12 + 6) / 5 = 3.6
        double result = calculator.calculateGPA(grades);
        assertEquals(expected, result);
    }

    @Test
    void testCalculateGPA_EmptyList() {
        List<CourseGrade> grades = List.of();
        assertEquals(0.0, calculator.calculateGPA(grades));
    }

    @Test
    void testCalculateGPA_InvalidGrade_ThrowsException() {
        List<CourseGrade> grades = List.of(
                new CourseGrade("CS999", 3, 5.0) // invalid, >4.0
        );
        assertThrows(IllegalArgumentException.class, () -> calculator.calculateGPA(grades));
    }

    @Test
    void testCalculateGPA_ZeroCredits() {
        List<CourseGrade> grades = List.of(
                new CourseGrade("CS999", 0, 4.0)
        );
        assertEquals(0.0, calculator.calculateGPA(grades));
    }

    // ======================= TEST determineAcademicStatus() =======================

    @ParameterizedTest
    @CsvSource({
            "1, 2.0, ACTIVE",
            "1, 1.9, PROBATION",
            "3, 2.3, ACTIVE",     // ✅ diperbaiki
            "3, 1.9, SUSPENDED",
            "5, 2.6, ACTIVE",
            "5, 2.3, PROBATION",
            "5, 1.9, SUSPENDED"
    })

    void testDetermineAcademicStatus(int semester, double gpa, String expectedStatus) {
        assertEquals(expectedStatus, calculator.determineAcademicStatus(gpa, semester));
    }

    @Test
    void testDetermineAcademicStatus_InvalidSemester() {
        // Semester tidak valid (<1)
        assertThrows(IllegalArgumentException.class,
                () -> calculator.determineAcademicStatus(3.0, 0));
    }

    @Test
    void testDetermineAcademicStatus_InvalidGPA() {
        // GPA tidak valid (<0 atau >4)
        assertThrows(IllegalArgumentException.class,
                () -> calculator.determineAcademicStatus(-1.0, 1));
    }

    // ======================= TEST calculateMaxCredits() =======================

    @ParameterizedTest
    @CsvSource({
            "3.5, 24",
            "2.7, 21",
            "2.3, 18",
            "1.5, 15"
    })
    void testCalculateMaxCredits(double gpa, int expectedCredits) {
        assertEquals(expectedCredits, calculator.calculateMaxCredits(gpa));
    }

    @Test
    void testCalculateMaxCredits_InvalidGPA() {
        assertThrows(IllegalArgumentException.class,
                () -> calculator.calculateMaxCredits(-1.0));
    }

    @Test
    void testDetermineAcademicStatus_BoundaryConditions() {
        GradeCalculator calculator = new GradeCalculator();

        // Semester 1-2
        assertEquals("PROBATION", calculator.determineAcademicStatus(1.99, 1));
        assertEquals("ACTIVE", calculator.determineAcademicStatus(2.0, 2));

        // Semester 3-4
        assertEquals("PROBATION", calculator.determineAcademicStatus(2.24, 3));
        assertEquals("ACTIVE", calculator.determineAcademicStatus(2.25, 4));
        assertEquals("SUSPENDED", calculator.determineAcademicStatus(1.99, 3));

        // Semester 5+
        assertEquals("PROBATION", calculator.determineAcademicStatus(2.49, 5));
        assertEquals("ACTIVE", calculator.determineAcademicStatus(2.5, 5));
        assertEquals("SUSPENDED", calculator.determineAcademicStatus(1.99, 6));
    }

    @Test
    void testCalculateMaxCredits_Boundary() {
        GradeCalculator calculator = new GradeCalculator();

        assertEquals(24, calculator.calculateMaxCredits(3.0));
        assertEquals(21, calculator.calculateMaxCredits(2.5));
        assertEquals(18, calculator.calculateMaxCredits(2.0));
        assertEquals(15, calculator.calculateMaxCredits(1.99));
    }
}
