package com.tss.StudentCourseApp.test;


import com.tss.StudentCourseApp.controller.CourseController;
import com.tss.StudentCourseApp.controller.EnrollmentController;
import com.tss.StudentCourseApp.controller.StudentController;

import java.util.Scanner;

public class AppMenu {

    private StudentController studentController = new StudentController();
    private CourseController courseController = new CourseController();
    private EnrollmentController enrollmentController = new EnrollmentController();
    private Scanner scanner = new Scanner(System.in);

    public void startMenu() {
        boolean exit = false;

        while (!exit) {
            System.out.println("\n===== STUDENT COURSE MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. Add Course");
            System.out.println("3. Assign Course to Student");
            System.out.println("4. Read all students");
            System.out.println("5. Read all courses");
            System.out.println("6. Read students of a particular course");
            System.out.println("7. Read courses of a particular student");
            System.out.println("8. View All Enrollments");
            System.out.println("9. Pay Course Fees ");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");

            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    studentController.addNewStudent();
                    break;
                case 2:
                    courseController.addNewCourse();
                    break;
                case 3:
                    enrollmentController.enrollStudentInCourse();
                    break;
                case 4:
                    studentController.realAllStudents();
                    break;
                case 5:
                    courseController.realAllCourses();
                    break;
                case 6:
                    enrollmentController.getStudentsByCourse();
                    break;
                case 7:
                    enrollmentController.getCoursesByStudentId();
                    break;
                case 8:
                    enrollmentController.viewAllEnrollments();
                    break;

                case 9:
                    enrollmentController.payCourseFee();
                    break;
                case 0:
                    exit = true;
                    System.out.println("Exiting the system.....");
                    break;
                default:
                    System.out.println("Invalid choice....Please enter a number between 0 and 8.");
            }
        }
    }
}
