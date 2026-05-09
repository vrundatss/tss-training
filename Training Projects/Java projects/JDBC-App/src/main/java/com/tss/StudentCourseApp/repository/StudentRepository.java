package com.tss.StudentCourseApp.repository;

import com.tss.StudentCourseApp.entity.Address;
import com.tss.StudentCourseApp.entity.Student;

import java.util.List;

public interface StudentRepository {

    List<Student> readStudents();

    void addNewStudent(Student student , Address address);
}
