package com.tss.StudentCourseApp.entity;


public class Student {
    private int studentId;
    private String name;
    private int rollnumber;
    private int age;
    private int address_id;

    public Student ( int rollnumber,String name, int age ,int address_id) {
//        this.studentId  = studentId;
        this.name = name;
        this.rollnumber = rollnumber;
        this.age = age;
        this.address_id = address_id;
    }

    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getRollnumber() {
        return rollnumber;
    }

    public void setRollnumber(int rollnumber) {
        this.rollnumber = rollnumber;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public int getAddress_id() {
        return address_id;
    }

    public void setAddress_id(int address_id) {
        this.address_id = address_id;
    }

    @Override
    public String toString() {
        return "Student{" +
                "studentId=" + studentId +
                ", name='" + name + '\'' +
                ", roll number=" + rollnumber +
                ", age=" + age +
                ", address_id=" + address_id +
                '}';
    }
}
