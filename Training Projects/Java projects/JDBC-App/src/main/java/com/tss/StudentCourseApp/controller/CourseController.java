package com.tss.StudentCourseApp.controller;

import com.tss.StudentCourseApp.entity.Course;
import com.tss.StudentCourseApp.entity.Student;
import com.tss.StudentCourseApp.service.CourseService;
import com.tss.StudentCourseApp.service.StudentService;

import java.util.List;
import java.util.Scanner;

public class CourseController {
    Scanner scanner = new Scanner(System.in);

    private CourseService courseService = new CourseService();

    public void realAllCourses(){
        List<Course> courses= courseService.getAllCourses();
    }

    public void addNewCourse(){
        System.out.print("Enter Course Name : ");
        String name = scanner.next();

        System.out.print("Enter fees : ");
        Double fees = scanner.nextDouble();

        Course course = new Course(name , fees);
        courseService.addNewCourse(course);

    }


}
