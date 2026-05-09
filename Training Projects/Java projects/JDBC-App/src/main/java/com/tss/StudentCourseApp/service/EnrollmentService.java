package com.tss.StudentCourseApp.service;

import com.tss.StudentCourseApp.entity.Enrollment;
import com.tss.StudentCourseApp.repository.EnrollmentRepository;
import com.tss.StudentCourseApp.repository.EnrollmentRepositoryImpl;
import java.util.*;

public class EnrollmentService {
    private EnrollmentRepository enrollmentRepo = new EnrollmentRepositoryImpl();

    public List<Enrollment> getAllEnrollments(){
        return  enrollmentRepo.getAllEnrollments();
    }

    public void getCoursesByStudentId(int studentId) {
        enrollmentRepo.getCoursesByStudentId(studentId);
    }

    public void getStudentsByCourse(int courseId){
        enrollmentRepo.getStudentsByCourse(courseId);
    }

    public void assignCourseToStudent(int studentId, int courseId ){
        Enrollment enrollment  = new Enrollment(studentId , courseId);
        enrollmentRepo.assignCourseToStudent(enrollment);
    }

    public void payCourseFee(int studentId, int courseId , double amount) {
        enrollmentRepo.payCourseFee(studentId , courseId , amount);
    }
}
