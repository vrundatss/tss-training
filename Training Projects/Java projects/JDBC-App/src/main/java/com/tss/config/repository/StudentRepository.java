package com.tss.config.repository;

import com.tss.JDBCPractice.entity.Student;

import java.util.*;

public interface StudentRepository {

    List<Student> readStudents();

//    void addNewStudent(Student student);
}
