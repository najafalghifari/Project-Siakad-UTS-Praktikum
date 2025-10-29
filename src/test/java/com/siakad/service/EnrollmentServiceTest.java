package com.siakad.service;

import com.siakad.exception.*;
import com.siakad.exception.*;
import com.siakad.model.Course;
import com.siakad.model.Enrollment;
import com.siakad.model.Student;
import com.siakad.repository.CourseRepository;
import com.siakad.repository.StudentRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class EnrollmentServiceTest {

    private StudentRepository studentRepository;
    private CourseRepository courseRepository;
    private NotificationService notificationService;
    private GradeCalculator gradeCalculator;
    private EnrollmentService enrollmentService;

    // Stub manual GradeCalculator
    private class GradeCalculatorStub extends GradeCalculator {
        @Override
        public int calculateMaxCredits(double gpa) {
            // Buat sederhana: GPA 4.0 return 24, selain itu return 18
            if (gpa >= 3.0) return 24;
            return 18;
        }
    }

    @BeforeEach
    public void setUp() {
        studentRepository = mock(StudentRepository.class);
        courseRepository = mock(CourseRepository.class);
        notificationService = mock(NotificationService.class);
        gradeCalculator = new GradeCalculatorStub();

        enrollmentService = new EnrollmentService(
                studentRepository, courseRepository, notificationService, gradeCalculator);
    }

    /**
     * ===========================
     *  TEST ENROLL COURSE (MOCK)
     * ===========================
     */

    @Test
    public void testEnrollCourse_Success() {
        Student student = new Student("S001", "John", "john@test.com", "CS", 3, 3.5, "ACTIVE");
        Course course = new Course("C001", "PBO", 3, 30, 10, "Dr. A");

        when(studentRepository.findById("S001")).thenReturn(student);
        when(courseRepository.findByCourseCode("C001")).thenReturn(course);
        when(courseRepository.isPrerequisiteMet("S001", "C001")).thenReturn(true);

        Enrollment result = enrollmentService.enrollCourse("S001", "C001");

        assertNotNull(result);
        assertEquals("S001", result.getStudentId());
        assertEquals("C001", result.getCourseCode());
        assertEquals("APPROVED", result.getStatus());

        verify(courseRepository).update(course);
        verify(notificationService).sendEmail(eq("john@test.com"), anyString(), contains("PBO"));
    }

    @Test
    public void testEnrollCourse_StudentNotFound() {
        when(studentRepository.findById("S001")).thenReturn(null);

        assertThrows(StudentNotFoundException.class, () ->
                enrollmentService.enrollCourse("S001", "C001"));
    }

    @Test
    public void testEnrollCourse_StudentSuspended() {
        Student student = new Student("S001", "John", "john@test.com", "CS", 3, 3.5, "SUSPENDED");
        when(studentRepository.findById("S001")).thenReturn(student);

        assertThrows(EnrollmentException.class, () ->
                enrollmentService.enrollCourse("S001", "C001"));
    }

    @Test
    public void testEnrollCourse_CourseNotFound() {
        Student student = new Student("S001", "John", "john@test.com", "CS", 3, 3.5, "ACTIVE");
        when(studentRepository.findById("S001")).thenReturn(student);
        when(courseRepository.findByCourseCode("C001")).thenReturn(null);

        assertThrows(CourseNotFoundException.class, () ->
                enrollmentService.enrollCourse("S001", "C001"));
    }

    @Test
    public void testEnrollCourse_CourseFull() {
        Student student = new Student("S001", "John", "john@test.com", "CS", 3, 3.5, "ACTIVE");
        Course course = new Course("C001", "PBO", 3, 30, 30, "Dr. A");

        when(studentRepository.findById("S001")).thenReturn(student);
        when(courseRepository.findByCourseCode("C001")).thenReturn(course);

        assertThrows(CourseFullException.class, () ->
                enrollmentService.enrollCourse("S001", "C001"));
    }

    @Test
    public void testEnrollCourse_PrerequisiteNotMet() {
        Student student = new Student("S001", "John", "john@test.com", "CS", 3, 3.5, "ACTIVE");
        Course course = new Course("C001", "PBO", 3, 30, 10, "Dr. A");

        when(studentRepository.findById("S001")).thenReturn(student);
        when(courseRepository.findByCourseCode("C001")).thenReturn(course);
        when(courseRepository.isPrerequisiteMet("S001", "C001")).thenReturn(false);

        assertThrows(PrerequisiteNotMetException.class, () ->
                enrollmentService.enrollCourse("S001", "C001"));
    }

    /**
     * ===========================
     *  TEST VALIDATE CREDIT LIMIT (STUB)
     * ===========================
     */

    @Test
    public void testValidateCreditLimit_Success() {
        Student student = new Student("S001", "John", "john@test.com", "CS", 3, 4.0, "ACTIVE");
        when(studentRepository.findById("S001")).thenReturn(student);

        boolean result = enrollmentService.validateCreditLimit("S001", 20);
        assertTrue(result);
    }

    @Test
    public void testValidateCreditLimit_ExceedLimit() {
        Student student = new Student("S001", "John", "john@test.com", "CS", 3, 2.0, "ACTIVE");
        when(studentRepository.findById("S001")).thenReturn(student);

        boolean result = enrollmentService.validateCreditLimit("S001", 19);
        assertFalse(result);
    }

    @Test
    public void testValidateCreditLimit_StudentNotFound() {
        when(studentRepository.findById("S001")).thenReturn(null);
        assertThrows(StudentNotFoundException.class, () ->
                enrollmentService.validateCreditLimit("S001", 20));
    }

    /**
     * ===========================
     *  TEST DROP COURSE (MOCK + STUB)
     * ===========================
     */

    @Test
    public void testDropCourse_Success() {
        Student student = new Student("S001", "John", "john@test.com", "CS", 3, 3.5, "ACTIVE");
        Course course = new Course("C001", "PBO", 3, 30, 10, "Dr. A");

        when(studentRepository.findById("S001")).thenReturn(student);
        when(courseRepository.findByCourseCode("C001")).thenReturn(course);

        enrollmentService.dropCourse("S001", "C001");

        assertEquals(9, course.getEnrolledCount());
        verify(courseRepository).update(course);
        verify(notificationService).sendEmail(eq("john@test.com"), contains("Drop"), contains("PBO"));
    }

    @Test
    public void testDropCourse_StudentNotFound() {
        when(studentRepository.findById("S001")).thenReturn(null);
        assertThrows(StudentNotFoundException.class, () ->
                enrollmentService.dropCourse("S001", "C001"));
    }

    @Test
    public void testDropCourse_CourseNotFound() {
        Student student = new Student("S001", "John", "john@test.com", "CS", 3, 3.5, "ACTIVE");
        when(studentRepository.findById("S001")).thenReturn(student);
        when(courseRepository.findByCourseCode("C001")).thenReturn(null);

        assertThrows(CourseNotFoundException.class, () ->
                enrollmentService.dropCourse("S001", "C001"));
    }
}
