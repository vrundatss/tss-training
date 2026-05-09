package com.tss.StudentCourseApp.repository;

import com.tss.StudentCourseApp.entity.Enrollment;

import java.util.List;

public interface EnrollmentRepository {
    List<Enrollment>  getAllEnrollments();
    void assignCourseToStudent(Enrollment enrollment);

    void getCoursesByStudentId(int student_id);
    void getStudentsByCourse(int courseId);

    void payCourseFee(int studentId, int courseId , double amount);
}
