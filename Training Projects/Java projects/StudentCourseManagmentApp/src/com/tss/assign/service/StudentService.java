package com.tss.assign.service;

import com.tss.assign.model.Course;
import com.tss.assign.model.Student;

public class StudentService {

    private static final int MAX_ALLOWED_COURSES = 3;
    private static final int REFUND_70 = 70;
    private static final int REFUND_40 = 40;

    private Student student;

    public StudentService(Student student) {
        this.student = student;
    }

    public void registerCourse(Course course) {
        Course[] registeredCourses = student.getRegisteredCourses();
        int courseCount = student.getCourseCount();

        if (courseCount >= MAX_ALLOWED_COURSES) {
            System.out.println("Maximum " + MAX_ALLOWED_COURSES +" courses can be registered per student.");
            return;
        }

        for (int i = 0; i < courseCount; i++) {
            if (registeredCourses[i].getCourseId() == course.getCourseId() ||
                    registeredCourses[i].getCourseName().equalsIgnoreCase(course.getCourseName())) {
                System.out.println("Student already registered for course: " + course.getCourseName());
                return;
            }
        }

        registeredCourses[courseCount] = course;
        student.incrementCourseCount();
        System.out.println("Course registered successfully: " + course.getCourseName());
    }



    public boolean unenrollCourse(Course course) {
        Course[] registeredCourses = student.getRegisteredCourses();
        int courseCount = student.getCourseCount();

        int courseId= course.getCourseId();

        for (int i = 0; i < courseCount; i++) {
            if (registeredCourses[i].getCourseId() == courseId) {
                for (int j = i; j < courseCount - 1; j++) {
                    registeredCourses[j] = registeredCourses[j + 1];
                }
                registeredCourses[courseCount - 1] = null;
                student.decrementCourseCount();
                System.out.println("Course with ID " + courseId + " has been unenrolled.");

                double feesPaid = course.getFeesPaid();
                double totalFees = course.getTotalFees();

                if (feesPaid > 0) {
                    double refundAmount;

                    if (feesPaid > totalFees / 2) {
                        refundAmount = feesPaid * ((double) REFUND_70 / 100);
                        System.out.printf("Refunding "+ REFUND_70 +"%% of fees paid (%.2f). \nAmount refunded: %.2f%n", feesPaid, refundAmount);
                        course.setFeesPaid(0);

                    } else {
                        refundAmount = feesPaid * ((double) REFUND_40 / 100);
                        System.out.printf("Refunding "+ REFUND_40 + "%% of fees paid (%.2f). \nAmount refunded: %.2f%n", feesPaid, refundAmount);
                        course.setFeesPaid(0);
                    }

                } else {
                    System.out.println("No fees paid for this course. No refund applicable.");
                }

//                double creditedFees = course.getFeesPaid();
//                course.setCreditedFees(creditedFees);
//
//                System.out.println("Credited fees : " + creditedFees);
                return true;
            }
        }

        System.out.println("No course found with ID " + courseId + " for this student.");
        return false;
    }

//    public void payFees(int courseId, double amount) {
//        if (amount <= 0) {
//            System.out.println("Invalid amount.");
//            return;
//        }
//
//        Course[] registeredCourses = student.getRegisteredCourses();
//        int courseCount = student.getCourseCount();
//
//        for (int i = 0; i < courseCount; i++) {
//            Course c = registeredCourses[i];
//            if (c.getCourseId() == courseId) {
//                double pending = c.getPendingFees();
//                if (amount > pending) {
//                    System.out.println("Amount exceeds pending fees. Pending: " + pending);
//                    return;
//                }
//                c.payFees(amount);
//                System.out.println("Payment successful for course " + c.getCourseName());
//                return;
//            }
//        }
//
//        System.out.println("No course found with ID " + courseId + " for this student.");
//    }

    public double getPendingFees() {
        double pending = 0;
        Course[] registeredCourses = student.getRegisteredCourses();
        int courseCount = student.getCourseCount();

        for (int i = 0; i < courseCount; i++) {
            pending += registeredCourses[i].getPendingFees();
        }
        return pending;
    }

    public void updateRegisteredCourse(Course updatedCourse) {
        Course[] registeredCourses = student.getRegisteredCourses();
        int courseCount = student.getCourseCount();

        for (int i = 0; i < courseCount; i++) {
            if (registeredCourses[i].getCourseId() == updatedCourse.getCourseId()) {

                double paidBefore = registeredCourses[i].getTotalFees() - registeredCourses[i].getPendingFees();
                registeredCourses[i] = updatedCourse;

                double newPending = updatedCourse.getTotalFees() - paidBefore;
                if (newPending < 0)
                    newPending = 0;
            }
        }
    }

    public void displayAllDetails() {
        System.out.printf("%-8d %-20s %-30s %-15.2f %-15.2f\n",
                student.getId(),
                student.getName(),
                getRegisteredCoursesNames(),
                getTotalFeesPaid(),
                getTotalFees());
    }

    private String getRegisteredCoursesNames() {
        Course[] registeredCourses = student.getRegisteredCourses();
        int courseCount = student.getCourseCount();

        if (courseCount == 0) {
            return "No courses";
        }

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < courseCount; i++) {
            sb.append(registeredCourses[i].getCourseName());
            if (i < courseCount - 1) sb.append(", ");
        }
        return sb.toString();
    }

    private double getTotalFees() {
        double total = 0;
        Course[] registeredCourses = student.getRegisteredCourses();
        int courseCount = student.getCourseCount();

        for (int i = 0; i < courseCount; i++) {
            total += registeredCourses[i].getTotalFees();
        }
        return total;
    }

    private double getTotalFeesPaid() {
        double paid = 0;
        Course[] registeredCourses = student.getRegisteredCourses();
        int courseCount = student.getCourseCount();

        for (int i = 0; i < courseCount; i++) {
            paid += (registeredCourses[i].getTotalFees() - registeredCourses[i].getPendingFees());
        }
        return paid;
    }
}
