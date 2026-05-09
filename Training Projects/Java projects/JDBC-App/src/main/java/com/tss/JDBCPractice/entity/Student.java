package com.tss.JDBCPractice.entity;

import java.util.*;

public class Student {
    private int studentId;
    private String fullName;
    private int age;
    private String email;

    public Student(int studentId, String fullName, int age , String email) {
        this.studentId = studentId;
        this.fullName = fullName;
        this.age = age;
        this.email = email;

    }


    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public String toString() {
        return "Student{" +
                "studentId=" + studentId +
                ", fullName='" + fullName + '\'' +
                ", age=" + age +
                ", email='" + email + '\'' +
                '}';
    }

}
