package com.siakad.service;

import com.siakad.model.CourseGrade;
import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class GradeCalculatorTest {

    private final GradeCalculator calculator = new GradeCalculator();

    // =======================
    // TEST calculateGPA()
    // =======================
    @Test
    void testCalculateGPA_NormalCase() {
        List<CourseGrade> grades = Arrays.asList(
                new CourseGrade("CS101", 3, 4.0), // 4 * 3 = 12
                new CourseGrade("CS102", 4, 3.0), // 3 * 4 = 12
                new CourseGrade("CS103", 2, 2.0)  // 2 * 2 = 4
        );
        double result = calculator.calculateGPA(grades);
        assertEquals(3.11, result, 0.01); // 28/9 = 3.111 → dibulatkan 3.11
    }

    @Test
    void testCalculateGPA_EmptyList_ReturnZero() {
        assertEquals(0.0, calculator.calculateGPA(Collections.emptyList()), 0.0);
    }

    @Test
    void testCalculateGPA_NullList_ReturnZero() {
        assertEquals(0.0, calculator.calculateGPA(null), 0.0);
    }

    @Test
    void testCalculateGPA_InvalidGrade_ThrowsException() {
        List<CourseGrade> grades = Arrays.asList(
                new CourseGrade("CS101", 3, -1.0)
        );
        assertThrows(IllegalArgumentException.class, () -> calculator.calculateGPA(grades));
    }

    @Test
    void testCalculateGPA_TotalCreditsZero_ReturnZero() {
        List<CourseGrade> grades = Arrays.asList(
                new CourseGrade("CS101", 0, 4.0)
        );
        assertEquals(0.0, calculator.calculateGPA(grades), 0.0);
    }


    // =======================
    // TEST determineAcademicStatus()
    // =======================
    @Test
    void testDetermineStatus_Semester1_Active() {
        assertEquals("ACTIVE", calculator.determineAcademicStatus(2.5, 1));
    }

    @Test
    void testDetermineStatus_Semester1_Probation() {
        assertEquals("PROBATION", calculator.determineAcademicStatus(1.5, 1));
    }

    @Test
    void testDetermineStatus_Semester3_BranchAll() {
        assertEquals("ACTIVE", calculator.determineAcademicStatus(2.5, 3));
        assertEquals("PROBATION", calculator.determineAcademicStatus(2.1, 3));
        assertEquals("SUSPENDED", calculator.determineAcademicStatus(1.9, 3));
    }

    @Test
    void testDetermineStatus_Semester5_BranchAll() {
        assertEquals("ACTIVE", calculator.determineAcademicStatus(3.0, 5));
        assertEquals("PROBATION", calculator.determineAcademicStatus(2.2, 5));
        assertEquals("SUSPENDED", calculator.determineAcademicStatus(1.0, 5));
    }

    @Test
    void testDetermineStatus_InvalidGPA_ThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> calculator.determineAcademicStatus(4.5, 3));
    }

    @Test
    void testDetermineStatus_InvalidSemester_ThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> calculator.determineAcademicStatus(2.0, 0));
    }


    // =======================
    // TEST calculateMaxCredits()
    // =======================
    @Test
    void testCalculateMaxCredits_AllRanges() {
        assertEquals(24, calculator.calculateMaxCredits(3.5));
        assertEquals(21, calculator.calculateMaxCredits(2.7));
        assertEquals(18, calculator.calculateMaxCredits(2.2));
        assertEquals(15, calculator.calculateMaxCredits(1.5));
    }

    @Test
    void testCalculateMaxCredits_InvalidGPA_ThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> calculator.calculateMaxCredits(-1.0));
    }
}
