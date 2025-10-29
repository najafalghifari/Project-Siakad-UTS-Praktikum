package com.siakad.service;

import com.siakad.exception.*;
import com.siakad.model.Course;
import com.siakad.model.Enrollment;
import com.siakad.model.Student;
import com.siakad.repository.CourseRepository;
import com.siakad.repository.StudentRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit Test menggunakan MOCK (Mockito) untuk EnrollmentService
 */
@ExtendWith(MockitoExtension.class)
class EnrollmentServiceMockTest {

    @Mock
    StudentRepository studentRepository;

    @Mock
    CourseRepository courseRepository;

    @Mock
    NotificationService notificationService;

    @Mock
    GradeCalculator gradeCalculator;

    @InjectMocks
    EnrollmentService enrollmentService;

    @Test
    void enrollCourse_success_callsDependencies() {
        // Arrange
        Student student = new Student("s1", "Budi", "budi@example.com", "TI", 4, 3.5, "ACTIVE");
        Course course = new Course("IF201", "Algoritma", 3, 40, 10, "Dr. Andi");

        when(studentRepository.findById("s1")).thenReturn(student);
        when(courseRepository.findByCourseCode("IF201")).thenReturn(course);
        when(courseRepository.isPrerequisiteMet("s1", "IF201")).thenReturn(true);

        // Act
        Enrollment result = enrollmentService.enrollCourse("s1", "IF201");

        // Assert
        assertNotNull(result);
        assertEquals("APPROVED", result.getStatus());
        verify(studentRepository, times(1)).findById("s1");
        verify(courseRepository, times(1)).findByCourseCode("IF201");
        verify(courseRepository, times(1)).update(any(Course.class));
        verify(notificationService, times(1))
                .sendEmail(eq("budi@example.com"), anyString(), contains("Algoritma"));
    }

    @Test
    void enrollCourse_studentNotFound_throwsException() {
        when(studentRepository.findById("s1")).thenReturn(null);

        assertThrows(StudentNotFoundException.class, () ->
                enrollmentService.enrollCourse("s1", "IF201"));

        verify(notificationService, never()).sendEmail(any(), any(), any());
    }

    @Test
    void enrollCourse_courseNotFound_throwsException() {
        Student student = new Student("s1", "Budi", "budi@example.com", "TI", 4, 3.2, "ACTIVE");
        when(studentRepository.findById("s1")).thenReturn(student);
        when(courseRepository.findByCourseCode("IF201")).thenReturn(null);

        assertThrows(CourseNotFoundException.class, () ->
                enrollmentService.enrollCourse("s1", "IF201"));

        verify(notificationService, never()).sendEmail(any(), any(), any());
    }

    @Test
    void enrollCourse_courseFull_throwsException() {
        Student student = new Student("s1", "Budi", "budi@example.com", "TI", 4, 3.2, "ACTIVE");
        Course fullCourse = new Course("IF201", "Algoritma", 3, 40, 40, "Dr. Andi");

        when(studentRepository.findById("s1")).thenReturn(student);
        when(courseRepository.findByCourseCode("IF201")).thenReturn(fullCourse);

        assertThrows(CourseFullException.class, () ->
                enrollmentService.enrollCourse("s1", "IF201"));

        verify(notificationService, never()).sendEmail(any(), any(), any());
    }

    @Test
    void enrollCourse_prerequisiteNotMet_throwsException() {
        Student student = new Student("s1", "Budi", "budi@example.com", "TI", 4, 3.2, "ACTIVE");
        Course course = new Course("IF201", "Algoritma", 3, 40, 10, "Dr. Andi");

        when(studentRepository.findById("s1")).thenReturn(student);
        when(courseRepository.findByCourseCode("IF201")).thenReturn(course);
        when(courseRepository.isPrerequisiteMet("s1", "IF201")).thenReturn(false);

        assertThrows(PrerequisiteNotMetException.class, () ->
                enrollmentService.enrollCourse("s1", "IF201"));

        verify(notificationService, never()).sendEmail(any(), any(), any());
    }
}