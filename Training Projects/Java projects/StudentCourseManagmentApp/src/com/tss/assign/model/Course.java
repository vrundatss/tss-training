package com.tss.assign.model;

import java.util.Random;

public class Course {
    private static final Random rand = new Random();

    private int courseId;
    private String courseName;
    private double totalFees;
    private double duration;
    private double feesPaid;
//    private double creditedFees = 0;


    public Course(String courseName, double duration , double totalFees) {
        this.courseId = 10 + rand.nextInt(90);
        this.courseName = courseName;
        this.totalFees = totalFees;
        this.duration = duration;
        this.feesPaid = 0;
    }

    public Course(Course original) {
        this.courseId = original.getCourseId();
        this.courseName = original.getCourseName();
        this.duration = original.getDuration();
        this.totalFees = original.getTotalFees();
        this.feesPaid = 0;
    }

    public int getCourseId() {
        return courseId;
    }

    public String getCourseName() {
        return courseName;
    }

    public double getTotalFees() {
        return totalFees;
    }

    public double getDuration() {
        return duration;
    }

    public double getFeesPaid() {
        return feesPaid;
    }

    public void setFeesPaid(double feesPaid) {
        this.feesPaid = feesPaid;
    }

    public double getPendingFees(){

        return (totalFees - feesPaid);
    }

    public void updateCourse(String name, double duration, double fees) {
        this.courseName = name;
        this.duration = duration;
        this.totalFees = fees;
    }


}
