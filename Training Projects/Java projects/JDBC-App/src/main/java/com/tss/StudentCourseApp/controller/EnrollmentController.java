package com.tss.StudentCourseApp.controller;

import com.tss.StudentCourseApp.entity.Enrollment;
import com.tss.StudentCourseApp.service.EnrollmentService;

import java.util.*;

public class EnrollmentController {

    Scanner scanner = new Scanner(System.in);
    EnrollmentService enrollmentService = new EnrollmentService();

    public void enrollStudentInCourse(){
        System.out.print("Enter Student ID : ");
        int studentId = scanner.nextInt();

        System.out.print("Enter Course ID : ");
        int courseId = scanner.nextInt();

        enrollmentService.assignCourseToStudent(studentId , courseId);
    }

    public void getCoursesByStudentId() {
        System.out.print("Enter Student ID: ");
        int studentId = scanner.nextInt();
        enrollmentService.getCoursesByStudentId(studentId);
    }

    public void getStudentsByCourse() {
        System.out.print("Enter Course ID: ");
        int courseId = scanner.nextInt();
        enrollmentService.getStudentsByCourse(courseId);
    }

    public void viewAllEnrollments() {
        System.out.println("\n*** All Enrollments ***");

        List<Enrollment> enrollments = enrollmentService.getAllEnrollments();

//        if (enrollments == null || enrollments.isEmpty()) {
//            System.out.println("No enrollments found in the database.");
//
//        } else {
//            for (Enrollment enrollment : enrollments) {
//
//                System.out.println("Student ID: " + enrollment.getStudentId() +
//                        " is enrolled in Course ID: " + enrollment.getCourseId());
//            }
//        }
        System.out.println("----------------------------------------------\n");
    }

    public void payCourseFee() {
        System.out.print("Enter Student ID : ");
        int studentId = scanner.nextInt();

        System.out.print("Enter Course ID : ");
        int courseId = scanner.nextInt();

        System.out.print("Enter amount to pay : ");
        double amount = scanner.nextDouble();

        enrollmentService.payCourseFee(studentId , courseId , amount);
    }
}
