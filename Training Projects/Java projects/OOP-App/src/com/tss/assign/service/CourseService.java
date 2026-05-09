package com.tss.assign.service;

import com.tss.assign.model.Course;

public class CourseService {

    private final Course course;

    public CourseService(Course course) {
        this.course = course;
    }

    public void payFees(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid amount.");
            return;
        }

        double pending = course.getPendingFees();

        if (amount > pending) {
            System.out.println("Amount exceeds pending fees. Pending: " + pending);
            return;
        }

        course.setFeesPaid(course.getFeesPaid() + amount);
        System.out.printf("Payment of %.2f successful for course '%s'. Remaining: %.2f%n",
                amount, course.getCourseName(), course.getPendingFees());
    }

    public void displayCourse() {
        System.out.printf("%-10d %-20s %-15.1f %-10.2f%n",
                course.getCourseId(),
                course.getCourseName(),
                course.getDuration(),
                course.getTotalFees());
    }
}
