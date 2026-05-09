package com.tss.StudentCourseApp.repository;

import com.tss.StudentCourseApp.entity.Course;
import com.tss.StudentCourseApp.entity.Student;

import java.util.List;

public interface CourseRepository {

    List<Course> readCourses();
    void addNewCourse(Course course);
}
