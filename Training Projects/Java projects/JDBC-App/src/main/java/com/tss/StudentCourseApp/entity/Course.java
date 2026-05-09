package com.tss.StudentCourseApp.entity;

public class Course {
    private Integer courseId;
    private String courseName;
    private Double fees;

    public Course( String courseName, Double fees) {
//        this.courseId = courseId;
        this.courseName = courseName;
        this.fees = fees;
    }

    public Integer getCourseId() {
        return courseId;
    }

    public void setCourseId(Integer courseId) {
        this.courseId = courseId;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public Double getFees() {
        return fees;
    }

    public void setFees(Double fees) {
        this.fees = fees;
    }

    @Override
    public String toString() {
        return "Course{" +
                "courseId=" + courseId +
                ", courseName='" + courseName + '\'' +
                ", fees=" + fees +
                '}';
    }
}
