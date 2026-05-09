package com.tss.StudentCourseApp.service;

import com.tss.StudentCourseApp.entity.Course;
import com.tss.StudentCourseApp.entity.Student;
import com.tss.StudentCourseApp.repository.CourseRepository;
import com.tss.StudentCourseApp.repository.CourseRepositoryImpl;
import com.tss.StudentCourseApp.repository.StudentRepository;
import com.tss.StudentCourseApp.repository.StudentRepositoryImpl;

import java.util.List;

public class CourseService {

    private CourseRepository courseRepo = new CourseRepositoryImpl();

    public List<Course> getAllCourses(){
        return courseRepo.readCourses();
    }

    public void addNewCourse(Course course){
        courseRepo.addNewCourse(course);
    }

}
