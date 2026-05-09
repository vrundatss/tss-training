package com.tss.JDBCPractice.controller;

import com.tss.JDBCPractice.entity.Student;
import com.tss.JDBCPractice.service.StudentService;
import java.util.*;

public class StudentController {

    Scanner scanner = new Scanner(System.in);

    private StudentService studentService = new StudentService();

    public void realAllStudents(){
        List<Student>  students= studentService.getAllStudents();
    }

    public void addNewStudent(){

        System.out.print("Enter student ID: ");
        Integer id = scanner.nextInt();

        System.out.print("Enter student Name : ");
        String name = scanner.next();

        System.out.print("Enter student age : ");
        Integer age = scanner.nextInt();

        System.out.print("Enter student Email : ");
        String email = scanner.next();


        Student student = new Student(id ,name , age, email);
//        studentService.addNewStudent(student);

    }

}
