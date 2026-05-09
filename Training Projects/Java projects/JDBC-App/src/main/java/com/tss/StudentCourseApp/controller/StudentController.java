package com.tss.StudentCourseApp.controller;

import com.tss.StudentCourseApp.entity.Address;
import com.tss.StudentCourseApp.entity.Student;
import com.tss.StudentCourseApp.service.StudentService;

import java.util.List;
import java.util.Scanner;

public class StudentController {

    Scanner scanner = new Scanner(System.in);

    private StudentService studentService = new StudentService();

    public void realAllStudents(){
        List<Student>  students= studentService.getAllStudents();
    }

    public void addNewStudent(){

        System.out.print("Enter student roll number : ");
        int rollNumber = scanner.nextInt();

        System.out.print("Enter student Name : ");
        String name = scanner.next();

        System.out.print("Enter student age : ");
        int age = scanner.nextInt();

        System.out.print("Enter City : ");
        String city = scanner.next();

        System.out.print("Enter State : ");
        String state = scanner.next();

        System.out.print("Enter Pincode : ");
        String pincode = scanner.next();

        Address address = new Address(city , state ,pincode);

//        int id = studentService.getAllStudents().stream().findFirst(s -> s.getStudentId());

        Student student = new Student( rollNumber,name , age ,address.getAddress_id());
        studentService.addNewStudent(student , address);

    }


}
