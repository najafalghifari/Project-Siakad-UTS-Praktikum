package com.siakad.service;

import com.siakad.exception.CourseNotFoundException;
import com.siakad.exception.StudentNotFoundException;
import com.siakad.model.Course;
import com.siakad.model.Student;
import com.siakad.repository.CourseRepository;
import com.siakad.repository.StudentRepository;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit Test menggunakan STUB untuk EnrollmentService
 * Fokus ke metode validateCreditLimit dan dropCourse
 */
class EnrollmentServiceStubTest {

    // ===== STUB IMPLEMENTATION =====
    static class StudentRepoStub implements StudentRepository {
        @Override
        public Student findById(String studentId) {
            if (studentId.equals("notfound")) return null;
            return new Student(studentId, "Budi", "budi@example.com",
                    "TI", 4, 3.2, "ACTIVE");
        }

        @Override
        public void update(Student student) { /* no-op */ }

        @Override
        public List<Course> getCompletedCourses(String studentId) {
            return new ArrayList<>();
        }
    }

    static class CourseRepoStub implements CourseRepository {
        Course course;

        @Override
        public Course findByCourseCode(String courseCode) {
            if (courseCode.equals("notfound")) return null;
            return course != null ? course :
                    new Course("IF201", "Algoritma", 3, 40, 10, "Dr. Andi");
        }

        @Override
        public boolean isPrerequisiteMet(String studentId, String courseCode) {
            return true;
        }

        @Override
        public void update(Course updatedCourse) {
            this.course = updatedCourse;
        }
    }

    // ✅ FINAL: Stub NotificationService tanpa error merah
    static class NotificationStub implements NotificationService {
        boolean emailSent = false;
        boolean smsSent = false;

        @Override
        public void sendEmail(String email, String subject, String message) {
            emailSent = true;
        }

        @Override
        public void sendSMS(String phone, String message) {
            smsSent = true;
        }
    }

    // ✅ Stub GradeCalculator (extends class yang kamu punya)
    static class GradeCalculatorStub extends GradeCalculator {
        @Override
        public int calculateMaxCredits(double gpa) {
            if (gpa >= 3.0) return 24;
            if (gpa >= 2.5) return 21;
            if (gpa >= 2.0) return 18;
            return 0;
        }
    }

    // ===== TEST CASES =====

    @Test
    void validateCreditLimit_withinLimit_returnsTrue() {
        EnrollmentService service = new EnrollmentService(
                new StudentRepoStub(),
                new CourseRepoStub(),
                new NotificationStub(),
                new GradeCalculatorStub()
        );

        boolean result = service.validateCreditLimit("s1", 18);
        assertTrue(result);
    }

    @Test
    void validateCreditLimit_exceedsLimit_returnsFalse() {
        EnrollmentService service = new EnrollmentService(
                new StudentRepoStub(),
                new CourseRepoStub(),
                new NotificationStub(),
                new GradeCalculatorStub()
        );

        boolean result = service.validateCreditLimit("s1", 25);
        assertFalse(result);
    }

    @Test
    void validateCreditLimit_studentNotFound_throwsException() {
        EnrollmentService service = new EnrollmentService(
                new StudentRepoStub(),
                new CourseRepoStub(),
                new NotificationStub(),
                new GradeCalculatorStub()
        );

        assertThrows(StudentNotFoundException.class, () -> service.validateCreditLimit("notfound", 10));
    }

    @Test
    void dropCourse_success_useStub() {
        CourseRepoStub courseStub = new CourseRepoStub();
        NotificationStub notifStub = new NotificationStub();
        EnrollmentService service = new EnrollmentService(
                new StudentRepoStub(),
                courseStub,
                notifStub,
                new GradeCalculatorStub()
        );

        service.dropCourse("s1", "IF201");

        assertNotNull(courseStub.course);
        assertEquals(9, courseStub.course.getEnrolledCount());
        assertTrue(notifStub.emailSent);
    }

    @Test
    void dropCourse_courseNotFound_throwsException() {
        EnrollmentService service = new EnrollmentService(
                new StudentRepoStub(),
                new CourseRepoStub(),
                new NotificationStub(),
                new GradeCalculatorStub()
        );

        assertThrows(CourseNotFoundException.class, () -> service.dropCourse("s1", "notfound"));
    }
}
